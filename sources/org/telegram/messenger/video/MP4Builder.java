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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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

    public void createCtts(Track track, ky9 ky9Var) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        at2 at2Var = null;
        for (int i : sampleCompositions) {
            if (at2Var == null || at2Var.b != i) {
                at2Var = new at2(1, i);
                arrayList.add(at2Var);
            } else {
                at2Var.a++;
            }
        }
        bt2 bt2Var = new bt2("ctts");
        bt2Var.e = Collections.EMPTY_LIST;
        cq1.r(ua4.c(bt2.f, bt2Var, bt2Var, arrayList));
        bt2Var.e = arrayList;
        ky9Var.a(bt2Var);
    }

    public ag4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        ag4 ag4Var = new ag4("ftyp");
        List list = Collections.EMPTY_LIST;
        ag4Var.a = "isom";
        ag4Var.b = 512L;
        ag4Var.c = linkedList;
        return ag4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        ag4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public ql7 createMovieBox(Mp4Movie mp4Movie) {
        ql7 ql7Var = new ql7("moov");
        rl7 rl7Var = new rl7("mvhd");
        rl7Var.r = 1.0d;
        rl7Var.s = 1.0f;
        mp6 mp6Var = mp6.j;
        rl7Var.w = mp6Var;
        Date date = new Date();
        cq1.r(ua4.c(rl7.R, rl7Var, rl7Var, date));
        rl7Var.e = date;
        long j = 4294967296L;
        if (poe.a(date) >= 4294967296L) {
            rl7Var.h();
        }
        Date date2 = new Date();
        cq1.r(ua4.c(rl7.S, rl7Var, rl7Var, date2));
        rl7Var.f = date2;
        if (poe.a(date2) >= 4294967296L) {
            rl7Var.h();
        }
        cq1.r(ua4.c(rl7.V, rl7Var, rl7Var, mp6Var));
        rl7Var.w = mp6Var;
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
        cq1.r(ua4.c(rl7.U, rl7Var, rl7Var, new Long(j2)));
        rl7Var.n = j2;
        if (j2 >= j4) {
            rl7Var.h();
        }
        cq1.r(ua4.c(rl7.T, rl7Var, rl7Var, new Long(timescale)));
        rl7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        cq1.r(ua4.c(rl7.W, rl7Var, rl7Var, new Long(size2)));
        rl7Var.x = size2;
        ql7Var.a(rl7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            ql7Var.a(createTrackBox(track3, mp4Movie));
        }
        return ql7Var;
    }

    public oz0 createStbl(Track track) {
        ky9 ky9Var = new ky9("stbl");
        createStsd(track, ky9Var);
        createStts(track, ky9Var);
        createCtts(track, ky9Var);
        createStss(track, ky9Var);
        createStsc(track, ky9Var);
        createStsz(track, ky9Var);
        createStco(track, ky9Var);
        return ky9Var;
    }

    public void createStco(Track track, ky9 ky9Var) {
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
        e6b e6bVar = new e6b("stco");
        e6bVar.f = new long[0];
        cq1.r(ua4.c(e6b.n, e6bVar, e6bVar, jArr));
        e6bVar.f = jArr;
        ky9Var.a(e6bVar);
    }

    public void createStsc(Track track, ky9 ky9Var) {
        my9 my9Var = new my9("stsc");
        my9Var.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        cq1.r(ua4.c(my9.h, my9Var, my9Var, linkedList));
        my9Var.e = linkedList;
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
                    cq1.r(ua4.b(my9.f, my9Var, my9Var));
                    my9Var.e.add(new ly9(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        ky9Var.a(my9Var);
    }

    public void createStsd(Track track, ky9 ky9Var) {
        ky9Var.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, ky9 ky9Var) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        kmb kmbVar = new kmb("stss");
        cq1.r(ua4.c(kmb.h, kmbVar, kmbVar, syncSamples));
        kmbVar.e = syncSamples;
        ky9Var.a(kmbVar);
    }

    public void createStsz(Track track, ky9 ky9Var) {
        iy9 iy9Var = new iy9("stsz");
        iy9Var.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        cq1.r(ua4.c(iy9.s, iy9Var, iy9Var, jArr));
        iy9Var.f = jArr;
        ky9Var.a(iy9Var);
    }

    public void createStts(Track track, ky9 ky9Var) {
        ArrayList arrayList = new ArrayList();
        pxb pxbVar = null;
        for (long j : track.getSampleDurations()) {
            if (pxbVar == null || pxbVar.b != j) {
                pxbVar = new pxb(1L, j);
                arrayList.add(pxbVar);
            } else {
                pxbVar.a++;
            }
        }
        qxb qxbVar = new qxb("stts");
        qxbVar.e = Collections.EMPTY_LIST;
        cq1.r(ua4.c(qxb.f, qxbVar, qxbVar, arrayList));
        qxbVar.e = arrayList;
        ky9Var.a(qxbVar);
    }

    public n7c createTrackBox(Track track, Mp4Movie mp4Movie) {
        n7c n7cVar = new n7c("trak");
        s7c s7cVar = new s7c("tkhd");
        mp6 mp6Var = mp6.j;
        s7cVar.x = mp6Var;
        c5d c = ua4.c(s7c.a0, s7cVar, s7cVar, new Boolean(true));
        jh9.a().getClass();
        jh9.b(c);
        s7cVar.g(s7cVar.d() | 1);
        c5d c2 = ua4.c(s7c.b0, s7cVar, s7cVar, new Boolean(true));
        jh9.a().getClass();
        jh9.b(c2);
        s7cVar.g(s7cVar.d() | 2);
        c5d c3 = ua4.c(s7c.c0, s7cVar, s7cVar, new Boolean(true));
        jh9.a().getClass();
        jh9.b(c3);
        s7cVar.g(s7cVar.d() | 4);
        if (track.isAudio()) {
            cq1.r(ua4.c(s7c.X, s7cVar, s7cVar, mp6Var));
            s7cVar.x = mp6Var;
        } else {
            mp6 matrix = mp4Movie.getMatrix();
            cq1.r(ua4.c(s7c.X, s7cVar, s7cVar, matrix));
            s7cVar.x = matrix;
        }
        cq1.r(ua4.c(s7c.V, s7cVar, s7cVar, new Integer(0)));
        s7cVar.s = 0;
        Date creationTime = track.getCreationTime();
        cq1.r(ua4.c(s7c.Q, s7cVar, s7cVar, creationTime));
        s7cVar.e = creationTime;
        if (poe.a(creationTime) >= 4294967296L) {
            s7cVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        cq1.r(ua4.c(s7c.T, s7cVar, s7cVar, new Long(timescale)));
        s7cVar.n = timescale;
        if (timescale >= 4294967296L) {
            s7cVar.g(1);
        }
        double height = track.getHeight();
        cq1.r(ua4.c(s7c.Z, s7cVar, s7cVar, new Double(height)));
        s7cVar.E = height;
        double width = track.getWidth();
        cq1.r(ua4.c(s7c.Y, s7cVar, s7cVar, new Double(width)));
        s7cVar.y = width;
        cq1.r(ua4.c(s7c.U, s7cVar, s7cVar, new Integer(0)));
        s7cVar.r = 0;
        Date date = new Date();
        cq1.r(ua4.c(s7c.R, s7cVar, s7cVar, date));
        s7cVar.f = date;
        if (poe.a(date) >= 4294967296L) {
            s7cVar.h();
        }
        long trackId = track.getTrackId() + 1;
        cq1.r(ua4.c(s7c.S, s7cVar, s7cVar, new Long(trackId)));
        s7cVar.h = trackId;
        float volume = track.getVolume();
        cq1.r(ua4.c(s7c.W, s7cVar, s7cVar, new Float(volume)));
        s7cVar.w = volume;
        n7cVar.a(s7cVar);
        u83 u83Var = new u83("mdia", (byte) 2);
        n7cVar.a(u83Var);
        mw6 mw6Var = new mw6("mdhd");
        mw6Var.e = new Date();
        mw6Var.f = new Date();
        mw6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        cq1.r(ua4.c(mw6.F, mw6Var, mw6Var, creationTime2));
        mw6Var.e = creationTime2;
        long duration = track.getDuration();
        cq1.r(ua4.c(mw6.H, mw6Var, mw6Var, new Long(duration)));
        mw6Var.n = duration;
        long timeScale = track.getTimeScale();
        cq1.r(ua4.c(mw6.G, mw6Var, mw6Var, new Long(timeScale)));
        mw6Var.h = timeScale;
        cq1.r(ua4.c(mw6.I, mw6Var, mw6Var, "eng"));
        mw6Var.r = "eng";
        u83Var.a(mw6Var);
        ci5 ci5Var = new ci5("hdlr");
        ci5Var.f = null;
        ci5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        cq1.r(ua4.c(ci5.y, ci5Var, ci5Var, str));
        ci5Var.f = str;
        String handler = track.getHandler();
        cq1.r(ua4.c(ci5.E, ci5Var, ci5Var, handler));
        ci5Var.e = handler;
        u83Var.a(ci5Var);
        u83 u83Var2 = new u83("minf", (byte) 3);
        u83Var2.a(track.getMediaHeaderBox());
        u83 u83Var3 = new u83("dinf", (byte) 0);
        u83 u83Var4 = new u83("dref", (byte) 1);
        u83Var3.a(u83Var4);
        t83 t83Var = new t83("url ");
        t83Var.g(1);
        u83Var4.a(t83Var);
        u83Var2.a(u83Var3);
        u83Var2.a(createStbl(track));
        u83Var.a(u83Var2);
        return n7cVar;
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
        ol.E(this.currentMp4Movie.getCacheFile(), file);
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

    /* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
    private static class InterleaveChunkMdat implements oz0 {
        private long contentSize;
        private long dataOffset;
        private nx2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // oz0
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(lx5.d("mdat"));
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

        @Override // oz0
        public nx2 getParent() {
            return this.parent;
        }

        @Override // oz0
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // oz0
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // oz0
        public void setParent(nx2 nx2Var) {
            this.parent = nx2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(f93 f93Var, ByteBuffer byteBuffer, long j, wz0 wz0Var) {
        }
    }

    public void createSidx(Track track, ky9 ky9Var) {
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
