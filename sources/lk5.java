// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lk5 implements by3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final m8a a;
    public final s68 b;
    public final boolean[] c = new boolean[4];
    public final jk5 d;
    public final kq7 e;
    public kk5 f;
    public long g;
    public String h;
    public dcc i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public lk5(m8a m8aVar) {
        this.a = m8aVar;
        jk5 jk5Var = new jk5();
        jk5Var.e = new byte[128];
        this.d = jk5Var;
        this.k = -9223372036854775807L;
        this.e = new kq7(rv7.H2);
        this.b = new s68();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // by3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(s68 s68Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = s68Var.b;
        int i6 = s68Var.c;
        byte[] bArr = s68Var.a;
        this.g += s68Var.a();
        this.i.e(s68Var.a(), s68Var);
        while (true) {
            int b = tqd.b(bArr, i5, i6, this.c);
            jk5 jk5Var = this.d;
            kq7 kq7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    jk5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (kq7Var != null) {
                    kq7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = s68Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    jk5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = jk5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            jqd.f("H263Reader", "Unexpected start code value");
                            jk5Var.c = false;
                            jk5Var.a = 0;
                            jk5Var.d = (byte) 0;
                        } else {
                            jk5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                prb.a();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                jk5Var.a -= i10;
                                jk5Var.c = false;
                                dcc dccVar = this.i;
                                int i11 = jk5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) jk5Var.e, jk5Var.a);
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
                                        jqd.f("H263Reader", "Invalid aspect ratio");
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
                                            jqd.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        nf1Var.m();
                                        int f5 = nf1Var.f(16);
                                        nf1Var.m();
                                        if (nf1Var.e()) {
                                            if (f5 == 0) {
                                                jqd.f("H263Reader", "Invalid vop_increment_time_resolution");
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
                                        gs4 gs4Var = new gs4();
                                        gs4Var.a = str;
                                        gs4Var.r = tm7.n("video/mp2t");
                                        gs4Var.s = tm7.n("video/mp4v-es");
                                        gs4Var.z = f6;
                                        gs4Var.A = f7;
                                        gs4Var.H = f;
                                        gs4Var.v = Collections.singletonList(copyOf);
                                        j4c.v(gs4Var, dccVar);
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
                                        gs4 gs4Var2 = new gs4();
                                        gs4Var2.a = str;
                                        gs4Var2.r = tm7.n("video/mp2t");
                                        gs4Var2.s = tm7.n("video/mp4v-es");
                                        gs4Var2.z = f62;
                                        gs4Var2.A = f72;
                                        gs4Var2.H = f;
                                        gs4Var2.v = Collections.singletonList(copyOf);
                                        j4c.v(gs4Var2, dccVar);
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
                                    gs4 gs4Var22 = new gs4();
                                    gs4Var22.a = str;
                                    gs4Var22.r = tm7.n("video/mp2t");
                                    gs4Var22.s = tm7.n("video/mp4v-es");
                                    gs4Var22.z = f622;
                                    gs4Var22.A = f722;
                                    gs4Var22.H = f;
                                    gs4Var22.v = Collections.singletonList(copyOf);
                                    j4c.v(gs4Var22, dccVar);
                                    this.j = true;
                                } else {
                                    jqd.f("H263Reader", "Invalid aspect ratio");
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
                                    gs4 gs4Var222 = new gs4();
                                    gs4Var222.a = str;
                                    gs4Var222.r = tm7.n("video/mp2t");
                                    gs4Var222.s = tm7.n("video/mp4v-es");
                                    gs4Var222.z = f6222;
                                    gs4Var222.A = f7222;
                                    gs4Var222.H = f;
                                    gs4Var222.v = Collections.singletonList(copyOf);
                                    j4c.v(gs4Var222, dccVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            jqd.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            jk5Var.c = false;
                            jk5Var.a = 0;
                            jk5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            jk5Var.b = jk5Var.a;
                            jk5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            jqd.f("H263Reader", "Unexpected start code value");
                            jk5Var.c = false;
                            jk5Var.a = 0;
                            jk5Var.d = (byte) 0;
                        } else {
                            jk5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        jk5Var.d = (byte) 1;
                        jk5Var.c = true;
                    }
                }
                jk5Var.b(i4, 3, jk5.f);
            }
            this.f.a(i5, b, bArr);
            if (kq7Var != null) {
                if (i9 > 0) {
                    kq7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (kq7Var.b(i3)) {
                    int m = tqd.m(kq7Var.e, kq7Var.d);
                    String str2 = nmc.a;
                    byte[] bArr2 = kq7Var.d;
                    s68 s68Var2 = this.b;
                    s68Var2.L(m, bArr2);
                    this.a.a(this.k, s68Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (s68Var.a[b + 2] == 1) {
                        kq7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    kk5 kk5Var = this.f;
                    long j = this.k;
                    kk5Var.e = i8;
                    kk5Var.d = false;
                    kk5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    kk5Var.c = i8 != 182 ? z : false;
                    kk5Var.f = 0;
                    kk5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            kk5 kk5Var2 = this.f;
            long j2 = this.k;
            kk5Var2.e = i8;
            kk5Var2.d = false;
            kk5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            kk5Var2.c = i8 != 182 ? z : false;
            kk5Var2.f = 0;
            kk5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // by3
    public final void d() {
        tqd.a(this.c);
        jk5 jk5Var = this.d;
        jk5Var.c = false;
        jk5Var.a = 0;
        jk5Var.d = (byte) 0;
        kk5 kk5Var = this.f;
        if (kk5Var != null) {
            kk5Var.b = false;
            kk5Var.c = false;
            kk5Var.d = false;
            kk5Var.e = -1;
        }
        kq7 kq7Var = this.e;
        if (kq7Var != null) {
            kq7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // by3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        kk5 kk5Var = this.f;
        kk5Var.b = false;
        kk5Var.c = false;
        kk5Var.d = false;
        kk5Var.e = -1;
    }

    @Override // by3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // by3
    public final void h(db4 db4Var, tgc tgcVar) {
        tgcVar.a();
        tgcVar.b();
        this.h = tgcVar.e;
        tgcVar.b();
        dcc m0 = db4Var.m0(tgcVar.d, 2);
        this.i = m0;
        this.f = new kk5(m0);
        this.a.b(db4Var, tgcVar);
    }

    @Override // by3
    public final void e() {
    }
}
