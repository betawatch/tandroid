// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hf0 extends y1 {
    public static final /* synthetic */ sp4 H;
    public static final /* synthetic */ sp4 b;
    public static final /* synthetic */ sp4 c;
    public static final /* synthetic */ sp4 d;
    public static final /* synthetic */ sp4 e;
    public static final /* synthetic */ sp4 f;
    public static final /* synthetic */ sp4 h;
    public static final /* synthetic */ sp4 n;
    public static final /* synthetic */ sp4 r;
    public static final /* synthetic */ sp4 s;
    public static final /* synthetic */ sp4 w;
    public static final /* synthetic */ sp4 x;
    public static final /* synthetic */ sp4 y;
    public if0 a;

    static {
        hg4 hg4Var = new hg4(hf0.class, "AvcConfigurationBox.java");
        hg4Var.e(hg4Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        hg4Var.e(hg4Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = hg4Var.e(hg4Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = hg4Var.e(hg4Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = hg4Var.e(hg4Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = hg4Var.e(hg4Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        hg4Var.e(hg4Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = hg4Var.e(hg4Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        hg4Var.e(hg4Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = hg4Var.e(hg4Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        hg4Var.e(hg4Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = hg4Var.e(hg4Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        hg4Var.e(hg4Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        hg4Var.e(hg4Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        hg4Var.e(hg4Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        hg4Var.e(hg4Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        hg4Var.e(hg4Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = hg4Var.e(hg4Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = hg4Var.e(hg4Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        hg4Var.e(hg4Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        hg4Var.e(hg4Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        hg4Var.e(hg4Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        H = hg4Var.e(hg4Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        hg4Var.e(hg4Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        hg4Var.e(hg4Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        hg4Var.e(hg4Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        hg4Var.e(hg4Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = hg4Var.e(hg4Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = hg4Var.e(hg4Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = hg4Var.e(hg4Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
    }

    @Override // y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        int i;
        if0 if0Var = new if0();
        if0Var.f = new ArrayList();
        if0Var.g = new ArrayList();
        if0Var.h = true;
        if0Var.i = 1;
        if0Var.j = 0;
        if0Var.k = 0;
        if0Var.l = new ArrayList();
        if0Var.m = 63;
        if0Var.n = 7;
        if0Var.o = 31;
        if0Var.p = 31;
        if0Var.q = 31;
        if0Var.a = ldf.i(byteBuffer);
        if0Var.b = ldf.a(byteBuffer.get());
        if0Var.c = ldf.a(byteBuffer.get());
        if0Var.d = ldf.a(byteBuffer.get());
        v68 v68Var = new v68(byteBuffer, (byte) 1);
        if0Var.m = v68Var.a(6);
        if0Var.e = v68Var.a(2);
        if0Var.n = v68Var.a(3);
        int a = v68Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[ldf.f(byteBuffer)];
            byteBuffer.get(bArr);
            if0Var.f.add(bArr);
        }
        long a2 = ldf.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[ldf.f(byteBuffer)];
            byteBuffer.get(bArr2);
            if0Var.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            if0Var.h = false;
        }
        if (if0Var.h && ((i = if0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            v68 v68Var2 = new v68(byteBuffer, (byte) 1);
            if0Var.o = v68Var2.a(6);
            if0Var.i = v68Var2.a(2);
            if0Var.p = v68Var2.a(5);
            if0Var.j = v68Var2.a(3);
            if0Var.q = v68Var2.a(5);
            if0Var.k = v68Var2.a(3);
            long a3 = ldf.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[ldf.f(byteBuffer)];
                byteBuffer.get(bArr3);
                if0Var.l.add(bArr3);
            }
        } else {
            if0Var.i = -1;
            if0Var.j = -1;
            if0Var.k = -1;
        }
        this.a = if0Var;
    }

    public final void d(int i) {
        bs1.q(hg4.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        bs1.q(hg4.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override // y1
    public final void getContent(ByteBuffer byteBuffer) {
        bs1.q(hg4.c(y, this, this, byteBuffer));
        if0 if0Var = this.a;
        odf.f(if0Var.a, byteBuffer);
        byteBuffer.put((byte) (if0Var.b & v28.d4));
        byteBuffer.put((byte) (if0Var.c & v28.d4));
        byteBuffer.put((byte) (if0Var.d & v28.d4));
        v68 v68Var = new v68(byteBuffer, (byte) 2);
        v68Var.c(if0Var.m, 6);
        v68Var.c(if0Var.e, 2);
        v68Var.c(if0Var.n, 3);
        v68Var.c(if0Var.g.size(), 5);
        ArrayList arrayList = if0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            odf.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (if0Var.g.size() & v28.d4));
        ArrayList arrayList2 = if0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            odf.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (if0Var.h) {
            int i4 = if0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                v68 v68Var2 = new v68(byteBuffer, (byte) 2);
                v68Var2.c(if0Var.o, 6);
                v68Var2.c(if0Var.i, 2);
                v68Var2.c(if0Var.p, 5);
                v68Var2.c(if0Var.j, 3);
                v68Var2.c(if0Var.q, 5);
                v68Var2.c(if0Var.k, 3);
                ArrayList arrayList3 = if0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    odf.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override // y1
    public final long getContentSize() {
        int i;
        bs1.q(hg4.b(x, this, this));
        if0 if0Var = this.a;
        ArrayList arrayList = if0Var.f;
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
        ArrayList arrayList2 = if0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (!if0Var.h || ((i = if0Var.b) != 100 && i != 110 && i != 122 && i != 144)) {
            return j2;
        }
        long j3 = j2 + 4;
        ArrayList arrayList3 = if0Var.l;
        int size3 = arrayList3.size();
        while (i2 < size3) {
            Object obj3 = arrayList3.get(i2);
            i2++;
            j3 = j3 + 2 + ((byte[]) obj3).length;
        }
        return j3;
    }

    public final String toString() {
        qqa b2 = hg4.b(H, this, this);
        ss9.a().getClass();
        ss9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
