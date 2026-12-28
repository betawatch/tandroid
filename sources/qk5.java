// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qk5 implements yy3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final w7a a;
    public final z68 b;
    public final boolean[] c = new boolean[4];
    public final ok5 d;
    public final uq7 e;
    public pk5 f;
    public long g;
    public String h;
    public axe i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public qk5(w7a w7aVar) {
        this.a = w7aVar;
        ok5 ok5Var = new ok5();
        ok5Var.e = new byte[128];
        this.d = ok5Var;
        this.k = -9223372036854775807L;
        this.e = new uq7(yv7.H2);
        this.b = new z68();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // yy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(z68 z68Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = z68Var.b;
        int i6 = z68Var.c;
        byte[] bArr = z68Var.a;
        this.g += z68Var.a();
        this.i.e(z68Var.a(), z68Var);
        while (true) {
            int b = aeg.b(bArr, i5, i6, this.c);
            ok5 ok5Var = this.d;
            uq7 uq7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    ok5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (uq7Var != null) {
                    uq7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = z68Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    ok5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = ok5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            cdg.g("H263Reader", "Unexpected start code value");
                            ok5Var.c = false;
                            ok5Var.a = 0;
                            ok5Var.d = (byte) 0;
                        } else {
                            ok5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                vce.a();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                ok5Var.a -= i10;
                                ok5Var.c = false;
                                axe axeVar = this.i;
                                int i11 = ok5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) ok5Var.e, ok5Var.a);
                                of1 of1Var = new of1(copyOf.length, copyOf);
                                of1Var.o(i11);
                                of1Var.o(4);
                                of1Var.m();
                                of1Var.n(8);
                                if (of1Var.e()) {
                                    of1Var.n(4);
                                    of1Var.n(3);
                                }
                                int f2 = of1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = of1Var.f(8);
                                    int f4 = of1Var.f(8);
                                    if (f4 == 0) {
                                        cdg.g("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (of1Var.e()) {
                                            of1Var.n(2);
                                            of1Var.n(1);
                                            if (of1Var.e()) {
                                                of1Var.n(15);
                                                of1Var.m();
                                                of1Var.n(15);
                                                of1Var.m();
                                                of1Var.n(15);
                                                of1Var.m();
                                                of1Var.n(3);
                                                of1Var.n(11);
                                                of1Var.m();
                                                of1Var.n(15);
                                                of1Var.m();
                                            }
                                        }
                                        if (of1Var.f(2) != 0) {
                                            cdg.g("H263Reader", "Unhandled video object layer shape");
                                        }
                                        of1Var.m();
                                        int f5 = of1Var.f(16);
                                        of1Var.m();
                                        if (of1Var.e()) {
                                            if (f5 == 0) {
                                                cdg.g("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                of1Var.n(i12);
                                            }
                                        }
                                        of1Var.m();
                                        int f6 = of1Var.f(13);
                                        of1Var.m();
                                        int f7 = of1Var.f(13);
                                        of1Var.m();
                                        of1Var.m();
                                        ct4 ct4Var = new ct4();
                                        ct4Var.a = str;
                                        ct4Var.r = sm7.n("video/mp2t");
                                        ct4Var.s = sm7.n("video/mp4v-es");
                                        ct4Var.z = f6;
                                        ct4Var.A = f7;
                                        ct4Var.H = f;
                                        ct4Var.v = Collections.singletonList(copyOf);
                                        emb.u(ct4Var, axeVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (of1Var.e()) {
                                        }
                                        if (of1Var.f(2) != 0) {
                                        }
                                        of1Var.m();
                                        int f52 = of1Var.f(16);
                                        of1Var.m();
                                        if (of1Var.e()) {
                                        }
                                        of1Var.m();
                                        int f62 = of1Var.f(13);
                                        of1Var.m();
                                        int f72 = of1Var.f(13);
                                        of1Var.m();
                                        of1Var.m();
                                        ct4 ct4Var2 = new ct4();
                                        ct4Var2.a = str;
                                        ct4Var2.r = sm7.n("video/mp2t");
                                        ct4Var2.s = sm7.n("video/mp4v-es");
                                        ct4Var2.z = f62;
                                        ct4Var2.A = f72;
                                        ct4Var2.H = f;
                                        ct4Var2.v = Collections.singletonList(copyOf);
                                        emb.u(ct4Var2, axeVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (of1Var.e()) {
                                    }
                                    if (of1Var.f(2) != 0) {
                                    }
                                    of1Var.m();
                                    int f522 = of1Var.f(16);
                                    of1Var.m();
                                    if (of1Var.e()) {
                                    }
                                    of1Var.m();
                                    int f622 = of1Var.f(13);
                                    of1Var.m();
                                    int f722 = of1Var.f(13);
                                    of1Var.m();
                                    of1Var.m();
                                    ct4 ct4Var22 = new ct4();
                                    ct4Var22.a = str;
                                    ct4Var22.r = sm7.n("video/mp2t");
                                    ct4Var22.s = sm7.n("video/mp4v-es");
                                    ct4Var22.z = f622;
                                    ct4Var22.A = f722;
                                    ct4Var22.H = f;
                                    ct4Var22.v = Collections.singletonList(copyOf);
                                    emb.u(ct4Var22, axeVar);
                                    this.j = true;
                                } else {
                                    cdg.g("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (of1Var.e()) {
                                    }
                                    if (of1Var.f(2) != 0) {
                                    }
                                    of1Var.m();
                                    int f5222 = of1Var.f(16);
                                    of1Var.m();
                                    if (of1Var.e()) {
                                    }
                                    of1Var.m();
                                    int f6222 = of1Var.f(13);
                                    of1Var.m();
                                    int f7222 = of1Var.f(13);
                                    of1Var.m();
                                    of1Var.m();
                                    ct4 ct4Var222 = new ct4();
                                    ct4Var222.a = str;
                                    ct4Var222.r = sm7.n("video/mp2t");
                                    ct4Var222.s = sm7.n("video/mp4v-es");
                                    ct4Var222.z = f6222;
                                    ct4Var222.A = f7222;
                                    ct4Var222.H = f;
                                    ct4Var222.v = Collections.singletonList(copyOf);
                                    emb.u(ct4Var222, axeVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            cdg.g("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            ok5Var.c = false;
                            ok5Var.a = 0;
                            ok5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            ok5Var.b = ok5Var.a;
                            ok5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            cdg.g("H263Reader", "Unexpected start code value");
                            ok5Var.c = false;
                            ok5Var.a = 0;
                            ok5Var.d = (byte) 0;
                        } else {
                            ok5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        ok5Var.d = (byte) 1;
                        ok5Var.c = true;
                    }
                }
                ok5Var.b(i4, 3, ok5.f);
            }
            this.f.a(i5, b, bArr);
            if (uq7Var != null) {
                if (i9 > 0) {
                    uq7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (uq7Var.b(i3)) {
                    int m = aeg.m(uq7Var.e, uq7Var.d);
                    String str2 = t7f.a;
                    byte[] bArr2 = uq7Var.d;
                    z68 z68Var2 = this.b;
                    z68Var2.L(m, bArr2);
                    this.a.a(this.k, z68Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (z68Var.a[b + 2] == 1) {
                        uq7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    pk5 pk5Var = this.f;
                    long j = this.k;
                    pk5Var.e = i8;
                    pk5Var.d = false;
                    pk5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    pk5Var.c = i8 != 182 ? z : false;
                    pk5Var.f = 0;
                    pk5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            pk5 pk5Var2 = this.f;
            long j2 = this.k;
            pk5Var2.e = i8;
            pk5Var2.d = false;
            pk5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            pk5Var2.c = i8 != 182 ? z : false;
            pk5Var2.f = 0;
            pk5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // yy3
    public final void g() {
        aeg.a(this.c);
        ok5 ok5Var = this.d;
        ok5Var.c = false;
        ok5Var.a = 0;
        ok5Var.d = (byte) 0;
        pk5 pk5Var = this.f;
        if (pk5Var != null) {
            pk5Var.b = false;
            pk5Var.c = false;
            pk5Var.d = false;
            pk5Var.e = -1;
        }
        uq7 uq7Var = this.e;
        if (uq7Var != null) {
            uq7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // yy3
    public final void i() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        pk5 pk5Var = this.f;
        pk5Var.b = false;
        pk5Var.c = false;
        pk5Var.d = false;
        pk5Var.e = -1;
    }

    @Override // yy3
    public final void j(int i, long j) {
        this.k = j;
    }

    @Override // yy3
    public final void k(yb4 yb4Var, o1f o1fVar) {
        o1fVar.a();
        o1fVar.b();
        this.h = o1fVar.e;
        o1fVar.b();
        axe X0 = yb4Var.X0(o1fVar.d, 2);
        this.i = X0;
        this.f = new pk5(X0);
        this.a.b(yb4Var, o1fVar);
    }

    @Override // yy3
    public final void h() {
    }
}
