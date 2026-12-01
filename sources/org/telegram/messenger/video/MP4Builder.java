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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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

    public void createCtts(Track track, ux9 ux9Var) {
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
        pp1.r(ba4.c(js2.f, js2Var, js2Var, arrayList));
        js2Var.e = arrayList;
        ux9Var.a(js2Var);
    }

    public gf4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        gf4 gf4Var = new gf4("ftyp");
        List list = Collections.EMPTY_LIST;
        gf4Var.a = "isom";
        gf4Var.b = 512L;
        gf4Var.c = linkedList;
        return gf4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        gf4 createFileTypeBox = createFileTypeBox(z2);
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
        uo6 uo6Var = uo6.j;
        cl7Var.w = uo6Var;
        Date date = new Date();
        pp1.r(ba4.c(cl7.R, cl7Var, cl7Var, date));
        cl7Var.e = date;
        long j = 4294967296L;
        if (qne.a(date) >= 4294967296L) {
            cl7Var.h();
        }
        Date date2 = new Date();
        pp1.r(ba4.c(cl7.S, cl7Var, cl7Var, date2));
        cl7Var.f = date2;
        if (qne.a(date2) >= 4294967296L) {
            cl7Var.h();
        }
        pp1.r(ba4.c(cl7.V, cl7Var, cl7Var, uo6Var));
        cl7Var.w = uo6Var;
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
        pp1.r(ba4.c(cl7.U, cl7Var, cl7Var, new Long(j2)));
        cl7Var.n = j2;
        if (j2 >= j4) {
            cl7Var.h();
        }
        pp1.r(ba4.c(cl7.T, cl7Var, cl7Var, new Long(timescale)));
        cl7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        pp1.r(ba4.c(cl7.W, cl7Var, cl7Var, new Long(size2)));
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
        ux9 ux9Var = new ux9("stbl");
        createStsd(track, ux9Var);
        createStts(track, ux9Var);
        createCtts(track, ux9Var);
        createStss(track, ux9Var);
        createStsc(track, ux9Var);
        createStsz(track, ux9Var);
        createStco(track, ux9Var);
        return ux9Var;
    }

    public void createStco(Track track, ux9 ux9Var) {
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
        l5b l5bVar = new l5b("stco");
        l5bVar.f = new long[0];
        pp1.r(ba4.c(l5b.n, l5bVar, l5bVar, jArr));
        l5bVar.f = jArr;
        ux9Var.a(l5bVar);
    }

    public void createStsc(Track track, ux9 ux9Var) {
        wx9 wx9Var = new wx9("stsc");
        wx9Var.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        pp1.r(ba4.c(wx9.h, wx9Var, wx9Var, linkedList));
        wx9Var.e = linkedList;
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
                    pp1.r(ba4.b(wx9.f, wx9Var, wx9Var));
                    wx9Var.e.add(new vx9(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        ux9Var.a(wx9Var);
    }

    public void createStsd(Track track, ux9 ux9Var) {
        ux9Var.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, ux9 ux9Var) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        rlb rlbVar = new rlb("stss");
        pp1.r(ba4.c(rlb.h, rlbVar, rlbVar, syncSamples));
        rlbVar.e = syncSamples;
        ux9Var.a(rlbVar);
    }

    public void createStsz(Track track, ux9 ux9Var) {
        sx9 sx9Var = new sx9("stsz");
        sx9Var.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        pp1.r(ba4.c(sx9.s, sx9Var, sx9Var, jArr));
        sx9Var.f = jArr;
        ux9Var.a(sx9Var);
    }

    public void createStts(Track track, ux9 ux9Var) {
        ArrayList arrayList = new ArrayList();
        vwb vwbVar = null;
        for (long j : track.getSampleDurations()) {
            if (vwbVar == null || vwbVar.b != j) {
                vwbVar = new vwb(1L, j);
                arrayList.add(vwbVar);
            } else {
                vwbVar.a++;
            }
        }
        wwb wwbVar = new wwb("stts");
        wwbVar.e = Collections.EMPTY_LIST;
        pp1.r(ba4.c(wwb.f, wwbVar, wwbVar, arrayList));
        wwbVar.e = arrayList;
        ux9Var.a(wwbVar);
    }

    public t6c createTrackBox(Track track, Mp4Movie mp4Movie) {
        t6c t6cVar = new t6c("trak");
        y6c y6cVar = new y6c("tkhd");
        uo6 uo6Var = uo6.j;
        y6cVar.x = uo6Var;
        d4d c = ba4.c(y6c.a0, y6cVar, y6cVar, new Boolean(true));
        ug9.a().getClass();
        ug9.b(c);
        y6cVar.g(y6cVar.d() | 1);
        d4d c2 = ba4.c(y6c.b0, y6cVar, y6cVar, new Boolean(true));
        ug9.a().getClass();
        ug9.b(c2);
        y6cVar.g(y6cVar.d() | 2);
        d4d c3 = ba4.c(y6c.c0, y6cVar, y6cVar, new Boolean(true));
        ug9.a().getClass();
        ug9.b(c3);
        y6cVar.g(y6cVar.d() | 4);
        if (track.isAudio()) {
            pp1.r(ba4.c(y6c.X, y6cVar, y6cVar, uo6Var));
            y6cVar.x = uo6Var;
        } else {
            uo6 matrix = mp4Movie.getMatrix();
            pp1.r(ba4.c(y6c.X, y6cVar, y6cVar, matrix));
            y6cVar.x = matrix;
        }
        pp1.r(ba4.c(y6c.V, y6cVar, y6cVar, new Integer(0)));
        y6cVar.s = 0;
        Date creationTime = track.getCreationTime();
        pp1.r(ba4.c(y6c.Q, y6cVar, y6cVar, creationTime));
        y6cVar.e = creationTime;
        if (qne.a(creationTime) >= 4294967296L) {
            y6cVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        pp1.r(ba4.c(y6c.T, y6cVar, y6cVar, new Long(timescale)));
        y6cVar.n = timescale;
        if (timescale >= 4294967296L) {
            y6cVar.g(1);
        }
        double height = track.getHeight();
        pp1.r(ba4.c(y6c.Z, y6cVar, y6cVar, new Double(height)));
        y6cVar.E = height;
        double width = track.getWidth();
        pp1.r(ba4.c(y6c.Y, y6cVar, y6cVar, new Double(width)));
        y6cVar.y = width;
        pp1.r(ba4.c(y6c.U, y6cVar, y6cVar, new Integer(0)));
        y6cVar.r = 0;
        Date date = new Date();
        pp1.r(ba4.c(y6c.R, y6cVar, y6cVar, date));
        y6cVar.f = date;
        if (qne.a(date) >= 4294967296L) {
            y6cVar.h();
        }
        long trackId = track.getTrackId() + 1;
        pp1.r(ba4.c(y6c.S, y6cVar, y6cVar, new Long(trackId)));
        y6cVar.h = trackId;
        float volume = track.getVolume();
        pp1.r(ba4.c(y6c.W, y6cVar, y6cVar, new Float(volume)));
        y6cVar.w = volume;
        t6cVar.a(y6cVar);
        b83 b83Var = new b83("mdia", (byte) 2);
        t6cVar.a(b83Var);
        uv6 uv6Var = new uv6("mdhd");
        uv6Var.e = new Date();
        uv6Var.f = new Date();
        uv6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        pp1.r(ba4.c(uv6.F, uv6Var, uv6Var, creationTime2));
        uv6Var.e = creationTime2;
        long duration = track.getDuration();
        pp1.r(ba4.c(uv6.H, uv6Var, uv6Var, new Long(duration)));
        uv6Var.n = duration;
        long timeScale = track.getTimeScale();
        pp1.r(ba4.c(uv6.G, uv6Var, uv6Var, new Long(timeScale)));
        uv6Var.h = timeScale;
        pp1.r(ba4.c(uv6.I, uv6Var, uv6Var, "eng"));
        uv6Var.r = "eng";
        b83Var.a(uv6Var);
        jh5 jh5Var = new jh5("hdlr");
        jh5Var.f = null;
        jh5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        pp1.r(ba4.c(jh5.y, jh5Var, jh5Var, str));
        jh5Var.f = str;
        String handler = track.getHandler();
        pp1.r(ba4.c(jh5.E, jh5Var, jh5Var, handler));
        jh5Var.e = handler;
        b83Var.a(jh5Var);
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
        return t6cVar;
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

    /* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
            allocate.put(sw5.d("mdat"));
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

    public void createSidx(Track track, ux9 ux9Var) {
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
