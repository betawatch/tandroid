// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sk5 implements zy3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final r9a a;
    public final r88 b;
    public final boolean[] c = new boolean[4];
    public final qk5 d;
    public final zr7 e;
    public rk5 f;
    public long g;
    public String h;
    public e0f i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public sk5(r9a r9aVar) {
        this.a = r9aVar;
        qk5 qk5Var = new qk5();
        qk5Var.e = new byte[128];
        this.d = qk5Var;
        this.k = -9223372036854775807L;
        this.e = new zr7(ex7.H2);
        this.b = new r88();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // zy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(r88 r88Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = r88Var.b;
        int i6 = r88Var.c;
        byte[] bArr = r88Var.a;
        this.g += r88Var.a();
        this.i.e(r88Var.a(), r88Var);
        while (true) {
            int b = thg.b(bArr, i5, i6, this.c);
            qk5 qk5Var = this.d;
            zr7 zr7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    qk5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (zr7Var != null) {
                    zr7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = r88Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    qk5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = qk5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            tgg.g("H263Reader", "Unexpected start code value");
                            qk5Var.c = false;
                            qk5Var.a = 0;
                            qk5Var.d = (byte) 0;
                        } else {
                            qk5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                rfe.a();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                qk5Var.a -= i10;
                                qk5Var.c = false;
                                e0f e0fVar = this.i;
                                int i11 = qk5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) qk5Var.e, qk5Var.a);
                                pf1 pf1Var = new pf1(copyOf.length, copyOf);
                                pf1Var.o(i11);
                                pf1Var.o(4);
                                pf1Var.m();
                                pf1Var.n(8);
                                if (pf1Var.e()) {
                                    pf1Var.n(4);
                                    pf1Var.n(3);
                                }
                                int f2 = pf1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = pf1Var.f(8);
                                    int f4 = pf1Var.f(8);
                                    if (f4 == 0) {
                                        tgg.g("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (pf1Var.e()) {
                                            pf1Var.n(2);
                                            pf1Var.n(1);
                                            if (pf1Var.e()) {
                                                pf1Var.n(15);
                                                pf1Var.m();
                                                pf1Var.n(15);
                                                pf1Var.m();
                                                pf1Var.n(15);
                                                pf1Var.m();
                                                pf1Var.n(3);
                                                pf1Var.n(11);
                                                pf1Var.m();
                                                pf1Var.n(15);
                                                pf1Var.m();
                                            }
                                        }
                                        if (pf1Var.f(2) != 0) {
                                            tgg.g("H263Reader", "Unhandled video object layer shape");
                                        }
                                        pf1Var.m();
                                        int f5 = pf1Var.f(16);
                                        pf1Var.m();
                                        if (pf1Var.e()) {
                                            if (f5 == 0) {
                                                tgg.g("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                pf1Var.n(i12);
                                            }
                                        }
                                        pf1Var.m();
                                        int f6 = pf1Var.f(13);
                                        pf1Var.m();
                                        int f7 = pf1Var.f(13);
                                        pf1Var.m();
                                        pf1Var.m();
                                        dt4 dt4Var = new dt4();
                                        dt4Var.a = str;
                                        dt4Var.r = xn7.n("video/mp2t");
                                        dt4Var.s = xn7.n("video/mp4v-es");
                                        dt4Var.z = f6;
                                        dt4Var.A = f7;
                                        dt4Var.H = f;
                                        dt4Var.v = Collections.singletonList(copyOf);
                                        mob.u(dt4Var, e0fVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (pf1Var.e()) {
                                        }
                                        if (pf1Var.f(2) != 0) {
                                        }
                                        pf1Var.m();
                                        int f52 = pf1Var.f(16);
                                        pf1Var.m();
                                        if (pf1Var.e()) {
                                        }
                                        pf1Var.m();
                                        int f62 = pf1Var.f(13);
                                        pf1Var.m();
                                        int f72 = pf1Var.f(13);
                                        pf1Var.m();
                                        pf1Var.m();
                                        dt4 dt4Var2 = new dt4();
                                        dt4Var2.a = str;
                                        dt4Var2.r = xn7.n("video/mp2t");
                                        dt4Var2.s = xn7.n("video/mp4v-es");
                                        dt4Var2.z = f62;
                                        dt4Var2.A = f72;
                                        dt4Var2.H = f;
                                        dt4Var2.v = Collections.singletonList(copyOf);
                                        mob.u(dt4Var2, e0fVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (pf1Var.e()) {
                                    }
                                    if (pf1Var.f(2) != 0) {
                                    }
                                    pf1Var.m();
                                    int f522 = pf1Var.f(16);
                                    pf1Var.m();
                                    if (pf1Var.e()) {
                                    }
                                    pf1Var.m();
                                    int f622 = pf1Var.f(13);
                                    pf1Var.m();
                                    int f722 = pf1Var.f(13);
                                    pf1Var.m();
                                    pf1Var.m();
                                    dt4 dt4Var22 = new dt4();
                                    dt4Var22.a = str;
                                    dt4Var22.r = xn7.n("video/mp2t");
                                    dt4Var22.s = xn7.n("video/mp4v-es");
                                    dt4Var22.z = f622;
                                    dt4Var22.A = f722;
                                    dt4Var22.H = f;
                                    dt4Var22.v = Collections.singletonList(copyOf);
                                    mob.u(dt4Var22, e0fVar);
                                    this.j = true;
                                } else {
                                    tgg.g("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (pf1Var.e()) {
                                    }
                                    if (pf1Var.f(2) != 0) {
                                    }
                                    pf1Var.m();
                                    int f5222 = pf1Var.f(16);
                                    pf1Var.m();
                                    if (pf1Var.e()) {
                                    }
                                    pf1Var.m();
                                    int f6222 = pf1Var.f(13);
                                    pf1Var.m();
                                    int f7222 = pf1Var.f(13);
                                    pf1Var.m();
                                    pf1Var.m();
                                    dt4 dt4Var222 = new dt4();
                                    dt4Var222.a = str;
                                    dt4Var222.r = xn7.n("video/mp2t");
                                    dt4Var222.s = xn7.n("video/mp4v-es");
                                    dt4Var222.z = f6222;
                                    dt4Var222.A = f7222;
                                    dt4Var222.H = f;
                                    dt4Var222.v = Collections.singletonList(copyOf);
                                    mob.u(dt4Var222, e0fVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            tgg.g("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            qk5Var.c = false;
                            qk5Var.a = 0;
                            qk5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            qk5Var.b = qk5Var.a;
                            qk5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            tgg.g("H263Reader", "Unexpected start code value");
                            qk5Var.c = false;
                            qk5Var.a = 0;
                            qk5Var.d = (byte) 0;
                        } else {
                            qk5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        qk5Var.d = (byte) 1;
                        qk5Var.c = true;
                    }
                }
                qk5Var.b(i4, 3, qk5.f);
            }
            this.f.a(i5, b, bArr);
            if (zr7Var != null) {
                if (i9 > 0) {
                    zr7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (zr7Var.b(i3)) {
                    int m = thg.m(zr7Var.e, zr7Var.d);
                    String str2 = lbf.a;
                    byte[] bArr2 = zr7Var.d;
                    r88 r88Var2 = this.b;
                    r88Var2.L(m, bArr2);
                    this.a.a(this.k, r88Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (r88Var.a[b + 2] == 1) {
                        zr7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    rk5 rk5Var = this.f;
                    long j = this.k;
                    rk5Var.e = i8;
                    rk5Var.d = false;
                    rk5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    rk5Var.c = i8 != 182 ? z : false;
                    rk5Var.f = 0;
                    rk5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            rk5 rk5Var2 = this.f;
            long j2 = this.k;
            rk5Var2.e = i8;
            rk5Var2.d = false;
            rk5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            rk5Var2.c = i8 != 182 ? z : false;
            rk5Var2.f = 0;
            rk5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // zy3
    public final void g() {
        thg.a(this.c);
        qk5 qk5Var = this.d;
        qk5Var.c = false;
        qk5Var.a = 0;
        qk5Var.d = (byte) 0;
        rk5 rk5Var = this.f;
        if (rk5Var != null) {
            rk5Var.b = false;
            rk5Var.c = false;
            rk5Var.d = false;
            rk5Var.e = -1;
        }
        zr7 zr7Var = this.e;
        if (zr7Var != null) {
            zr7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // zy3
    public final void i() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        rk5 rk5Var = this.f;
        rk5Var.b = false;
        rk5Var.c = false;
        rk5Var.d = false;
        rk5Var.e = -1;
    }

    @Override // zy3
    public final void j(int i, long j) {
        this.k = j;
    }

    @Override // zy3
    public final void k(zb4 zb4Var, g5f g5fVar) {
        g5fVar.a();
        g5fVar.b();
        this.h = g5fVar.e;
        g5fVar.b();
        e0f Z0 = zb4Var.Z0(g5fVar.d, 2);
        this.i = Z0;
        this.f = new rk5(Z0);
        this.a.b(zb4Var, g5fVar);
    }

    @Override // zy3
    public final void h() {
    }
}
