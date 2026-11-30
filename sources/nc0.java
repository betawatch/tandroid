// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nc0 extends z1 {
    public static final /* synthetic */ ui4 E;
    public static final /* synthetic */ ui4 b;
    public static final /* synthetic */ ui4 c;
    public static final /* synthetic */ ui4 d;
    public static final /* synthetic */ ui4 e;
    public static final /* synthetic */ ui4 f;
    public static final /* synthetic */ ui4 h;
    public static final /* synthetic */ ui4 n;
    public static final /* synthetic */ ui4 r;
    public static final /* synthetic */ ui4 s;
    public static final /* synthetic */ ui4 w;
    public static final /* synthetic */ ui4 x;
    public static final /* synthetic */ ui4 y;
    public oc0 a;

    static {
        d94 d94Var = new d94(nc0.class, "AvcConfigurationBox.java");
        d94Var.e(d94Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        d94Var.e(d94Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = d94Var.e(d94Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = d94Var.e(d94Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = d94Var.e(d94Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = d94Var.e(d94Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        d94Var.e(d94Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = d94Var.e(d94Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        d94Var.e(d94Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = d94Var.e(d94Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        d94Var.e(d94Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = d94Var.e(d94Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        d94Var.e(d94Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        d94Var.e(d94Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        d94Var.e(d94Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        d94Var.e(d94Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        d94Var.e(d94Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = d94Var.e(d94Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = d94Var.e(d94Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        d94Var.e(d94Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        d94Var.e(d94Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        d94Var.e(d94Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        E = d94Var.e(d94Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        d94Var.e(d94Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        d94Var.e(d94Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        d94Var.e(d94Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        d94Var.e(d94Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = d94Var.e(d94Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = d94Var.e(d94Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = d94Var.e(d94Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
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
        oc0Var.a = wse.i(byteBuffer);
        oc0Var.b = wse.a(byteBuffer.get());
        oc0Var.c = wse.a(byteBuffer.get());
        oc0Var.d = wse.a(byteBuffer.get());
        dt7 dt7Var = new dt7(byteBuffer, (byte) 1);
        oc0Var.m = dt7Var.a(6);
        oc0Var.e = dt7Var.a(2);
        oc0Var.n = dt7Var.a(3);
        int a = dt7Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[wse.f(byteBuffer)];
            byteBuffer.get(bArr);
            oc0Var.f.add(bArr);
        }
        long a2 = wse.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[wse.f(byteBuffer)];
            byteBuffer.get(bArr2);
            oc0Var.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            oc0Var.h = false;
        }
        if (oc0Var.h && ((i = oc0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            dt7 dt7Var2 = new dt7(byteBuffer, (byte) 1);
            oc0Var.o = dt7Var2.a(6);
            oc0Var.i = dt7Var2.a(2);
            oc0Var.p = dt7Var2.a(5);
            oc0Var.j = dt7Var2.a(3);
            oc0Var.q = dt7Var2.a(5);
            oc0Var.k = dt7Var2.a(3);
            long a3 = wse.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[wse.f(byteBuffer)];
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
        dp1.r(d94.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        dp1.r(d94.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override // z1
    public final void getContent(ByteBuffer byteBuffer) {
        dp1.r(d94.c(y, this, this, byteBuffer));
        oc0 oc0Var = this.a;
        xse.f(oc0Var.a, byteBuffer);
        byteBuffer.put((byte) (oc0Var.b & ep7.d4));
        byteBuffer.put((byte) (oc0Var.c & ep7.d4));
        byteBuffer.put((byte) (oc0Var.d & ep7.d4));
        dt7 dt7Var = new dt7(byteBuffer, (byte) 2);
        dt7Var.c(oc0Var.m, 6);
        dt7Var.c(oc0Var.e, 2);
        dt7Var.c(oc0Var.n, 3);
        dt7Var.c(oc0Var.g.size(), 5);
        ArrayList arrayList = oc0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            xse.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (oc0Var.g.size() & ep7.d4));
        ArrayList arrayList2 = oc0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            xse.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (oc0Var.h) {
            int i4 = oc0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                dt7 dt7Var2 = new dt7(byteBuffer, (byte) 2);
                dt7Var2.c(oc0Var.o, 6);
                dt7Var2.c(oc0Var.i, 2);
                dt7Var2.c(oc0Var.p, 5);
                dt7Var2.c(oc0Var.j, 3);
                dt7Var2.c(oc0Var.q, 5);
                dt7Var2.c(oc0Var.k, 3);
                ArrayList arrayList3 = oc0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    xse.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override // z1
    public final long getContentSize() {
        int i;
        dp1.r(d94.b(x, this, this));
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
        i1d b2 = d94.b(E, this, this);
        je9.a().getClass();
        je9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
