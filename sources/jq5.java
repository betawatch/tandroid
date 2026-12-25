// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jq5 implements d24 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final yga a;
    public final yd8 b;
    public final boolean[] c = new boolean[4];
    public final hq5 d;
    public final ox7 e;
    public iq5 f;
    public long g;
    public String h;
    public llc i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public jq5(yga ygaVar) {
        this.a = ygaVar;
        hq5 hq5Var = new hq5();
        hq5Var.e = new byte[128];
        this.d = hq5Var;
        this.k = -9223372036854775807L;
        this.e = new ox7(v28.H2);
        this.b = new yd8();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // d24
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(yd8 yd8Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = yd8Var.b;
        int i6 = yd8Var.c;
        byte[] bArr = yd8Var.a;
        this.g += yd8Var.a();
        this.i.e(yd8Var.a(), yd8Var);
        while (true) {
            int b = b3e.b(bArr, i5, i6, this.c);
            hq5 hq5Var = this.d;
            ox7 ox7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    hq5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (ox7Var != null) {
                    ox7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = yd8Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    hq5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = hq5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            b2e.g("H263Reader", "Unexpected start code value");
                            hq5Var.c = false;
                            hq5Var.a = 0;
                            hq5Var.d = (byte) 0;
                        } else {
                            hq5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                qac.e();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                hq5Var.a -= i10;
                                hq5Var.c = false;
                                llc llcVar = this.i;
                                int i11 = hq5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) hq5Var.e, hq5Var.a);
                                bh1 bh1Var = new bh1(copyOf.length, copyOf);
                                bh1Var.o(i11);
                                bh1Var.o(4);
                                bh1Var.m();
                                bh1Var.n(8);
                                if (bh1Var.e()) {
                                    bh1Var.n(4);
                                    bh1Var.n(3);
                                }
                                int f2 = bh1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = bh1Var.f(8);
                                    int f4 = bh1Var.f(8);
                                    if (f4 == 0) {
                                        b2e.g("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (bh1Var.e()) {
                                            bh1Var.n(2);
                                            bh1Var.n(1);
                                            if (bh1Var.e()) {
                                                bh1Var.n(15);
                                                bh1Var.m();
                                                bh1Var.n(15);
                                                bh1Var.m();
                                                bh1Var.n(15);
                                                bh1Var.m();
                                                bh1Var.n(3);
                                                bh1Var.n(11);
                                                bh1Var.m();
                                                bh1Var.n(15);
                                                bh1Var.m();
                                            }
                                        }
                                        if (bh1Var.f(2) != 0) {
                                            b2e.g("H263Reader", "Unhandled video object layer shape");
                                        }
                                        bh1Var.m();
                                        int f5 = bh1Var.f(16);
                                        bh1Var.m();
                                        if (bh1Var.e()) {
                                            if (f5 == 0) {
                                                b2e.g("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                bh1Var.n(i12);
                                            }
                                        }
                                        bh1Var.m();
                                        int f6 = bh1Var.f(13);
                                        bh1Var.m();
                                        int f7 = bh1Var.f(13);
                                        bh1Var.m();
                                        bh1Var.m();
                                        fx4 fx4Var = new fx4();
                                        fx4Var.a = str;
                                        fx4Var.r = lt7.n("video/mp2t");
                                        fx4Var.s = lt7.n("video/mp4v-es");
                                        fx4Var.z = f6;
                                        fx4Var.A = f7;
                                        fx4Var.H = f;
                                        fx4Var.v = Collections.singletonList(copyOf);
                                        bxb.t(fx4Var, llcVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (bh1Var.e()) {
                                        }
                                        if (bh1Var.f(2) != 0) {
                                        }
                                        bh1Var.m();
                                        int f52 = bh1Var.f(16);
                                        bh1Var.m();
                                        if (bh1Var.e()) {
                                        }
                                        bh1Var.m();
                                        int f62 = bh1Var.f(13);
                                        bh1Var.m();
                                        int f72 = bh1Var.f(13);
                                        bh1Var.m();
                                        bh1Var.m();
                                        fx4 fx4Var2 = new fx4();
                                        fx4Var2.a = str;
                                        fx4Var2.r = lt7.n("video/mp2t");
                                        fx4Var2.s = lt7.n("video/mp4v-es");
                                        fx4Var2.z = f62;
                                        fx4Var2.A = f72;
                                        fx4Var2.H = f;
                                        fx4Var2.v = Collections.singletonList(copyOf);
                                        bxb.t(fx4Var2, llcVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (bh1Var.e()) {
                                    }
                                    if (bh1Var.f(2) != 0) {
                                    }
                                    bh1Var.m();
                                    int f522 = bh1Var.f(16);
                                    bh1Var.m();
                                    if (bh1Var.e()) {
                                    }
                                    bh1Var.m();
                                    int f622 = bh1Var.f(13);
                                    bh1Var.m();
                                    int f722 = bh1Var.f(13);
                                    bh1Var.m();
                                    bh1Var.m();
                                    fx4 fx4Var22 = new fx4();
                                    fx4Var22.a = str;
                                    fx4Var22.r = lt7.n("video/mp2t");
                                    fx4Var22.s = lt7.n("video/mp4v-es");
                                    fx4Var22.z = f622;
                                    fx4Var22.A = f722;
                                    fx4Var22.H = f;
                                    fx4Var22.v = Collections.singletonList(copyOf);
                                    bxb.t(fx4Var22, llcVar);
                                    this.j = true;
                                } else {
                                    b2e.g("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (bh1Var.e()) {
                                    }
                                    if (bh1Var.f(2) != 0) {
                                    }
                                    bh1Var.m();
                                    int f5222 = bh1Var.f(16);
                                    bh1Var.m();
                                    if (bh1Var.e()) {
                                    }
                                    bh1Var.m();
                                    int f6222 = bh1Var.f(13);
                                    bh1Var.m();
                                    int f7222 = bh1Var.f(13);
                                    bh1Var.m();
                                    bh1Var.m();
                                    fx4 fx4Var222 = new fx4();
                                    fx4Var222.a = str;
                                    fx4Var222.r = lt7.n("video/mp2t");
                                    fx4Var222.s = lt7.n("video/mp4v-es");
                                    fx4Var222.z = f6222;
                                    fx4Var222.A = f7222;
                                    fx4Var222.H = f;
                                    fx4Var222.v = Collections.singletonList(copyOf);
                                    bxb.t(fx4Var222, llcVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            b2e.g("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            hq5Var.c = false;
                            hq5Var.a = 0;
                            hq5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            hq5Var.b = hq5Var.a;
                            hq5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            b2e.g("H263Reader", "Unexpected start code value");
                            hq5Var.c = false;
                            hq5Var.a = 0;
                            hq5Var.d = (byte) 0;
                        } else {
                            hq5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        hq5Var.d = (byte) 1;
                        hq5Var.c = true;
                    }
                }
                hq5Var.b(i4, 3, hq5.f);
            }
            this.f.a(i5, b, bArr);
            if (ox7Var != null) {
                if (i9 > 0) {
                    ox7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (ox7Var.b(i3)) {
                    int m = b3e.m(ox7Var.e, ox7Var.d);
                    String str2 = swc.a;
                    byte[] bArr2 = ox7Var.d;
                    yd8 yd8Var2 = this.b;
                    yd8Var2.L(m, bArr2);
                    this.a.a(this.k, yd8Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (yd8Var.a[b + 2] == 1) {
                        ox7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    iq5 iq5Var = this.f;
                    long j = this.k;
                    iq5Var.e = i8;
                    iq5Var.d = false;
                    iq5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    iq5Var.c = i8 != 182 ? z : false;
                    iq5Var.f = 0;
                    iq5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            iq5 iq5Var2 = this.f;
            long j2 = this.k;
            iq5Var2.e = i8;
            iq5Var2.d = false;
            iq5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            iq5Var2.c = i8 != 182 ? z : false;
            iq5Var2.f = 0;
            iq5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // d24
    public final void c() {
        b3e.a(this.c);
        hq5 hq5Var = this.d;
        hq5Var.c = false;
        hq5Var.a = 0;
        hq5Var.d = (byte) 0;
        iq5 iq5Var = this.f;
        if (iq5Var != null) {
            iq5Var.b = false;
            iq5Var.c = false;
            iq5Var.d = false;
            iq5Var.e = -1;
        }
        ox7 ox7Var = this.e;
        if (ox7Var != null) {
            ox7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // d24
    public final void e() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        iq5 iq5Var = this.f;
        iq5Var.b = false;
        iq5Var.c = false;
        iq5Var.d = false;
        iq5Var.e = -1;
    }

    @Override // d24
    public final void f(int i, long j) {
        this.k = j;
    }

    @Override // d24
    public final void g(tf4 tf4Var, iqc iqcVar) {
        iqcVar.a();
        iqcVar.b();
        this.h = iqcVar.e;
        iqcVar.b();
        llc m1 = tf4Var.m1(iqcVar.d, 2);
        this.i = m1;
        this.f = new iq5(m1);
        this.a.b(tf4Var, iqcVar);
    }

    @Override // d24
    public final void d() {
    }
}
