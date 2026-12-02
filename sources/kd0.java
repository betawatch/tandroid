// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class kd0 extends z1 {
    public static final /* synthetic */ gj4 E;
    public static final /* synthetic */ gj4 b;
    public static final /* synthetic */ gj4 c;
    public static final /* synthetic */ gj4 d;
    public static final /* synthetic */ gj4 e;
    public static final /* synthetic */ gj4 f;
    public static final /* synthetic */ gj4 h;
    public static final /* synthetic */ gj4 n;
    public static final /* synthetic */ gj4 r;
    public static final /* synthetic */ gj4 s;
    public static final /* synthetic */ gj4 w;
    public static final /* synthetic */ gj4 x;
    public static final /* synthetic */ gj4 y;
    public ld0 a;

    static {
        va4 va4Var = new va4(kd0.class, "AvcConfigurationBox.java");
        va4Var.e(va4Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        va4Var.e(va4Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = va4Var.e(va4Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = va4Var.e(va4Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = va4Var.e(va4Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = va4Var.e(va4Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        va4Var.e(va4Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = va4Var.e(va4Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        va4Var.e(va4Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = va4Var.e(va4Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        va4Var.e(va4Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = va4Var.e(va4Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        va4Var.e(va4Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        va4Var.e(va4Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        va4Var.e(va4Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        va4Var.e(va4Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        va4Var.e(va4Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = va4Var.e(va4Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = va4Var.e(va4Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        va4Var.e(va4Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        va4Var.e(va4Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        va4Var.e(va4Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        E = va4Var.e(va4Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        va4Var.e(va4Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        va4Var.e(va4Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        va4Var.e(va4Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        va4Var.e(va4Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = va4Var.e(va4Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = va4Var.e(va4Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = va4Var.e(va4Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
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
        ld0Var.a = vwe.i(byteBuffer);
        ld0Var.b = vwe.a(byteBuffer.get());
        ld0Var.c = vwe.a(byteBuffer.get());
        ld0Var.d = vwe.a(byteBuffer.get());
        gw7 gw7Var = new gw7(byteBuffer, (byte) 1);
        ld0Var.m = gw7Var.a(6);
        ld0Var.e = gw7Var.a(2);
        ld0Var.n = gw7Var.a(3);
        int a = gw7Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[vwe.f(byteBuffer)];
            byteBuffer.get(bArr);
            ld0Var.f.add(bArr);
        }
        long a2 = vwe.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[vwe.f(byteBuffer)];
            byteBuffer.get(bArr2);
            ld0Var.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            ld0Var.h = false;
        }
        if (ld0Var.h && ((i = ld0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            gw7 gw7Var2 = new gw7(byteBuffer, (byte) 1);
            ld0Var.o = gw7Var2.a(6);
            ld0Var.i = gw7Var2.a(2);
            ld0Var.p = gw7Var2.a(5);
            ld0Var.j = gw7Var2.a(3);
            ld0Var.q = gw7Var2.a(5);
            ld0Var.k = gw7Var2.a(3);
            long a3 = vwe.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[vwe.f(byteBuffer)];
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
        cq1.r(va4.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        cq1.r(va4.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override // z1
    public final void getContent(ByteBuffer byteBuffer) {
        cq1.r(va4.c(y, this, this, byteBuffer));
        ld0 ld0Var = this.a;
        xwe.f(ld0Var.a, byteBuffer);
        byteBuffer.put((byte) (ld0Var.b & es7.d4));
        byteBuffer.put((byte) (ld0Var.c & es7.d4));
        byteBuffer.put((byte) (ld0Var.d & es7.d4));
        gw7 gw7Var = new gw7(byteBuffer, (byte) 2);
        gw7Var.c(ld0Var.m, 6);
        gw7Var.c(ld0Var.e, 2);
        gw7Var.c(ld0Var.n, 3);
        gw7Var.c(ld0Var.g.size(), 5);
        ArrayList arrayList = ld0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            xwe.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (ld0Var.g.size() & es7.d4));
        ArrayList arrayList2 = ld0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            xwe.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (ld0Var.h) {
            int i4 = ld0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                gw7 gw7Var2 = new gw7(byteBuffer, (byte) 2);
                gw7Var2.c(ld0Var.o, 6);
                gw7Var2.c(ld0Var.i, 2);
                gw7Var2.c(ld0Var.p, 5);
                gw7Var2.c(ld0Var.j, 3);
                gw7Var2.c(ld0Var.q, 5);
                gw7Var2.c(ld0Var.k, 3);
                ArrayList arrayList3 = ld0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    xwe.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override // z1
    public final long getContentSize() {
        int i;
        cq1.r(va4.b(x, this, this));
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
        d5d b2 = va4.b(E, this, this);
        kh9.a().getClass();
        kh9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
