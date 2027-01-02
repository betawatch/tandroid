// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ge0 extends y1 {
    public static final /* synthetic */ ya3 H;
    public static final /* synthetic */ ya3 b;
    public static final /* synthetic */ ya3 c;
    public static final /* synthetic */ ya3 d;
    public static final /* synthetic */ ya3 e;
    public static final /* synthetic */ ya3 f;
    public static final /* synthetic */ ya3 h;
    public static final /* synthetic */ ya3 n;
    public static final /* synthetic */ ya3 r;
    public static final /* synthetic */ ya3 s;
    public static final /* synthetic */ ya3 w;
    public static final /* synthetic */ ya3 x;
    public static final /* synthetic */ ya3 y;
    public he0 a;

    static {
        u84 u84Var = new u84(ge0.class, "AvcConfigurationBox.java");
        u84Var.e(u84Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        u84Var.e(u84Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = u84Var.e(u84Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = u84Var.e(u84Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = u84Var.e(u84Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = u84Var.e(u84Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        u84Var.e(u84Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = u84Var.e(u84Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        u84Var.e(u84Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = u84Var.e(u84Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        u84Var.e(u84Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = u84Var.e(u84Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        u84Var.e(u84Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        u84Var.e(u84Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        u84Var.e(u84Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        u84Var.e(u84Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        u84Var.e(u84Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = u84Var.e(u84Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = u84Var.e(u84Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        u84Var.e(u84Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        u84Var.e(u84Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        u84Var.e(u84Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        H = u84Var.e(u84Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        u84Var.e(u84Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        u84Var.e(u84Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        u84Var.e(u84Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        u84Var.e(u84Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = u84Var.e(u84Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = u84Var.e(u84Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = u84Var.e(u84Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
    }

    @Override // y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        int i;
        he0 he0Var = new he0();
        he0Var.f = new ArrayList();
        he0Var.g = new ArrayList();
        he0Var.h = true;
        he0Var.i = 1;
        he0Var.j = 0;
        he0Var.k = 0;
        he0Var.l = new ArrayList();
        he0Var.m = 63;
        he0Var.n = 7;
        he0Var.o = 31;
        he0Var.p = 31;
        he0Var.q = 31;
        he0Var.a = l1i.i(byteBuffer);
        he0Var.b = l1i.a(byteBuffer.get());
        he0Var.c = l1i.a(byteBuffer.get());
        he0Var.d = l1i.a(byteBuffer.get());
        qu7 qu7Var = new qu7(byteBuffer, (byte) 1);
        he0Var.m = qu7Var.a(6);
        he0Var.e = qu7Var.a(2);
        he0Var.n = qu7Var.a(3);
        int a = qu7Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[l1i.f(byteBuffer)];
            byteBuffer.get(bArr);
            he0Var.f.add(bArr);
        }
        long a2 = l1i.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[l1i.f(byteBuffer)];
            byteBuffer.get(bArr2);
            he0Var.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            he0Var.h = false;
        }
        if (he0Var.h && ((i = he0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            qu7 qu7Var2 = new qu7(byteBuffer, (byte) 1);
            he0Var.o = qu7Var2.a(6);
            he0Var.i = qu7Var2.a(2);
            he0Var.p = qu7Var2.a(5);
            he0Var.j = qu7Var2.a(3);
            he0Var.q = qu7Var2.a(5);
            he0Var.k = qu7Var2.a(3);
            long a3 = l1i.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[l1i.f(byteBuffer)];
                byteBuffer.get(bArr3);
                he0Var.l.add(bArr3);
            }
        } else {
            he0Var.i = -1;
            he0Var.j = -1;
            he0Var.k = -1;
        }
        this.a = he0Var;
    }

    public final void d(int i) {
        op1.q(u84.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        op1.q(u84.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override // y1
    public final void getContent(ByteBuffer byteBuffer) {
        op1.q(u84.c(y, this, this, byteBuffer));
        he0 he0Var = this.a;
        o1i.f(he0Var.a, byteBuffer);
        byteBuffer.put((byte) (he0Var.b & jq7.d4));
        byteBuffer.put((byte) (he0Var.c & jq7.d4));
        byteBuffer.put((byte) (he0Var.d & jq7.d4));
        qu7 qu7Var = new qu7(byteBuffer, (byte) 2);
        qu7Var.c(he0Var.m, 6);
        qu7Var.c(he0Var.e, 2);
        qu7Var.c(he0Var.n, 3);
        qu7Var.c(he0Var.g.size(), 5);
        ArrayList arrayList = he0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            o1i.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (he0Var.g.size() & jq7.d4));
        ArrayList arrayList2 = he0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            o1i.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (he0Var.h) {
            int i4 = he0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                qu7 qu7Var2 = new qu7(byteBuffer, (byte) 2);
                qu7Var2.c(he0Var.o, 6);
                qu7Var2.c(he0Var.i, 2);
                qu7Var2.c(he0Var.p, 5);
                qu7Var2.c(he0Var.j, 3);
                qu7Var2.c(he0Var.q, 5);
                qu7Var2.c(he0Var.k, 3);
                ArrayList arrayList3 = he0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    o1i.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override // y1
    public final long getContentSize() {
        int i;
        op1.q(u84.b(x, this, this));
        he0 he0Var = this.a;
        ArrayList arrayList = he0Var.f;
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
        ArrayList arrayList2 = he0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (!he0Var.h || ((i = he0Var.b) != 100 && i != 110 && i != 122 && i != 144)) {
            return j2;
        }
        long j3 = j2 + 4;
        ArrayList arrayList3 = he0Var.l;
        int size3 = arrayList3.size();
        while (i2 < size3) {
            Object obj3 = arrayList3.get(i2);
            i2++;
            j3 = j3 + 2 + ((byte[]) obj3).length;
        }
        return j3;
    }

    public final String toString() {
        m7g b2 = u84.b(H, this, this);
        uc9.a().getClass();
        uc9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
