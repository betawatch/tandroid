// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ff0 extends y1 {
    public static final /* synthetic */ yo4 H;
    public static final /* synthetic */ yo4 b;
    public static final /* synthetic */ yo4 c;
    public static final /* synthetic */ yo4 d;
    public static final /* synthetic */ yo4 e;
    public static final /* synthetic */ yo4 f;
    public static final /* synthetic */ yo4 h;
    public static final /* synthetic */ yo4 n;
    public static final /* synthetic */ yo4 r;
    public static final /* synthetic */ yo4 s;
    public static final /* synthetic */ yo4 w;
    public static final /* synthetic */ yo4 x;
    public static final /* synthetic */ yo4 y;
    public gf0 a;

    static {
        bg4 bg4Var = new bg4(ff0.class, "AvcConfigurationBox.java");
        bg4Var.e(bg4Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        bg4Var.e(bg4Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = bg4Var.e(bg4Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = bg4Var.e(bg4Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = bg4Var.e(bg4Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = bg4Var.e(bg4Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        bg4Var.e(bg4Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = bg4Var.e(bg4Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        bg4Var.e(bg4Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = bg4Var.e(bg4Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        bg4Var.e(bg4Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = bg4Var.e(bg4Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        bg4Var.e(bg4Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        bg4Var.e(bg4Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        bg4Var.e(bg4Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        bg4Var.e(bg4Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        bg4Var.e(bg4Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = bg4Var.e(bg4Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = bg4Var.e(bg4Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        bg4Var.e(bg4Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        bg4Var.e(bg4Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        bg4Var.e(bg4Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        H = bg4Var.e(bg4Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        bg4Var.e(bg4Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        bg4Var.e(bg4Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        bg4Var.e(bg4Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        bg4Var.e(bg4Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = bg4Var.e(bg4Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = bg4Var.e(bg4Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = bg4Var.e(bg4Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
    }

    @Override // y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        int i;
        gf0 gf0Var = new gf0();
        gf0Var.f = new ArrayList();
        gf0Var.g = new ArrayList();
        gf0Var.h = true;
        gf0Var.i = 1;
        gf0Var.j = 0;
        gf0Var.k = 0;
        gf0Var.l = new ArrayList();
        gf0Var.m = 63;
        gf0Var.n = 7;
        gf0Var.o = 31;
        gf0Var.p = 31;
        gf0Var.q = 31;
        gf0Var.a = owg.i(byteBuffer);
        gf0Var.b = owg.a(byteBuffer.get());
        gf0Var.c = owg.a(byteBuffer.get());
        gf0Var.d = owg.a(byteBuffer.get());
        q68 q68Var = new q68(byteBuffer, (byte) 1);
        gf0Var.m = q68Var.a(6);
        gf0Var.e = q68Var.a(2);
        gf0Var.n = q68Var.a(3);
        int a = q68Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[owg.f(byteBuffer)];
            byteBuffer.get(bArr);
            gf0Var.f.add(bArr);
        }
        long a2 = owg.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[owg.f(byteBuffer)];
            byteBuffer.get(bArr2);
            gf0Var.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            gf0Var.h = false;
        }
        if (gf0Var.h && ((i = gf0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            q68 q68Var2 = new q68(byteBuffer, (byte) 1);
            gf0Var.o = q68Var2.a(6);
            gf0Var.i = q68Var2.a(2);
            gf0Var.p = q68Var2.a(5);
            gf0Var.j = q68Var2.a(3);
            gf0Var.q = q68Var2.a(5);
            gf0Var.k = q68Var2.a(3);
            long a3 = owg.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[owg.f(byteBuffer)];
                byteBuffer.get(bArr3);
                gf0Var.l.add(bArr3);
            }
        } else {
            gf0Var.i = -1;
            gf0Var.j = -1;
            gf0Var.k = -1;
        }
        this.a = gf0Var;
    }

    public final void d(int i) {
        wr1.q(bg4.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        wr1.q(bg4.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override // y1
    public final void getContent(ByteBuffer byteBuffer) {
        wr1.q(bg4.c(y, this, this, byteBuffer));
        gf0 gf0Var = this.a;
        swg.f(gf0Var.a, byteBuffer);
        byteBuffer.put((byte) (gf0Var.b & q28.d4));
        byteBuffer.put((byte) (gf0Var.c & q28.d4));
        byteBuffer.put((byte) (gf0Var.d & q28.d4));
        q68 q68Var = new q68(byteBuffer, (byte) 2);
        q68Var.c(gf0Var.m, 6);
        q68Var.c(gf0Var.e, 2);
        q68Var.c(gf0Var.n, 3);
        q68Var.c(gf0Var.g.size(), 5);
        ArrayList arrayList = gf0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            swg.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (gf0Var.g.size() & q28.d4));
        ArrayList arrayList2 = gf0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            swg.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (gf0Var.h) {
            int i4 = gf0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                q68 q68Var2 = new q68(byteBuffer, (byte) 2);
                q68Var2.c(gf0Var.o, 6);
                q68Var2.c(gf0Var.i, 2);
                q68Var2.c(gf0Var.p, 5);
                q68Var2.c(gf0Var.j, 3);
                q68Var2.c(gf0Var.q, 5);
                q68Var2.c(gf0Var.k, 3);
                ArrayList arrayList3 = gf0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    swg.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override // y1
    public final long getContentSize() {
        int i;
        wr1.q(bg4.b(x, this, this));
        gf0 gf0Var = this.a;
        ArrayList arrayList = gf0Var.f;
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
        ArrayList arrayList2 = gf0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (!gf0Var.h || ((i = gf0Var.b) != 100 && i != 110 && i != 122 && i != 144)) {
            return j2;
        }
        long j3 = j2 + 4;
        ArrayList arrayList3 = gf0Var.l;
        int size3 = arrayList3.size();
        while (i2 < size3) {
            Object obj3 = arrayList3.get(i2);
            i2++;
            j3 = j3 + 2 + ((byte[]) obj3).length;
        }
        return j3;
    }

    public final String toString() {
        e4f b2 = bg4.b(H, this, this);
        ms9.a().getClass();
        ms9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
