// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pj5 implements nx3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final l7a a;
    public final z58 b;
    public final boolean[] c = new boolean[4];
    public final nj5 d;
    public final yp7 e;
    public oj5 f;
    public long g;
    public String h;
    public jac i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public pj5(l7a l7aVar) {
        this.a = l7aVar;
        nj5 nj5Var = new nj5();
        nj5Var.e = new byte[128];
        this.d = nj5Var;
        this.k = -9223372036854775807L;
        this.e = new yp7(dv7.H2);
        this.b = new z58();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // nx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(z58 z58Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = z58Var.b;
        int i6 = z58Var.c;
        byte[] bArr = z58Var.a;
        this.g += z58Var.a();
        this.i.e(z58Var.a(), z58Var);
        while (true) {
            int b = yod.b(bArr, i5, i6, this.c);
            nj5 nj5Var = this.d;
            yp7 yp7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    nj5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (yp7Var != null) {
                    yp7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = z58Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    nj5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = nj5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            ood.f("H263Reader", "Unexpected start code value");
                            nj5Var.c = false;
                            nj5Var.a = 0;
                            nj5Var.d = (byte) 0;
                        } else {
                            nj5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                bqb.b();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                nj5Var.a -= i10;
                                nj5Var.c = false;
                                jac jacVar = this.i;
                                int i11 = nj5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) nj5Var.e, nj5Var.a);
                                kf1 kf1Var = new kf1(copyOf.length, copyOf);
                                kf1Var.o(i11);
                                kf1Var.o(4);
                                kf1Var.m();
                                kf1Var.n(8);
                                if (kf1Var.e()) {
                                    kf1Var.n(4);
                                    kf1Var.n(3);
                                }
                                int f2 = kf1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = kf1Var.f(8);
                                    int f4 = kf1Var.f(8);
                                    if (f4 == 0) {
                                        ood.f("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (kf1Var.e()) {
                                            kf1Var.n(2);
                                            kf1Var.n(1);
                                            if (kf1Var.e()) {
                                                kf1Var.n(15);
                                                kf1Var.m();
                                                kf1Var.n(15);
                                                kf1Var.m();
                                                kf1Var.n(15);
                                                kf1Var.m();
                                                kf1Var.n(3);
                                                kf1Var.n(11);
                                                kf1Var.m();
                                                kf1Var.n(15);
                                                kf1Var.m();
                                            }
                                        }
                                        if (kf1Var.f(2) != 0) {
                                            ood.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        kf1Var.m();
                                        int f5 = kf1Var.f(16);
                                        kf1Var.m();
                                        if (kf1Var.e()) {
                                            if (f5 == 0) {
                                                ood.f("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                kf1Var.n(i12);
                                            }
                                        }
                                        kf1Var.m();
                                        int f6 = kf1Var.f(13);
                                        kf1Var.m();
                                        int f7 = kf1Var.f(13);
                                        kf1Var.m();
                                        kf1Var.m();
                                        tr4 tr4Var = new tr4();
                                        tr4Var.a = str;
                                        tr4Var.r = gm7.n("video/mp2t");
                                        tr4Var.s = gm7.n("video/mp4v-es");
                                        tr4Var.z = f6;
                                        tr4Var.A = f7;
                                        tr4Var.H = f;
                                        tr4Var.v = Collections.singletonList(copyOf);
                                        kwb.v(tr4Var, jacVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (kf1Var.e()) {
                                        }
                                        if (kf1Var.f(2) != 0) {
                                        }
                                        kf1Var.m();
                                        int f52 = kf1Var.f(16);
                                        kf1Var.m();
                                        if (kf1Var.e()) {
                                        }
                                        kf1Var.m();
                                        int f62 = kf1Var.f(13);
                                        kf1Var.m();
                                        int f72 = kf1Var.f(13);
                                        kf1Var.m();
                                        kf1Var.m();
                                        tr4 tr4Var2 = new tr4();
                                        tr4Var2.a = str;
                                        tr4Var2.r = gm7.n("video/mp2t");
                                        tr4Var2.s = gm7.n("video/mp4v-es");
                                        tr4Var2.z = f62;
                                        tr4Var2.A = f72;
                                        tr4Var2.H = f;
                                        tr4Var2.v = Collections.singletonList(copyOf);
                                        kwb.v(tr4Var2, jacVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (kf1Var.e()) {
                                    }
                                    if (kf1Var.f(2) != 0) {
                                    }
                                    kf1Var.m();
                                    int f522 = kf1Var.f(16);
                                    kf1Var.m();
                                    if (kf1Var.e()) {
                                    }
                                    kf1Var.m();
                                    int f622 = kf1Var.f(13);
                                    kf1Var.m();
                                    int f722 = kf1Var.f(13);
                                    kf1Var.m();
                                    kf1Var.m();
                                    tr4 tr4Var22 = new tr4();
                                    tr4Var22.a = str;
                                    tr4Var22.r = gm7.n("video/mp2t");
                                    tr4Var22.s = gm7.n("video/mp4v-es");
                                    tr4Var22.z = f622;
                                    tr4Var22.A = f722;
                                    tr4Var22.H = f;
                                    tr4Var22.v = Collections.singletonList(copyOf);
                                    kwb.v(tr4Var22, jacVar);
                                    this.j = true;
                                } else {
                                    ood.f("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (kf1Var.e()) {
                                    }
                                    if (kf1Var.f(2) != 0) {
                                    }
                                    kf1Var.m();
                                    int f5222 = kf1Var.f(16);
                                    kf1Var.m();
                                    if (kf1Var.e()) {
                                    }
                                    kf1Var.m();
                                    int f6222 = kf1Var.f(13);
                                    kf1Var.m();
                                    int f7222 = kf1Var.f(13);
                                    kf1Var.m();
                                    kf1Var.m();
                                    tr4 tr4Var222 = new tr4();
                                    tr4Var222.a = str;
                                    tr4Var222.r = gm7.n("video/mp2t");
                                    tr4Var222.s = gm7.n("video/mp4v-es");
                                    tr4Var222.z = f6222;
                                    tr4Var222.A = f7222;
                                    tr4Var222.H = f;
                                    tr4Var222.v = Collections.singletonList(copyOf);
                                    kwb.v(tr4Var222, jacVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            ood.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            nj5Var.c = false;
                            nj5Var.a = 0;
                            nj5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            nj5Var.b = nj5Var.a;
                            nj5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            ood.f("H263Reader", "Unexpected start code value");
                            nj5Var.c = false;
                            nj5Var.a = 0;
                            nj5Var.d = (byte) 0;
                        } else {
                            nj5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        nj5Var.d = (byte) 1;
                        nj5Var.c = true;
                    }
                }
                nj5Var.b(i4, 3, nj5.f);
            }
            this.f.a(i5, b, bArr);
            if (yp7Var != null) {
                if (i9 > 0) {
                    yp7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (yp7Var.b(i3)) {
                    int m = yod.m(yp7Var.e, yp7Var.d);
                    String str2 = wkc.a;
                    byte[] bArr2 = yp7Var.d;
                    z58 z58Var2 = this.b;
                    z58Var2.L(m, bArr2);
                    this.a.a(this.k, z58Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (z58Var.a[b + 2] == 1) {
                        yp7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    oj5 oj5Var = this.f;
                    long j = this.k;
                    oj5Var.e = i8;
                    oj5Var.d = false;
                    oj5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    oj5Var.c = i8 != 182 ? z : false;
                    oj5Var.f = 0;
                    oj5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            oj5 oj5Var2 = this.f;
            long j2 = this.k;
            oj5Var2.e = i8;
            oj5Var2.d = false;
            oj5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            oj5Var2.c = i8 != 182 ? z : false;
            oj5Var2.f = 0;
            oj5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // nx3
    public final void d() {
        yod.a(this.c);
        nj5 nj5Var = this.d;
        nj5Var.c = false;
        nj5Var.a = 0;
        nj5Var.d = (byte) 0;
        oj5 oj5Var = this.f;
        if (oj5Var != null) {
            oj5Var.b = false;
            oj5Var.c = false;
            oj5Var.d = false;
            oj5Var.e = -1;
        }
        yp7 yp7Var = this.e;
        if (yp7Var != null) {
            yp7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // nx3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        oj5 oj5Var = this.f;
        oj5Var.b = false;
        oj5Var.c = false;
        oj5Var.d = false;
        oj5Var.e = -1;
    }

    @Override // nx3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // nx3
    public final void h(oa4 oa4Var, yec yecVar) {
        yecVar.a();
        yecVar.b();
        this.h = yecVar.e;
        yecVar.b();
        jac m0 = oa4Var.m0(yecVar.d, 2);
        this.i = m0;
        this.f = new oj5(m0);
        this.a.b(oa4Var, yecVar);
    }

    @Override // nx3
    public final void e() {
    }
}
