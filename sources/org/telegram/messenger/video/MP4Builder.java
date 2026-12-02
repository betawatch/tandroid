package org.telegram.messenger.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class MP4Builder {
    private boolean splitMdat;
    private boolean wasFirstVideoFrame;
    private InterleaveChunkMdat mdat = null;
    private Mp4Movie currentMp4Movie = null;
    private FileOutputStream fos = null;
    private FileChannel fc = null;
    private long dataOffset = 0;
    private long wroteSinceLastMdat = 0;
    private boolean writeNewMdat = true;
    private HashMap<Track, long[]> track2SampleSizes = new HashMap<>();
    private ByteBuffer sizeBuffer = null;
    private boolean allowSyncFiles = true;

    private void flushCurrentMdat() {
        long position = this.fc.position();
        this.fc.position(this.mdat.getOffset());
        this.mdat.getBox(this.fc);
        this.fc.position(position);
        this.mdat.setDataOffset(0L);
        this.mdat.setContentSize(0L);
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
    }

    public static long gcd(long j, long j2) {
        return j2 == 0 ? j : gcd(j2, j % j2);
    }

    public int addTrack(MediaFormat mediaFormat, boolean z) {
        return this.currentMp4Movie.addTrack(mediaFormat, z);
    }

    public void createCtts(Track track, vx9 vx9Var) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        is2 is2Var = null;
        for (int i : sampleCompositions) {
            if (is2Var == null || is2Var.b != i) {
                is2Var = new is2(1, i);
                arrayList.add(is2Var);
            } else {
                is2Var.a++;
            }
        }
        js2 js2Var = new js2("ctts");
        js2Var.e = Collections.EMPTY_LIST;
        pp1.r(aa4.c(js2.f, js2Var, js2Var, arrayList));
        js2Var.e = arrayList;
        vx9Var.a(js2Var);
    }

    public ff4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        ff4 ff4Var = new ff4("ftyp");
        List list = Collections.EMPTY_LIST;
        ff4Var.a = "isom";
        ff4Var.b = 512L;
        ff4Var.c = linkedList;
        return ff4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        ff4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public bl7 createMovieBox(Mp4Movie mp4Movie) {
        bl7 bl7Var = new bl7("moov");
        cl7 cl7Var = new cl7("mvhd");
        cl7Var.r = 1.0d;
        cl7Var.s = 1.0f;
        to6 to6Var = to6.j;
        cl7Var.w = to6Var;
        Date date = new Date();
        pp1.r(aa4.c(cl7.R, cl7Var, cl7Var, date));
        cl7Var.e = date;
        long j = 4294967296L;
        if (rne.a(date) >= 4294967296L) {
            cl7Var.h();
        }
        Date date2 = new Date();
        pp1.r(aa4.c(cl7.S, cl7Var, cl7Var, date2));
        cl7Var.f = date2;
        if (rne.a(date2) >= 4294967296L) {
            cl7Var.h();
        }
        pp1.r(aa4.c(cl7.V, cl7Var, cl7Var, to6Var));
        cl7Var.w = to6Var;
        long timescale = getTimescale(mp4Movie);
        ArrayList<Track> tracks = mp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        long j2 = 0;
        int i2 = 0;
        while (i2 < size) {
            Track track = tracks.get(i2);
            i2++;
            Track track2 = track;
            track2.prepare();
            long j3 = j;
            long duration = (track2.getDuration() * timescale) / track2.getTimeScale();
            if (duration > j2) {
                j2 = duration;
            }
            j = j3;
        }
        long j4 = j;
        pp1.r(aa4.c(cl7.U, cl7Var, cl7Var, new Long(j2)));
        cl7Var.n = j2;
        if (j2 >= j4) {
            cl7Var.h();
        }
        pp1.r(aa4.c(cl7.T, cl7Var, cl7Var, new Long(timescale)));
        cl7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        pp1.r(aa4.c(cl7.W, cl7Var, cl7Var, new Long(size2)));
        cl7Var.x = size2;
        bl7Var.a(cl7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            bl7Var.a(createTrackBox(track3, mp4Movie));
        }
        return bl7Var;
    }

    public cz0 createStbl(Track track) {
        vx9 vx9Var = new vx9("stbl");
        createStsd(track, vx9Var);
        createStts(track, vx9Var);
        createCtts(track, vx9Var);
        createStss(track, vx9Var);
        createStsc(track, vx9Var);
        createStsz(track, vx9Var);
        createStco(track, vx9Var);
        return vx9Var;
    }

    public void createStco(Track track, vx9 vx9Var) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Sample> samples = track.getSamples();
        int size = samples.size();
        long j = -1;
        int i = 0;
        while (i < size) {
            Sample sample = samples.get(i);
            i++;
            Sample sample2 = sample;
            long offset = sample2.getOffset();
            if (j != -1 && j != offset) {
                j = -1;
            }
            if (j == -1) {
                arrayList.add(Long.valueOf(offset));
            }
            j = sample2.getSize() + offset;
        }
        long[] jArr = new long[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            jArr[i2] = ((Long) arrayList.get(i2)).longValue();
        }
        m5b m5bVar = new m5b("stco");
        m5bVar.f = new long[0];
        pp1.r(aa4.c(m5b.n, m5bVar, m5bVar, jArr));
        m5bVar.f = jArr;
        vx9Var.a(m5bVar);
    }

    public void createStsc(Track track, vx9 vx9Var) {
        xx9 xx9Var = new xx9("stsc");
        xx9Var.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        pp1.r(aa4.c(xx9.h, xx9Var, xx9Var, linkedList));
        xx9Var.e = linkedList;
        int size = track.getSamples().size();
        int i = -1;
        int i2 = 1;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Sample sample = track.getSamples().get(i4);
            long size2 = sample.getSize() + sample.getOffset();
            i3++;
            if (i4 == size - 1 || size2 != track.getSamples().get(i4 + 1).getOffset()) {
                if (i != i3) {
                    pp1.r(aa4.b(xx9.f, xx9Var, xx9Var));
                    xx9Var.e.add(new wx9(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        vx9Var.a(xx9Var);
    }

    public void createStsd(Track track, vx9 vx9Var) {
        vx9Var.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, vx9 vx9Var) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        slb slbVar = new slb("stss");
        pp1.r(aa4.c(slb.h, slbVar, slbVar, syncSamples));
        slbVar.e = syncSamples;
        vx9Var.a(slbVar);
    }

    public void createStsz(Track track, vx9 vx9Var) {
        tx9 tx9Var = new tx9("stsz");
        tx9Var.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        pp1.r(aa4.c(tx9.s, tx9Var, tx9Var, jArr));
        tx9Var.f = jArr;
        vx9Var.a(tx9Var);
    }

    public void createStts(Track track, vx9 vx9Var) {
        ArrayList arrayList = new ArrayList();
        xwb xwbVar = null;
        for (long j : track.getSampleDurations()) {
            if (xwbVar == null || xwbVar.b != j) {
                xwbVar = new xwb(1L, j);
                arrayList.add(xwbVar);
            } else {
                xwbVar.a++;
            }
        }
        ywb ywbVar = new ywb("stts");
        ywbVar.e = Collections.EMPTY_LIST;
        pp1.r(aa4.c(ywb.f, ywbVar, ywbVar, arrayList));
        ywbVar.e = arrayList;
        vx9Var.a(ywbVar);
    }

    public v6c createTrackBox(Track track, Mp4Movie mp4Movie) {
        v6c v6cVar = new v6c("trak");
        a7c a7cVar = new a7c("tkhd");
        to6 to6Var = to6.j;
        a7cVar.x = to6Var;
        e4d c = aa4.c(a7c.a0, a7cVar, a7cVar, new Boolean(true));
        ug9.a().getClass();
        ug9.b(c);
        a7cVar.g(a7cVar.d() | 1);
        e4d c2 = aa4.c(a7c.b0, a7cVar, a7cVar, new Boolean(true));
        ug9.a().getClass();
        ug9.b(c2);
        a7cVar.g(a7cVar.d() | 2);
        e4d c3 = aa4.c(a7c.c0, a7cVar, a7cVar, new Boolean(true));
        ug9.a().getClass();
        ug9.b(c3);
        a7cVar.g(a7cVar.d() | 4);
        if (track.isAudio()) {
            pp1.r(aa4.c(a7c.X, a7cVar, a7cVar, to6Var));
            a7cVar.x = to6Var;
        } else {
            to6 matrix = mp4Movie.getMatrix();
            pp1.r(aa4.c(a7c.X, a7cVar, a7cVar, matrix));
            a7cVar.x = matrix;
        }
        pp1.r(aa4.c(a7c.V, a7cVar, a7cVar, new Integer(0)));
        a7cVar.s = 0;
        Date creationTime = track.getCreationTime();
        pp1.r(aa4.c(a7c.Q, a7cVar, a7cVar, creationTime));
        a7cVar.e = creationTime;
        if (rne.a(creationTime) >= 4294967296L) {
            a7cVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        pp1.r(aa4.c(a7c.T, a7cVar, a7cVar, new Long(timescale)));
        a7cVar.n = timescale;
        if (timescale >= 4294967296L) {
            a7cVar.g(1);
        }
        double height = track.getHeight();
        pp1.r(aa4.c(a7c.Z, a7cVar, a7cVar, new Double(height)));
        a7cVar.E = height;
        double width = track.getWidth();
        pp1.r(aa4.c(a7c.Y, a7cVar, a7cVar, new Double(width)));
        a7cVar.y = width;
        pp1.r(aa4.c(a7c.U, a7cVar, a7cVar, new Integer(0)));
        a7cVar.r = 0;
        Date date = new Date();
        pp1.r(aa4.c(a7c.R, a7cVar, a7cVar, date));
        a7cVar.f = date;
        if (rne.a(date) >= 4294967296L) {
            a7cVar.h();
        }
        long trackId = track.getTrackId() + 1;
        pp1.r(aa4.c(a7c.S, a7cVar, a7cVar, new Long(trackId)));
        a7cVar.h = trackId;
        float volume = track.getVolume();
        pp1.r(aa4.c(a7c.W, a7cVar, a7cVar, new Float(volume)));
        a7cVar.w = volume;
        v6cVar.a(a7cVar);
        b83 b83Var = new b83("mdia", (byte) 2);
        v6cVar.a(b83Var);
        tv6 tv6Var = new tv6("mdhd");
        tv6Var.e = new Date();
        tv6Var.f = new Date();
        tv6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        pp1.r(aa4.c(tv6.F, tv6Var, tv6Var, creationTime2));
        tv6Var.e = creationTime2;
        long duration = track.getDuration();
        pp1.r(aa4.c(tv6.H, tv6Var, tv6Var, new Long(duration)));
        tv6Var.n = duration;
        long timeScale = track.getTimeScale();
        pp1.r(aa4.c(tv6.G, tv6Var, tv6Var, new Long(timeScale)));
        tv6Var.h = timeScale;
        pp1.r(aa4.c(tv6.I, tv6Var, tv6Var, "eng"));
        tv6Var.r = "eng";
        b83Var.a(tv6Var);
        ih5 ih5Var = new ih5("hdlr");
        ih5Var.f = null;
        ih5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        pp1.r(aa4.c(ih5.y, ih5Var, ih5Var, str));
        ih5Var.f = str;
        String handler = track.getHandler();
        pp1.r(aa4.c(ih5.E, ih5Var, ih5Var, handler));
        ih5Var.e = handler;
        b83Var.a(ih5Var);
        b83 b83Var2 = new b83("minf", (byte) 3);
        b83Var2.a(track.getMediaHeaderBox());
        b83 b83Var3 = new b83("dinf", (byte) 0);
        b83 b83Var4 = new b83("dref", (byte) 1);
        b83Var3.a(b83Var4);
        a83 a83Var = new a83("url ");
        a83Var.g(1);
        b83Var4.a(a83Var);
        b83Var2.a(b83Var3);
        b83Var2.a(createStbl(track));
        b83Var.a(b83Var2);
        return v6cVar;
    }

    public void finishMovie(File file) {
        if (file == null) {
            finishMovie();
            return;
        }
        this.fos.flush();
        long position = this.fc.position();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        gl.E(this.currentMp4Movie.getCacheFile(), file);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            FileChannel channel = randomAccessFile.getChannel();
            try {
                channel.position(position);
                if (this.mdat.getContentSize() != 0) {
                    channel.position(this.mdat.getOffset());
                    this.mdat.getBox(channel);
                    channel.position(position);
                }
                this.track2SampleSizes.clear();
                ArrayList<Track> tracks = this.currentMp4Movie.getTracks();
                int size = tracks.size();
                int i = 0;
                while (i < size) {
                    Track track = tracks.get(i);
                    i++;
                    Track track2 = track;
                    ArrayList<Sample> samples = track2.getSamples();
                    int size2 = samples.size();
                    long[] jArr = new long[size2];
                    for (int i2 = 0; i2 < size2; i2++) {
                        jArr[i2] = samples.get(i2).getSize();
                    }
                    this.track2SampleSizes.put(track2, jArr);
                }
                createMovieBox(this.currentMp4Movie).getBox(channel);
                channel.close();
                randomAccessFile.close();
            } finally {
            }
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public long getLastFrameTimestamp(int i) {
        return this.currentMp4Movie.getLastFrameTimestamp(i);
    }

    public long getTimescale(Mp4Movie mp4Movie) {
        long timeScale = !mp4Movie.getTracks().isEmpty() ? mp4Movie.getTracks().iterator().next().getTimeScale() : 0L;
        ArrayList<Track> tracks = mp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        while (i < size) {
            Track track = tracks.get(i);
            i++;
            timeScale = gcd(track.getTimeScale(), timeScale);
        }
        return timeScale;
    }

    public void setAllowSyncFiles(boolean z) {
        this.allowSyncFiles = z;
    }

    public long writeSampleData(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z) {
        boolean z2;
        if (this.writeNewMdat) {
            this.mdat.setContentSize(0L);
            this.mdat.getBox(this.fc);
            this.mdat.setDataOffset(this.dataOffset);
            this.dataOffset += 16;
            this.wroteSinceLastMdat += 16;
            this.writeNewMdat = false;
        }
        InterleaveChunkMdat interleaveChunkMdat = this.mdat;
        interleaveChunkMdat.setContentSize(interleaveChunkMdat.getContentSize() + bufferInfo.size);
        long j = this.wroteSinceLastMdat + bufferInfo.size;
        this.wroteSinceLastMdat = j;
        if (j >= 32768) {
            z2 = true;
            if (this.splitMdat) {
                flushCurrentMdat();
                this.writeNewMdat = true;
            }
            this.wroteSinceLastMdat = 0L;
        } else {
            z2 = false;
        }
        this.currentMp4Movie.addSample(i, this.dataOffset, bufferInfo);
        if (z) {
            this.sizeBuffer.position(0);
            this.sizeBuffer.putInt(bufferInfo.size - 4);
            this.sizeBuffer.position(0);
            this.fc.write(this.sizeBuffer);
            byteBuffer.position(bufferInfo.offset + 4);
        } else {
            byteBuffer.position(bufferInfo.offset);
        }
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        this.fc.write(byteBuffer);
        this.dataOffset += bufferInfo.size;
        if (!z2) {
            return 0L;
        }
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        return this.fc.position();
    }

    /* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
    private static class InterleaveChunkMdat implements cz0 {
        private long contentSize;
        private long dataOffset;
        private uw2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // cz0
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(rw5.d("mdat"));
            if (isSmallBox(size)) {
                allocate.put(new byte[8]);
            } else {
                allocate.putLong(size);
            }
            allocate.rewind();
            writableByteChannel.write(allocate);
        }

        public long getContentSize() {
            return this.contentSize;
        }

        public long getOffset() {
            return this.dataOffset;
        }

        @Override // cz0
        public uw2 getParent() {
            return this.parent;
        }

        @Override // cz0
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // cz0
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // cz0
        public void setParent(uw2 uw2Var) {
            this.parent = uw2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(m83 m83Var, ByteBuffer byteBuffer, long j, kz0 kz0Var) {
        }
    }

    public void createSidx(Track track, vx9 vx9Var) {
    }

    public void finishMovie() {
        if (this.mdat.getContentSize() != 0) {
            flushCurrentMdat();
        }
        ArrayList<Track> tracks = this.currentMp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        while (i < size) {
            Track track = tracks.get(i);
            i++;
            Track track2 = track;
            ArrayList<Sample> samples = track2.getSamples();
            int size2 = samples.size();
            long[] jArr = new long[size2];
            for (int i2 = 0; i2 < size2; i2++) {
                jArr[i2] = samples.get(i2).getSize();
            }
            this.track2SampleSizes.put(track2, jArr);
        }
        createMovieBox(this.currentMp4Movie).getBox(this.fc);
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        this.fc.close();
        this.fos.close();
    }
}
