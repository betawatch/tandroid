// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nc0 extends z1 {
    public static final /* synthetic */ yj3 E;
    public static final /* synthetic */ yj3 b;
    public static final /* synthetic */ yj3 c;
    public static final /* synthetic */ yj3 d;
    public static final /* synthetic */ yj3 e;
    public static final /* synthetic */ yj3 f;
    public static final /* synthetic */ yj3 h;
    public static final /* synthetic */ yj3 n;
    public static final /* synthetic */ yj3 r;
    public static final /* synthetic */ yj3 s;
    public static final /* synthetic */ yj3 w;
    public static final /* synthetic */ yj3 x;
    public static final /* synthetic */ yj3 y;
    public oc0 a;

    static {
        f94 f94Var = new f94(nc0.class, "AvcConfigurationBox.java");
        f94Var.e(f94Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        f94Var.e(f94Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = f94Var.e(f94Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = f94Var.e(f94Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = f94Var.e(f94Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = f94Var.e(f94Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        f94Var.e(f94Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = f94Var.e(f94Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        f94Var.e(f94Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = f94Var.e(f94Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        f94Var.e(f94Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = f94Var.e(f94Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        f94Var.e(f94Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        f94Var.e(f94Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        f94Var.e(f94Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        f94Var.e(f94Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        f94Var.e(f94Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = f94Var.e(f94Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = f94Var.e(f94Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        f94Var.e(f94Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        f94Var.e(f94Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        f94Var.e(f94Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        E = f94Var.e(f94Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        f94Var.e(f94Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        f94Var.e(f94Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        f94Var.e(f94Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        f94Var.e(f94Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = f94Var.e(f94Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = f94Var.e(f94Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = f94Var.e(f94Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
    }

    @Override // z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        int i;
        oc0 oc0Var = new oc0();
        oc0Var.f = new ArrayList();
        oc0Var.g = new ArrayList();
        oc0Var.h = true;
        oc0Var.i = 1;
        oc0Var.j = 0;
        oc0Var.k = 0;
        oc0Var.l = new ArrayList();
        oc0Var.m = 63;
        oc0Var.n = 7;
        oc0Var.o = 31;
        oc0Var.p = 31;
        oc0Var.q = 31;
        oc0Var.a = tue.i(byteBuffer);
        oc0Var.b = tue.a(byteBuffer.get());
        oc0Var.c = tue.a(byteBuffer.get());
        oc0Var.d = tue.a(byteBuffer.get());
        lu7 lu7Var = new lu7(byteBuffer, (byte) 1);
        oc0Var.m = lu7Var.a(6);
        oc0Var.e = lu7Var.a(2);
        oc0Var.n = lu7Var.a(3);
        int a = lu7Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[tue.f(byteBuffer)];
            byteBuffer.get(bArr);
            oc0Var.f.add(bArr);
        }
        long a2 = tue.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[tue.f(byteBuffer)];
            byteBuffer.get(bArr2);
            oc0Var.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            oc0Var.h = false;
        }
        if (oc0Var.h && ((i = oc0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            lu7 lu7Var2 = new lu7(byteBuffer, (byte) 1);
            oc0Var.o = lu7Var2.a(6);
            oc0Var.i = lu7Var2.a(2);
            oc0Var.p = lu7Var2.a(5);
            oc0Var.j = lu7Var2.a(3);
            oc0Var.q = lu7Var2.a(5);
            oc0Var.k = lu7Var2.a(3);
            long a3 = tue.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[tue.f(byteBuffer)];
                byteBuffer.get(bArr3);
                oc0Var.l.add(bArr3);
            }
        } else {
            oc0Var.i = -1;
            oc0Var.j = -1;
            oc0Var.k = -1;
        }
        this.a = oc0Var;
    }

    public final void d(int i) {
        dp1.r(f94.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        dp1.r(f94.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override // z1
    public final void getContent(ByteBuffer byteBuffer) {
        dp1.r(f94.c(y, this, this, byteBuffer));
        oc0 oc0Var = this.a;
        uue.f(oc0Var.a, byteBuffer);
        byteBuffer.put((byte) (oc0Var.b & lq7.d4));
        byteBuffer.put((byte) (oc0Var.c & lq7.d4));
        byteBuffer.put((byte) (oc0Var.d & lq7.d4));
        lu7 lu7Var = new lu7(byteBuffer, (byte) 2);
        lu7Var.c(oc0Var.m, 6);
        lu7Var.c(oc0Var.e, 2);
        lu7Var.c(oc0Var.n, 3);
        lu7Var.c(oc0Var.g.size(), 5);
        ArrayList arrayList = oc0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            uue.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (oc0Var.g.size() & lq7.d4));
        ArrayList arrayList2 = oc0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            uue.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (oc0Var.h) {
            int i4 = oc0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                lu7 lu7Var2 = new lu7(byteBuffer, (byte) 2);
                lu7Var2.c(oc0Var.o, 6);
                lu7Var2.c(oc0Var.i, 2);
                lu7Var2.c(oc0Var.p, 5);
                lu7Var2.c(oc0Var.j, 3);
                lu7Var2.c(oc0Var.q, 5);
                lu7Var2.c(oc0Var.k, 3);
                ArrayList arrayList3 = oc0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    uue.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override // z1
    public final long getContentSize() {
        int i;
        dp1.r(f94.b(x, this, this));
        oc0 oc0Var = this.a;
        ArrayList arrayList = oc0Var.f;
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
        ArrayList arrayList2 = oc0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (!oc0Var.h || ((i = oc0Var.b) != 100 && i != 110 && i != 122 && i != 144)) {
            return j2;
        }
        long j3 = j2 + 4;
        ArrayList arrayList3 = oc0Var.l;
        int size3 = arrayList3.size();
        while (i2 < size3) {
            Object obj3 = arrayList3.get(i2);
            i2++;
            j3 = j3 + 2 + ((byte[]) obj3).length;
        }
        return j3;
    }

    public final String toString() {
        a3d b2 = f94.b(E, this, this);
        qf9.a().getClass();
        qf9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
