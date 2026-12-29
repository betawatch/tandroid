package org.telegram.messenger.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class Track {
    private static Map<Integer, Integer> samplingFrequencyIndexMap;
    private String handler;
    private o3 headerBox;
    private int height;
    private boolean isAudio;
    private int[] sampleCompositions;
    private s2a sampleDescriptionBox;
    private long[] sampleDurations;
    private LinkedList<Integer> syncSamples;
    private int timeScale;
    private long trackId;
    private float volume;
    private int width;
    private ArrayList<Sample> samples = new ArrayList<>();
    private long duration = 0;
    private Date creationTime = new Date();
    private ArrayList<SamplePresentationTime> samplePresentationTimes = new ArrayList<>();
    private boolean first = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    static class SamplePresentationTime {
        private long dt;
        private int index;
        private long presentationTime;

        public SamplePresentationTime(int i, long j) {
            this.index = i;
            this.presentationTime = j;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        samplingFrequencyIndexMap = hashMap;
        hashMap.put(96000, 0);
        samplingFrequencyIndexMap.put(88200, 1);
        samplingFrequencyIndexMap.put(64000, 2);
        samplingFrequencyIndexMap.put(48000, 3);
        samplingFrequencyIndexMap.put(44100, 4);
        samplingFrequencyIndexMap.put(32000, 5);
        samplingFrequencyIndexMap.put(24000, 6);
        samplingFrequencyIndexMap.put(22050, 7);
        samplingFrequencyIndexMap.put(Integer.valueOf(fe1.AUDIO_CONTENT_SAMPLING_RATE), 8);
        samplingFrequencyIndexMap.put(12000, 9);
        samplingFrequencyIndexMap.put(11025, 10);
        samplingFrequencyIndexMap.put(8000, 11);
    }

    public Track(int i, MediaFormat mediaFormat, boolean z) {
        int i2;
        int i3;
        int i4;
        byte[] bArr;
        this.syncSamples = null;
        this.volume = 0.0f;
        this.trackId = i;
        this.isAudio = z;
        if (z) {
            this.volume = 1.0f;
            this.timeScale = mediaFormat.getInteger("sample-rate");
            this.handler = "soun";
            this.headerBox = new eya("smhd");
            this.sampleDescriptionBox = new s2a();
            s50 s50Var = new s50("mp4a");
            s50Var.f = mediaFormat.getInteger("channel-count");
            s50Var.n = mediaFormat.getInteger("sample-rate");
            s50Var.h = (byte) 16;
            rw3 rw3Var = new rw3("esds");
            qw3 qw3Var = new qw3();
            qw3Var.i = 0;
            qw3Var.o = new ArrayList();
            qw3Var.d = 0;
            w1a w1aVar = new w1a();
            w1aVar.d = 2;
            qw3Var.n = w1aVar;
            String string = mediaFormat.containsKey("mime") ? mediaFormat.getString("mime") : "audio/mp4-latm";
            tb3 tb3Var = new tb3();
            tb3Var.k = new ArrayList();
            if ("audio/mpeg".equals(string)) {
                tb3Var.d = ex7.p1;
            } else {
                tb3Var.d = 64;
            }
            tb3Var.e = 5;
            tb3Var.g = 1536;
            if (mediaFormat.containsKey("max-bitrate")) {
                tb3Var.h = mediaFormat.getInteger("max-bitrate");
            } else {
                tb3Var.h = 96000L;
            }
            tb3Var.i = this.timeScale;
            b60 b60Var = new b60();
            b60Var.e = 2;
            b60Var.f = samplingFrequencyIndexMap.get(Integer.valueOf((int) s50Var.n)).intValue();
            b60Var.h = s50Var.f;
            tb3Var.j = b60Var;
            qw3Var.m = tb3Var;
            ByteBuffer allocate = ByteBuffer.allocate(qw3Var.c());
            fth.f(3, allocate);
            allocate.put((byte) ((qw3Var.c() - 2) & ex7.d4));
            fth.d(qw3Var.d, allocate);
            allocate.put((byte) (((qw3Var.e << 7) | (qw3Var.f << 6) | (qw3Var.g << 5) | (qw3Var.h & 31)) & ex7.d4));
            if (qw3Var.e > 0) {
                fth.d(qw3Var.k, allocate);
            }
            if (qw3Var.f > 0) {
                allocate.put((byte) (qw3Var.i & ex7.d4));
                allocate.put(i5i.a(qw3Var.j));
                i2 = 0;
                allocate.put((byte) 0);
            } else {
                i2 = 0;
            }
            if (qw3Var.g > 0) {
                fth.d(qw3Var.l, allocate);
            }
            tb3 tb3Var2 = qw3Var.m;
            b60 b60Var2 = tb3Var2.j;
            if (b60Var2 == null) {
                i3 = i2;
            } else {
                if (b60Var2.e != 2) {
                    xwf.c("can't serialize that yet");
                    throw null;
                }
                i3 = 4;
            }
            ByteBuffer allocate2 = ByteBuffer.allocate(i3 + 15);
            fth.f(4, allocate2);
            b60 b60Var3 = tb3Var2.j;
            if (b60Var3 == null) {
                i4 = i2;
            } else {
                if (b60Var3.e != 2) {
                    xwf.c("can't serialize that yet");
                    throw null;
                }
                i4 = 4;
            }
            allocate2.put((byte) ((i4 + 13) & ex7.d4));
            allocate2.put((byte) (tb3Var2.d & ex7.d4));
            allocate2.put((byte) (((tb3Var2.e << 2) | (tb3Var2.f << 1) | 1) & ex7.d4));
            fth.e(tb3Var2.g, allocate2);
            allocate2.putInt((int) tb3Var2.h);
            allocate2.putInt((int) tb3Var2.i);
            b60 b60Var4 = tb3Var2.j;
            if (b60Var4 != null) {
                if (b60Var4.e != 2) {
                    xwf.c("can't serialize that yet");
                    throw null;
                }
                ByteBuffer allocate3 = ByteBuffer.allocate(4);
                fth.f(5, allocate3);
                if (b60Var4.e != 2) {
                    xwf.c("can't serialize that yet");
                    throw null;
                }
                allocate3.put((byte) 2);
                o18 o18Var = new o18(allocate3, (byte) 2);
                o18Var.c(b60Var4.e, 5);
                o18Var.c(b60Var4.f, 4);
                if (b60Var4.f == 15) {
                    xwf.c("can't serialize that yet");
                    throw null;
                }
                o18Var.c(b60Var4.h, 4);
                allocate2.put(allocate3.array());
            }
            w1a w1aVar2 = qw3Var.n;
            w1aVar2.getClass();
            ByteBuffer allocate4 = ByteBuffer.allocate(3);
            fth.f(6, allocate4);
            allocate4.put((byte) 1);
            allocate4.put((byte) (w1aVar2.d & ex7.d4));
            allocate.put(allocate2.array());
            allocate.put(allocate4.array());
            oq1.q(nc4.c(e2.h, rw3Var, rw3Var, allocate));
            rw3Var.e = allocate;
            s50Var.a(rw3Var);
            this.sampleDescriptionBox.a(s50Var);
            return;
        }
        this.width = mediaFormat.getInteger("width");
        this.height = mediaFormat.getInteger("height");
        this.timeScale = 90000;
        this.syncSamples = new LinkedList<>();
        this.handler = "vide";
        dff dffVar = new dff("vmhd");
        dffVar.e = 0;
        dffVar.f = new int[3];
        dffVar.g(1);
        this.headerBox = dffVar;
        this.sampleDescriptionBox = new s2a();
        String string2 = mediaFormat.getString("mime");
        if (!string2.equals("video/avc")) {
            if (string2.equals("video/mp4v")) {
                dkf dkfVar = new dkf("mp4v");
                dkfVar.f = this.width;
                dkfVar.h = this.height;
                this.sampleDescriptionBox.a(dkfVar);
                return;
            }
            if (!string2.equals("video/hevc") || mediaFormat.getByteBuffer("csd-0") == null) {
                return;
            }
            byte[] array = mediaFormat.getByteBuffer("csd-0").array();
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = 0;
            for (int i9 = 0; i9 < array.length; i9++) {
                if (i8 == 3 && array[i9] == 1) {
                    if (i6 == -1) {
                        i6 = i9 - 3;
                    } else if (i7 == -1) {
                        i7 = i9 - 3;
                    } else if (i5 == -1) {
                        i5 = i9 - 3;
                    }
                }
                i8 = array[i9] == 0 ? i8 + 1 : 0;
            }
            byte[] bArr2 = new byte[i7 - 4];
            byte[] bArr3 = new byte[(i5 - i7) - 4];
            byte[] bArr4 = new byte[(array.length - i5) - 4];
            for (int i10 = 0; i10 < array.length; i10++) {
                if (i10 < i7) {
                    int i11 = i10 - 4;
                    if (i11 >= 0) {
                        bArr2[i11] = array[i10];
                    }
                } else if (i10 < i5) {
                    int i12 = (i10 - i7) - 4;
                    if (i12 >= 0) {
                        bArr3[i12] = array[i10];
                    }
                } else {
                    int i13 = (i10 - i5) - 4;
                    if (i13 >= 0) {
                        bArr4[i13] = array[i10];
                    }
                }
            }
            try {
                dkf parseFromCsd = HevcDecoderConfigurationRecord.parseFromCsd(Arrays.asList(ByteBuffer.wrap(bArr2), ByteBuffer.wrap(bArr4), ByteBuffer.wrap(bArr3)));
                parseFromCsd.f = this.width;
                parseFromCsd.h = this.height;
                this.sampleDescriptionBox.a(parseFromCsd);
                return;
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }
        dkf dkfVar2 = new dkf("avc1");
        dkfVar2.f = this.width;
        dkfVar2.h = this.height;
        me0 me0Var = new me0("avcC");
        ne0 ne0Var = new ne0();
        ne0Var.f = new ArrayList();
        ne0Var.g = new ArrayList();
        ne0Var.h = true;
        ne0Var.i = 1;
        ne0Var.j = 0;
        ne0Var.k = 0;
        ne0Var.l = new ArrayList();
        ne0Var.m = 63;
        ne0Var.n = 7;
        ne0Var.o = 31;
        ne0Var.p = 31;
        ne0Var.q = 31;
        me0Var.a = ne0Var;
        if (mediaFormat.getByteBuffer("csd-0") != null) {
            ArrayList arrayList = new ArrayList();
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("csd-0");
            byteBuffer.position(4);
            bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            arrayList.add(bArr);
            ArrayList arrayList2 = new ArrayList();
            ByteBuffer byteBuffer2 = mediaFormat.getByteBuffer("csd-1");
            byteBuffer2.position(4);
            byte[] bArr5 = new byte[byteBuffer2.remaining()];
            byteBuffer2.get(bArr5);
            arrayList2.add(bArr5);
            oq1.q(nc4.c(me0.h, me0Var, me0Var, arrayList));
            me0Var.a.f = arrayList;
            oq1.q(nc4.c(me0.n, me0Var, me0Var, arrayList2));
            me0Var.a.g = arrayList2;
        } else {
            bArr = null;
        }
        if (mediaFormat.containsKey("level")) {
            int integer = mediaFormat.getInteger("level");
            if (integer == 1) {
                me0Var.d(1);
            } else if (integer == 32) {
                me0Var.d(2);
            } else if (integer == 4) {
                me0Var.d(11);
            } else if (integer == 8) {
                me0Var.d(12);
            } else if (integer == 16) {
                me0Var.d(13);
            } else if (integer == 64) {
                me0Var.d(21);
            } else if (integer == 128) {
                me0Var.d(22);
            } else if (integer == 256) {
                me0Var.d(3);
            } else if (integer == 512) {
                me0Var.d(31);
            } else if (integer == 1024) {
                me0Var.d(32);
            } else if (integer == 2048) {
                me0Var.d(4);
            } else if (integer == 4096) {
                me0Var.d(41);
            } else if (integer == 8192) {
                me0Var.d(42);
            } else if (integer == 16384) {
                me0Var.d(5);
            } else if (integer == 32768) {
                me0Var.d(51);
            } else if (integer == 65536) {
                me0Var.d(52);
            } else if (integer == 2) {
                me0Var.d(27);
            }
        } else {
            me0Var.d(13);
        }
        if (mediaFormat.containsKey("profile")) {
            int integer2 = mediaFormat.getInteger("profile");
            if (integer2 == 1) {
                me0Var.e(66);
            } else if (integer2 == 2) {
                me0Var.e(77);
            } else if (integer2 == 4) {
                me0Var.e(88);
            } else if (integer2 == 8) {
                me0Var.e(100);
            } else if (integer2 == 16) {
                me0Var.e(ex7.u1);
            } else if (integer2 == 32) {
                me0Var.e(ex7.G1);
            } else if (integer2 == 64) {
                me0Var.e(ex7.S3);
            }
        } else {
            me0Var.e(100);
        }
        oq1.q(nc4.c(me0.s, me0Var, me0Var, new Integer(-1)));
        me0Var.a.j = -1;
        oq1.q(nc4.c(me0.w, me0Var, me0Var, new Integer(-1)));
        me0Var.a.k = -1;
        oq1.q(nc4.c(me0.r, me0Var, me0Var, new Integer(-1)));
        me0Var.a.i = -1;
        oq1.q(nc4.c(me0.b, me0Var, me0Var, new Integer(1)));
        me0Var.a.a = 1;
        oq1.q(nc4.c(me0.f, me0Var, me0Var, new Integer(3)));
        me0Var.a.e = 3;
        be3 be3Var = me0.d;
        oq1.q(nc4.c(be3Var, me0Var, me0Var, new Integer(0)));
        me0Var.a.c = 0;
        if (bArr != null && bArr.length >= 4) {
            me0Var.e(bArr[1] & 255);
            int i14 = bArr[2] & 255;
            oq1.q(nc4.c(be3Var, me0Var, me0Var, new Integer(i14)));
            me0Var.a.c = i14;
            me0Var.d(bArr[3] & 255);
        }
        dkfVar2.a(me0Var);
        this.sampleDescriptionBox.a(dkfVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$prepare$0(SamplePresentationTime samplePresentationTime, SamplePresentationTime samplePresentationTime2) {
        if (samplePresentationTime.presentationTime > samplePresentationTime2.presentationTime) {
            return 1;
        }
        return samplePresentationTime.presentationTime < samplePresentationTime2.presentationTime ? -1 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0008, code lost:
    
        if ((r8.flags & 1) == 0) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addSample(long j, MediaCodec.BufferInfo bufferInfo) {
        boolean z = this.isAudio ? false : true;
        this.samples.add(new Sample(j, bufferInfo.size));
        LinkedList<Integer> linkedList = this.syncSamples;
        if (linkedList != null && z) {
            linkedList.add(Integer.valueOf(this.samples.size()));
        }
        ArrayList<SamplePresentationTime> arrayList = this.samplePresentationTimes;
        arrayList.add(new SamplePresentationTime(arrayList.size(), ((bufferInfo.presentationTimeUs * this.timeScale) + 500000) / 1000000));
    }

    public Date getCreationTime() {
        return this.creationTime;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getHandler() {
        return this.handler;
    }

    public int getHeight() {
        return this.height;
    }

    public long getLastFrameTimestamp() {
        return (((this.duration - this.sampleDurations[r2.length - 1]) * 1000000) - 500000) / this.timeScale;
    }

    public o3 getMediaHeaderBox() {
        return this.headerBox;
    }

    public int[] getSampleCompositions() {
        return this.sampleCompositions;
    }

    public s2a getSampleDescriptionBox() {
        return this.sampleDescriptionBox;
    }

    public long[] getSampleDurations() {
        return this.sampleDurations;
    }

    public ArrayList<Sample> getSamples() {
        return this.samples;
    }

    public long[] getSyncSamples() {
        LinkedList<Integer> linkedList = this.syncSamples;
        if (linkedList == null || linkedList.isEmpty()) {
            return null;
        }
        long[] jArr = new long[this.syncSamples.size()];
        for (int i = 0; i < this.syncSamples.size(); i++) {
            jArr[i] = this.syncSamples.get(i).intValue();
        }
        return jArr;
    }

    public int getTimeScale() {
        return this.timeScale;
    }

    public long getTrackId() {
        return this.trackId;
    }

    public float getVolume() {
        return this.volume;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isAudio() {
        return this.isAudio;
    }

    public void prepare() {
        int i;
        long j;
        long j2 = 0;
        this.duration = 0L;
        ArrayList arrayList = new ArrayList(this.samplePresentationTimes);
        Collections.sort(this.samplePresentationTimes, new a(false ? 1 : 0));
        this.sampleDurations = new long[this.samplePresentationTimes.size()];
        long j3 = Long.MAX_VALUE;
        long j4 = 0;
        int i2 = 0;
        boolean z = false;
        while (true) {
            if (i2 >= this.samplePresentationTimes.size()) {
                break;
            }
            SamplePresentationTime samplePresentationTime = this.samplePresentationTimes.get(i2);
            long j5 = samplePresentationTime.presentationTime - j4;
            j4 = samplePresentationTime.presentationTime;
            this.sampleDurations[samplePresentationTime.index] = j5;
            if (samplePresentationTime.index != 0) {
                j = j2;
                this.duration += j5;
            } else {
                j = j2;
            }
            if (j5 > j && j5 < 2147483647L) {
                j3 = Math.min(j3, j5);
            }
            if (samplePresentationTime.index != i2) {
                z = true;
            }
            i2++;
            j2 = j;
            z = z;
        }
        long[] jArr = this.sampleDurations;
        if (jArr.length > 0) {
            jArr[0] = j3;
            this.duration += j3;
        }
        for (i = 1; i < arrayList.size(); i++) {
            ((SamplePresentationTime) arrayList.get(i)).dt = this.sampleDurations[i] + ((SamplePresentationTime) arrayList.get(i - 1)).dt;
        }
        if (z) {
            this.sampleCompositions = new int[this.samplePresentationTimes.size()];
            for (int i3 = 0; i3 < this.samplePresentationTimes.size(); i3++) {
                SamplePresentationTime samplePresentationTime2 = this.samplePresentationTimes.get(i3);
                this.sampleCompositions[samplePresentationTime2.index] = (int) (samplePresentationTime2.presentationTime - samplePresentationTime2.dt);
            }
        }
    }
}
