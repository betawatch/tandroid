// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kd0 extends z1 {
    public static final /* synthetic */ fj4 E;
    public static final /* synthetic */ fj4 b;
    public static final /* synthetic */ fj4 c;
    public static final /* synthetic */ fj4 d;
    public static final /* synthetic */ fj4 e;
    public static final /* synthetic */ fj4 f;
    public static final /* synthetic */ fj4 h;
    public static final /* synthetic */ fj4 n;
    public static final /* synthetic */ fj4 r;
    public static final /* synthetic */ fj4 s;
    public static final /* synthetic */ fj4 w;
    public static final /* synthetic */ fj4 x;
    public static final /* synthetic */ fj4 y;
    public ld0 a;

    static {
        ua4 ua4Var = new ua4(kd0.class, "AvcConfigurationBox.java");
        ua4Var.e(ua4Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ua4Var.e(ua4Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = ua4Var.e(ua4Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = ua4Var.e(ua4Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = ua4Var.e(ua4Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = ua4Var.e(ua4Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        ua4Var.e(ua4Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = ua4Var.e(ua4Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        ua4Var.e(ua4Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = ua4Var.e(ua4Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        ua4Var.e(ua4Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = ua4Var.e(ua4Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        ua4Var.e(ua4Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ua4Var.e(ua4Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        ua4Var.e(ua4Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        ua4Var.e(ua4Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        ua4Var.e(ua4Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = ua4Var.e(ua4Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = ua4Var.e(ua4Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        ua4Var.e(ua4Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        ua4Var.e(ua4Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        ua4Var.e(ua4Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        E = ua4Var.e(ua4Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        ua4Var.e(ua4Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ua4Var.e(ua4Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ua4Var.e(ua4Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        ua4Var.e(ua4Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = ua4Var.e(ua4Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = ua4Var.e(ua4Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = ua4Var.e(ua4Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
    }

    @Override // z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        int i;
        ld0 ld0Var = new ld0();
        ld0Var.f = new ArrayList();
        ld0Var.g = new ArrayList();
        ld0Var.h = true;
        ld0Var.i = 1;
        ld0Var.j = 0;
        ld0Var.k = 0;
        ld0Var.l = new ArrayList();
        ld0Var.m = 63;
        ld0Var.n = 7;
        ld0Var.o = 31;
        ld0Var.p = 31;
        ld0Var.q = 31;
        ld0Var.a = uwe.i(byteBuffer);
        ld0Var.b = uwe.a(byteBuffer.get());
        ld0Var.c = uwe.a(byteBuffer.get());
        ld0Var.d = uwe.a(byteBuffer.get());
        fw7 fw7Var = new fw7(byteBuffer, (byte) 1);
        ld0Var.m = fw7Var.a(6);
        ld0Var.e = fw7Var.a(2);
        ld0Var.n = fw7Var.a(3);
        int a = fw7Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[uwe.f(byteBuffer)];
            byteBuffer.get(bArr);
            ld0Var.f.add(bArr);
        }
        long a2 = uwe.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[uwe.f(byteBuffer)];
            byteBuffer.get(bArr2);
            ld0Var.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            ld0Var.h = false;
        }
        if (ld0Var.h && ((i = ld0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            fw7 fw7Var2 = new fw7(byteBuffer, (byte) 1);
            ld0Var.o = fw7Var2.a(6);
            ld0Var.i = fw7Var2.a(2);
            ld0Var.p = fw7Var2.a(5);
            ld0Var.j = fw7Var2.a(3);
            ld0Var.q = fw7Var2.a(5);
            ld0Var.k = fw7Var2.a(3);
            long a3 = uwe.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[uwe.f(byteBuffer)];
                byteBuffer.get(bArr3);
                ld0Var.l.add(bArr3);
            }
        } else {
            ld0Var.i = -1;
            ld0Var.j = -1;
            ld0Var.k = -1;
        }
        this.a = ld0Var;
    }

    public final void d(int i) {
        cq1.r(ua4.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        cq1.r(ua4.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override // z1
    public final void getContent(ByteBuffer byteBuffer) {
        cq1.r(ua4.c(y, this, this, byteBuffer));
        ld0 ld0Var = this.a;
        wwe.f(ld0Var.a, byteBuffer);
        byteBuffer.put((byte) (ld0Var.b & ds7.d4));
        byteBuffer.put((byte) (ld0Var.c & ds7.d4));
        byteBuffer.put((byte) (ld0Var.d & ds7.d4));
        fw7 fw7Var = new fw7(byteBuffer, (byte) 2);
        fw7Var.c(ld0Var.m, 6);
        fw7Var.c(ld0Var.e, 2);
        fw7Var.c(ld0Var.n, 3);
        fw7Var.c(ld0Var.g.size(), 5);
        ArrayList arrayList = ld0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            wwe.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (ld0Var.g.size() & ds7.d4));
        ArrayList arrayList2 = ld0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            wwe.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (ld0Var.h) {
            int i4 = ld0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                fw7 fw7Var2 = new fw7(byteBuffer, (byte) 2);
                fw7Var2.c(ld0Var.o, 6);
                fw7Var2.c(ld0Var.i, 2);
                fw7Var2.c(ld0Var.p, 5);
                fw7Var2.c(ld0Var.j, 3);
                fw7Var2.c(ld0Var.q, 5);
                fw7Var2.c(ld0Var.k, 3);
                ArrayList arrayList3 = ld0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    wwe.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override // z1
    public final long getContentSize() {
        int i;
        cq1.r(ua4.b(x, this, this));
        ld0 ld0Var = this.a;
        ArrayList arrayList = ld0Var.f;
        int size = arrayList.size();
        long j = 6;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            j = j + 2 + ((byte[]) obj).length;
        }
        long j2 = j + 1;
        ArrayList arrayList2 = ld0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (!ld0Var.h || ((i = ld0Var.b) != 100 && i != 110 && i != 122 && i != 144)) {
            return j2;
        }
        long j3 = j2 + 4;
        ArrayList arrayList3 = ld0Var.l;
        int size3 = arrayList3.size();
        while (i2 < size3) {
            Object obj3 = arrayList3.get(i2);
            i2++;
            j3 = j3 + 2 + ((byte[]) obj3).length;
        }
        return j3;
    }

    public final String toString() {
        c5d b2 = ua4.b(E, this, this);
        jh9.a().getClass();
        jh9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
