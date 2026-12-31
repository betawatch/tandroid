// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class he0 extends y1 {
    public static final /* synthetic */ lh3 H;
    public static final /* synthetic */ lh3 b;
    public static final /* synthetic */ lh3 c;
    public static final /* synthetic */ lh3 d;
    public static final /* synthetic */ lh3 e;
    public static final /* synthetic */ lh3 f;
    public static final /* synthetic */ lh3 h;
    public static final /* synthetic */ lh3 n;
    public static final /* synthetic */ lh3 r;
    public static final /* synthetic */ lh3 s;
    public static final /* synthetic */ lh3 w;
    public static final /* synthetic */ lh3 x;
    public static final /* synthetic */ lh3 y;
    public ie0 a;

    static {
        ma4 ma4Var = new ma4(he0.class, "AvcConfigurationBox.java");
        ma4Var.e(ma4Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ma4Var.e(ma4Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = ma4Var.e(ma4Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = ma4Var.e(ma4Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = ma4Var.e(ma4Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = ma4Var.e(ma4Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        ma4Var.e(ma4Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = ma4Var.e(ma4Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        ma4Var.e(ma4Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = ma4Var.e(ma4Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        ma4Var.e(ma4Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = ma4Var.e(ma4Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        ma4Var.e(ma4Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ma4Var.e(ma4Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        ma4Var.e(ma4Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        ma4Var.e(ma4Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        ma4Var.e(ma4Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = ma4Var.e(ma4Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = ma4Var.e(ma4Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        ma4Var.e(ma4Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        ma4Var.e(ma4Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        ma4Var.e(ma4Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        H = ma4Var.e(ma4Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        ma4Var.e(ma4Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ma4Var.e(ma4Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ma4Var.e(ma4Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        ma4Var.e(ma4Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = ma4Var.e(ma4Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = ma4Var.e(ma4Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = ma4Var.e(ma4Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
    }

    @Override // y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        int i;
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
        ie0Var.a = i1i.i(byteBuffer);
        ie0Var.b = i1i.a(byteBuffer.get());
        ie0Var.c = i1i.a(byteBuffer.get());
        ie0Var.d = i1i.a(byteBuffer.get());
        gx7 gx7Var = new gx7(byteBuffer, (byte) 1);
        ie0Var.m = gx7Var.a(6);
        ie0Var.e = gx7Var.a(2);
        ie0Var.n = gx7Var.a(3);
        int a = gx7Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[i1i.f(byteBuffer)];
            byteBuffer.get(bArr);
            ie0Var.f.add(bArr);
        }
        long a2 = i1i.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[i1i.f(byteBuffer)];
            byteBuffer.get(bArr2);
            ie0Var.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            ie0Var.h = false;
        }
        if (ie0Var.h && ((i = ie0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            gx7 gx7Var2 = new gx7(byteBuffer, (byte) 1);
            ie0Var.o = gx7Var2.a(6);
            ie0Var.i = gx7Var2.a(2);
            ie0Var.p = gx7Var2.a(5);
            ie0Var.j = gx7Var2.a(3);
            ie0Var.q = gx7Var2.a(5);
            ie0Var.k = gx7Var2.a(3);
            long a3 = i1i.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[i1i.f(byteBuffer)];
                byteBuffer.get(bArr3);
                ie0Var.l.add(bArr3);
            }
        } else {
            ie0Var.i = -1;
            ie0Var.j = -1;
            ie0Var.k = -1;
        }
        this.a = ie0Var;
    }

    public final void d(int i) {
        vp1.q(ma4.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        vp1.q(ma4.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override // y1
    public final void getContent(ByteBuffer byteBuffer) {
        vp1.q(ma4.c(y, this, this, byteBuffer));
        ie0 ie0Var = this.a;
        l1i.f(ie0Var.a, byteBuffer);
        byteBuffer.put((byte) (ie0Var.b & ws7.d4));
        byteBuffer.put((byte) (ie0Var.c & ws7.d4));
        byteBuffer.put((byte) (ie0Var.d & ws7.d4));
        gx7 gx7Var = new gx7(byteBuffer, (byte) 2);
        gx7Var.c(ie0Var.m, 6);
        gx7Var.c(ie0Var.e, 2);
        gx7Var.c(ie0Var.n, 3);
        gx7Var.c(ie0Var.g.size(), 5);
        ArrayList arrayList = ie0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            l1i.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (ie0Var.g.size() & ws7.d4));
        ArrayList arrayList2 = ie0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            l1i.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (ie0Var.h) {
            int i4 = ie0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                gx7 gx7Var2 = new gx7(byteBuffer, (byte) 2);
                gx7Var2.c(ie0Var.o, 6);
                gx7Var2.c(ie0Var.i, 2);
                gx7Var2.c(ie0Var.p, 5);
                gx7Var2.c(ie0Var.j, 3);
                gx7Var2.c(ie0Var.q, 5);
                gx7Var2.c(ie0Var.k, 3);
                ArrayList arrayList3 = ie0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    l1i.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override // y1
    public final long getContentSize() {
        int i;
        vp1.q(ma4.b(x, this, this));
        ie0 ie0Var = this.a;
        ArrayList arrayList = ie0Var.f;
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
        ArrayList arrayList2 = ie0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (!ie0Var.h || ((i = ie0Var.b) != 100 && i != 110 && i != 122 && i != 144)) {
            return j2;
        }
        long j3 = j2 + 4;
        ArrayList arrayList3 = ie0Var.l;
        int size3 = arrayList3.size();
        while (i2 < size3) {
            Object obj3 = arrayList3.get(i2);
            i2++;
            j3 = j3 + 2 + ((byte[]) obj3).length;
        }
        return j3;
    }

    public final String toString() {
        sca b2 = ma4.b(H, this, this);
        ng9.a().getClass();
        ng9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
