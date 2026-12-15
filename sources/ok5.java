// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ok5 implements cy3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final p8a a;
    public final v68 b;
    public final boolean[] c = new boolean[4];
    public final mk5 d;
    public final nq7 e;
    public nk5 f;
    public long g;
    public String h;
    public hcc i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public ok5(p8a p8aVar) {
        this.a = p8aVar;
        mk5 mk5Var = new mk5();
        mk5Var.e = new byte[128];
        this.d = mk5Var;
        this.k = -9223372036854775807L;
        this.e = new nq7(uv7.H2);
        this.b = new v68();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // cy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(v68 v68Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = v68Var.b;
        int i6 = v68Var.c;
        byte[] bArr = v68Var.a;
        this.g += v68Var.a();
        this.i.e(v68Var.a(), v68Var);
        while (true) {
            int b = xqd.b(bArr, i5, i6, this.c);
            mk5 mk5Var = this.d;
            nq7 nq7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    mk5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (nq7Var != null) {
                    nq7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = v68Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    mk5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = mk5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            nqd.f("H263Reader", "Unexpected start code value");
                            mk5Var.c = false;
                            mk5Var.a = 0;
                            mk5Var.d = (byte) 0;
                        } else {
                            mk5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                vrb.a();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                mk5Var.a -= i10;
                                mk5Var.c = false;
                                hcc hccVar = this.i;
                                int i11 = mk5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) mk5Var.e, mk5Var.a);
                                nf1 nf1Var = new nf1(copyOf.length, copyOf);
                                nf1Var.o(i11);
                                nf1Var.o(4);
                                nf1Var.m();
                                nf1Var.n(8);
                                if (nf1Var.e()) {
                                    nf1Var.n(4);
                                    nf1Var.n(3);
                                }
                                int f2 = nf1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = nf1Var.f(8);
                                    int f4 = nf1Var.f(8);
                                    if (f4 == 0) {
                                        nqd.f("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (nf1Var.e()) {
                                            nf1Var.n(2);
                                            nf1Var.n(1);
                                            if (nf1Var.e()) {
                                                nf1Var.n(15);
                                                nf1Var.m();
                                                nf1Var.n(15);
                                                nf1Var.m();
                                                nf1Var.n(15);
                                                nf1Var.m();
                                                nf1Var.n(3);
                                                nf1Var.n(11);
                                                nf1Var.m();
                                                nf1Var.n(15);
                                                nf1Var.m();
                                            }
                                        }
                                        if (nf1Var.f(2) != 0) {
                                            nqd.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        nf1Var.m();
                                        int f5 = nf1Var.f(16);
                                        nf1Var.m();
                                        if (nf1Var.e()) {
                                            if (f5 == 0) {
                                                nqd.f("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                nf1Var.n(i12);
                                            }
                                        }
                                        nf1Var.m();
                                        int f6 = nf1Var.f(13);
                                        nf1Var.m();
                                        int f7 = nf1Var.f(13);
                                        nf1Var.m();
                                        nf1Var.m();
                                        hs4 hs4Var = new hs4();
                                        hs4Var.a = str;
                                        hs4Var.r = wm7.n("video/mp2t");
                                        hs4Var.s = wm7.n("video/mp4v-es");
                                        hs4Var.z = f6;
                                        hs4Var.A = f7;
                                        hs4Var.H = f;
                                        hs4Var.v = Collections.singletonList(copyOf);
                                        n4c.v(hs4Var, hccVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (nf1Var.e()) {
                                        }
                                        if (nf1Var.f(2) != 0) {
                                        }
                                        nf1Var.m();
                                        int f52 = nf1Var.f(16);
                                        nf1Var.m();
                                        if (nf1Var.e()) {
                                        }
                                        nf1Var.m();
                                        int f62 = nf1Var.f(13);
                                        nf1Var.m();
                                        int f72 = nf1Var.f(13);
                                        nf1Var.m();
                                        nf1Var.m();
                                        hs4 hs4Var2 = new hs4();
                                        hs4Var2.a = str;
                                        hs4Var2.r = wm7.n("video/mp2t");
                                        hs4Var2.s = wm7.n("video/mp4v-es");
                                        hs4Var2.z = f62;
                                        hs4Var2.A = f72;
                                        hs4Var2.H = f;
                                        hs4Var2.v = Collections.singletonList(copyOf);
                                        n4c.v(hs4Var2, hccVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (nf1Var.e()) {
                                    }
                                    if (nf1Var.f(2) != 0) {
                                    }
                                    nf1Var.m();
                                    int f522 = nf1Var.f(16);
                                    nf1Var.m();
                                    if (nf1Var.e()) {
                                    }
                                    nf1Var.m();
                                    int f622 = nf1Var.f(13);
                                    nf1Var.m();
                                    int f722 = nf1Var.f(13);
                                    nf1Var.m();
                                    nf1Var.m();
                                    hs4 hs4Var22 = new hs4();
                                    hs4Var22.a = str;
                                    hs4Var22.r = wm7.n("video/mp2t");
                                    hs4Var22.s = wm7.n("video/mp4v-es");
                                    hs4Var22.z = f622;
                                    hs4Var22.A = f722;
                                    hs4Var22.H = f;
                                    hs4Var22.v = Collections.singletonList(copyOf);
                                    n4c.v(hs4Var22, hccVar);
                                    this.j = true;
                                } else {
                                    nqd.f("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (nf1Var.e()) {
                                    }
                                    if (nf1Var.f(2) != 0) {
                                    }
                                    nf1Var.m();
                                    int f5222 = nf1Var.f(16);
                                    nf1Var.m();
                                    if (nf1Var.e()) {
                                    }
                                    nf1Var.m();
                                    int f6222 = nf1Var.f(13);
                                    nf1Var.m();
                                    int f7222 = nf1Var.f(13);
                                    nf1Var.m();
                                    nf1Var.m();
                                    hs4 hs4Var222 = new hs4();
                                    hs4Var222.a = str;
                                    hs4Var222.r = wm7.n("video/mp2t");
                                    hs4Var222.s = wm7.n("video/mp4v-es");
                                    hs4Var222.z = f6222;
                                    hs4Var222.A = f7222;
                                    hs4Var222.H = f;
                                    hs4Var222.v = Collections.singletonList(copyOf);
                                    n4c.v(hs4Var222, hccVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            nqd.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            mk5Var.c = false;
                            mk5Var.a = 0;
                            mk5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            mk5Var.b = mk5Var.a;
                            mk5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            nqd.f("H263Reader", "Unexpected start code value");
                            mk5Var.c = false;
                            mk5Var.a = 0;
                            mk5Var.d = (byte) 0;
                        } else {
                            mk5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        mk5Var.d = (byte) 1;
                        mk5Var.c = true;
                    }
                }
                mk5Var.b(i4, 3, mk5.f);
            }
            this.f.a(i5, b, bArr);
            if (nq7Var != null) {
                if (i9 > 0) {
                    nq7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (nq7Var.b(i3)) {
                    int m = xqd.m(nq7Var.e, nq7Var.d);
                    String str2 = smc.a;
                    byte[] bArr2 = nq7Var.d;
                    v68 v68Var2 = this.b;
                    v68Var2.L(m, bArr2);
                    this.a.a(this.k, v68Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (v68Var.a[b + 2] == 1) {
                        nq7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    nk5 nk5Var = this.f;
                    long j = this.k;
                    nk5Var.e = i8;
                    nk5Var.d = false;
                    nk5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    nk5Var.c = i8 != 182 ? z : false;
                    nk5Var.f = 0;
                    nk5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            nk5 nk5Var2 = this.f;
            long j2 = this.k;
            nk5Var2.e = i8;
            nk5Var2.d = false;
            nk5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            nk5Var2.c = i8 != 182 ? z : false;
            nk5Var2.f = 0;
            nk5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // cy3
    public final void d() {
        xqd.a(this.c);
        mk5 mk5Var = this.d;
        mk5Var.c = false;
        mk5Var.a = 0;
        mk5Var.d = (byte) 0;
        nk5 nk5Var = this.f;
        if (nk5Var != null) {
            nk5Var.b = false;
            nk5Var.c = false;
            nk5Var.d = false;
            nk5Var.e = -1;
        }
        nq7 nq7Var = this.e;
        if (nq7Var != null) {
            nq7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // cy3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        nk5 nk5Var = this.f;
        nk5Var.b = false;
        nk5Var.c = false;
        nk5Var.d = false;
        nk5Var.e = -1;
    }

    @Override // cy3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // cy3
    public final void h(eb4 eb4Var, xgc xgcVar) {
        xgcVar.a();
        xgcVar.b();
        this.h = xgcVar.e;
        xgcVar.b();
        hcc m0 = eb4Var.m0(xgcVar.d, 2);
        this.i = m0;
        this.f = new nk5(m0);
        this.a.b(eb4Var, xgcVar);
    }

    @Override // cy3
    public final void e() {
    }
}
