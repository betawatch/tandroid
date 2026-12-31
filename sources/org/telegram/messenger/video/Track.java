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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class Track {
    private static Map<Integer, Integer> samplingFrequencyIndexMap;
    private String handler;
    private p3 headerBox;
    private int height;
    private boolean isAudio;
    private int[] sampleCompositions;
    private uw9 sampleDescriptionBox;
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
    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
        samplingFrequencyIndexMap.put(Integer.valueOf(qd1.AUDIO_CONTENT_SAMPLING_RATE), 8);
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
            this.headerBox = new mra("smhd");
            this.sampleDescriptionBox = new uw9();
            n50 n50Var = new n50("mp4a");
            n50Var.f = mediaFormat.getInteger("channel-count");
            n50Var.n = mediaFormat.getInteger("sample-rate");
            n50Var.h = (byte) 16;
            bv3 bv3Var = new bv3("esds");
            av3 av3Var = new av3();
            av3Var.i = 0;
            av3Var.o = new ArrayList();
            av3Var.d = 0;
            yv9 yv9Var = new yv9();
            yv9Var.d = 2;
            av3Var.n = yv9Var;
            String string = mediaFormat.containsKey("mime") ? mediaFormat.getString("mime") : "audio/mp4-latm";
            ea3 ea3Var = new ea3();
            ea3Var.k = new ArrayList();
            if ("audio/mpeg".equals(string)) {
                ea3Var.d = ws7.p1;
            } else {
                ea3Var.d = 64;
            }
            ea3Var.e = 5;
            ea3Var.g = 1536;
            if (mediaFormat.containsKey("max-bitrate")) {
                ea3Var.h = mediaFormat.getInteger("max-bitrate");
            } else {
                ea3Var.h = 96000L;
            }
            ea3Var.i = this.timeScale;
            w50 w50Var = new w50();
            w50Var.e = 2;
            w50Var.f = samplingFrequencyIndexMap.get(Integer.valueOf((int) n50Var.n)).intValue();
            w50Var.h = n50Var.f;
            ea3Var.j = w50Var;
            av3Var.m = ea3Var;
            ByteBuffer allocate = ByteBuffer.allocate(av3Var.c());
            l1i.f(3, allocate);
            allocate.put((byte) ((av3Var.c() - 2) & ws7.d4));
            l1i.d(av3Var.d, allocate);
            allocate.put((byte) (((av3Var.e << 7) | (av3Var.f << 6) | (av3Var.g << 5) | (av3Var.h & 31)) & ws7.d4));
            if (av3Var.e > 0) {
                l1i.d(av3Var.k, allocate);
            }
            if (av3Var.f > 0) {
                allocate.put((byte) (av3Var.i & ws7.d4));
                allocate.put(iei.a(av3Var.j));
                i2 = 0;
                allocate.put((byte) 0);
            } else {
                i2 = 0;
            }
            if (av3Var.g > 0) {
                l1i.d(av3Var.l, allocate);
            }
            ea3 ea3Var2 = av3Var.m;
            w50 w50Var2 = ea3Var2.j;
            if (w50Var2 == null) {
                i3 = i2;
            } else {
                if (w50Var2.e != 2) {
                    w7g.c("can't serialize that yet");
                    throw null;
                }
                i3 = 4;
            }
            ByteBuffer allocate2 = ByteBuffer.allocate(i3 + 15);
            l1i.f(4, allocate2);
            w50 w50Var3 = ea3Var2.j;
            if (w50Var3 == null) {
                i4 = i2;
            } else {
                if (w50Var3.e != 2) {
                    w7g.c("can't serialize that yet");
                    throw null;
                }
                i4 = 4;
            }
            allocate2.put((byte) ((i4 + 13) & ws7.d4));
            allocate2.put((byte) (ea3Var2.d & ws7.d4));
            allocate2.put((byte) (((ea3Var2.e << 2) | (ea3Var2.f << 1) | 1) & ws7.d4));
            l1i.e(ea3Var2.g, allocate2);
            allocate2.putInt((int) ea3Var2.h);
            allocate2.putInt((int) ea3Var2.i);
            w50 w50Var4 = ea3Var2.j;
            if (w50Var4 != null) {
                if (w50Var4.e != 2) {
                    w7g.c("can't serialize that yet");
                    throw null;
                }
                ByteBuffer allocate3 = ByteBuffer.allocate(4);
                l1i.f(5, allocate3);
                if (w50Var4.e != 2) {
                    w7g.c("can't serialize that yet");
                    throw null;
                }
                allocate3.put((byte) 2);
                gx7 gx7Var = new gx7(allocate3, (byte) 2);
                gx7Var.c(w50Var4.e, 5);
                gx7Var.c(w50Var4.f, 4);
                if (w50Var4.f == 15) {
                    w7g.c("can't serialize that yet");
                    throw null;
                }
                gx7Var.c(w50Var4.h, 4);
                allocate2.put(allocate3.array());
            }
            yv9 yv9Var2 = av3Var.n;
            yv9Var2.getClass();
            ByteBuffer allocate4 = ByteBuffer.allocate(3);
            l1i.f(6, allocate4);
            allocate4.put((byte) 1);
            allocate4.put((byte) (yv9Var2.d & ws7.d4));
            allocate.put(allocate2.array());
            allocate.put(allocate4.array());
            vp1.q(ma4.c(e2.h, bv3Var, bv3Var, allocate));
            bv3Var.e = allocate;
            n50Var.a(bv3Var);
            this.sampleDescriptionBox.a(n50Var);
            return;
        }
        this.width = mediaFormat.getInteger("width");
        this.height = mediaFormat.getInteger("height");
        this.timeScale = 90000;
        this.syncSamples = new LinkedList<>();
        this.handler = "vide";
        gnf gnfVar = new gnf("vmhd");
        gnfVar.e = 0;
        gnfVar.f = new int[3];
        gnfVar.g(1);
        this.headerBox = gnfVar;
        this.sampleDescriptionBox = new uw9();
        String string2 = mediaFormat.getString("mime");
        if (!string2.equals("video/avc")) {
            if (string2.equals("video/mp4v")) {
                hsf hsfVar = new hsf("mp4v");
                hsfVar.f = this.width;
                hsfVar.h = this.height;
                this.sampleDescriptionBox.a(hsfVar);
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
                hsf parseFromCsd = HevcDecoderConfigurationRecord.parseFromCsd(Arrays.asList(ByteBuffer.wrap(bArr2), ByteBuffer.wrap(bArr4), ByteBuffer.wrap(bArr3)));
                parseFromCsd.f = this.width;
                parseFromCsd.h = this.height;
                this.sampleDescriptionBox.a(parseFromCsd);
                return;
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }
        hsf hsfVar2 = new hsf("avc1");
        hsfVar2.f = this.width;
        hsfVar2.h = this.height;
        he0 he0Var = new he0("avcC");
        ie0 ie0Var = new ie0();
        ie0Var.f = new ArrayList();
        ie0Var.g = new ArrayList();
        ie0Var.h = true;
        ie0Var.i = 1;
        ie0Var.j = 0;
        ie0Var.k = 0;
        ie0Var.l = new ArrayList();
        ie0Var.m = 63;
        ie0Var.n = 7;
        ie0Var.o = 31;
        ie0Var.p = 31;
        ie0Var.q = 31;
        he0Var.a = ie0Var;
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
            vp1.q(ma4.c(he0.h, he0Var, he0Var, arrayList));
            he0Var.a.f = arrayList;
            vp1.q(ma4.c(he0.n, he0Var, he0Var, arrayList2));
            he0Var.a.g = arrayList2;
        } else {
            bArr = null;
        }
        if (mediaFormat.containsKey("level")) {
            int integer = mediaFormat.getInteger("level");
            if (integer == 1) {
                he0Var.d(1);
            } else if (integer == 32) {
                he0Var.d(2);
            } else if (integer == 4) {
                he0Var.d(11);
            } else if (integer == 8) {
                he0Var.d(12);
            } else if (integer == 16) {
                he0Var.d(13);
            } else if (integer == 64) {
                he0Var.d(21);
            } else if (integer == 128) {
                he0Var.d(22);
            } else if (integer == 256) {
                he0Var.d(3);
            } else if (integer == 512) {
                he0Var.d(31);
            } else if (integer == 1024) {
                he0Var.d(32);
            } else if (integer == 2048) {
                he0Var.d(4);
            } else if (integer == 4096) {
                he0Var.d(41);
            } else if (integer == 8192) {
                he0Var.d(42);
            } else if (integer == 16384) {
                he0Var.d(5);
            } else if (integer == 32768) {
                he0Var.d(51);
            } else if (integer == 65536) {
                he0Var.d(52);
            } else if (integer == 2) {
                he0Var.d(27);
            }
        } else {
            he0Var.d(13);
        }
        if (mediaFormat.containsKey("profile")) {
            int integer2 = mediaFormat.getInteger("profile");
            if (integer2 == 1) {
                he0Var.e(66);
            } else if (integer2 == 2) {
                he0Var.e(77);
            } else if (integer2 == 4) {
                he0Var.e(88);
            } else if (integer2 == 8) {
                he0Var.e(100);
            } else if (integer2 == 16) {
                he0Var.e(ws7.u1);
            } else if (integer2 == 32) {
                he0Var.e(ws7.G1);
            } else if (integer2 == 64) {
                he0Var.e(ws7.S3);
            }
        } else {
            he0Var.e(100);
        }
        vp1.q(ma4.c(he0.s, he0Var, he0Var, new Integer(-1)));
        he0Var.a.j = -1;
        vp1.q(ma4.c(he0.w, he0Var, he0Var, new Integer(-1)));
        he0Var.a.k = -1;
        vp1.q(ma4.c(he0.r, he0Var, he0Var, new Integer(-1)));
        he0Var.a.i = -1;
        vp1.q(ma4.c(he0.b, he0Var, he0Var, new Integer(1)));
        he0Var.a.a = 1;
        vp1.q(ma4.c(he0.f, he0Var, he0Var, new Integer(3)));
        he0Var.a.e = 3;
        lh3 lh3Var = he0.d;
        vp1.q(ma4.c(lh3Var, he0Var, he0Var, new Integer(0)));
        he0Var.a.c = 0;
        if (bArr != null && bArr.length >= 4) {
            he0Var.e(bArr[1] & 255);
            int i14 = bArr[2] & 255;
            vp1.q(ma4.c(lh3Var, he0Var, he0Var, new Integer(i14)));
            he0Var.a.c = i14;
            he0Var.d(bArr[3] & 255);
        }
        hsfVar2.a(he0Var);
        this.sampleDescriptionBox.a(hsfVar2);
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

    public p3 getMediaHeaderBox() {
        return this.headerBox;
    }

    public int[] getSampleCompositions() {
        return this.sampleCompositions;
    }

    public uw9 getSampleDescriptionBox() {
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
