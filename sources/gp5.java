// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gp5 implements x04 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final jga a;
    public final jd8 b;
    public final boolean[] c = new boolean[4];
    public final ep5 d;
    public final rw7 e;
    public fp5 f;
    public long g;
    public String h;
    public rkc i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public gp5(jga jgaVar) {
        this.a = jgaVar;
        ep5 ep5Var = new ep5();
        ep5Var.e = new byte[128];
        this.d = ep5Var;
        this.k = -9223372036854775807L;
        this.e = new rw7(v18.H2);
        this.b = new jd8();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // x04
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(jd8 jd8Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = jd8Var.b;
        int i6 = jd8Var.c;
        byte[] bArr = jd8Var.a;
        this.g += jd8Var.a();
        this.i.e(jd8Var.a(), jd8Var);
        while (true) {
            int b = h1e.b(bArr, i5, i6, this.c);
            ep5 ep5Var = this.d;
            rw7 rw7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    ep5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (rw7Var != null) {
                    rw7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = jd8Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    ep5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = ep5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            v0e.g("H263Reader", "Unexpected start code value");
                            ep5Var.c = false;
                            ep5Var.a = 0;
                            ep5Var.d = (byte) 0;
                        } else {
                            ep5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                wzb.a();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                ep5Var.a -= i10;
                                ep5Var.c = false;
                                rkc rkcVar = this.i;
                                int i11 = ep5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) ep5Var.e, ep5Var.a);
                                eg1 eg1Var = new eg1(copyOf.length, copyOf);
                                eg1Var.o(i11);
                                eg1Var.o(4);
                                eg1Var.m();
                                eg1Var.n(8);
                                if (eg1Var.e()) {
                                    eg1Var.n(4);
                                    eg1Var.n(3);
                                }
                                int f2 = eg1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = eg1Var.f(8);
                                    int f4 = eg1Var.f(8);
                                    if (f4 == 0) {
                                        v0e.g("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (eg1Var.e()) {
                                            eg1Var.n(2);
                                            eg1Var.n(1);
                                            if (eg1Var.e()) {
                                                eg1Var.n(15);
                                                eg1Var.m();
                                                eg1Var.n(15);
                                                eg1Var.m();
                                                eg1Var.n(15);
                                                eg1Var.m();
                                                eg1Var.n(3);
                                                eg1Var.n(11);
                                                eg1Var.m();
                                                eg1Var.n(15);
                                                eg1Var.m();
                                            }
                                        }
                                        if (eg1Var.f(2) != 0) {
                                            v0e.g("H263Reader", "Unhandled video object layer shape");
                                        }
                                        eg1Var.m();
                                        int f5 = eg1Var.f(16);
                                        eg1Var.m();
                                        if (eg1Var.e()) {
                                            if (f5 == 0) {
                                                v0e.g("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                eg1Var.n(i12);
                                            }
                                        }
                                        eg1Var.m();
                                        int f6 = eg1Var.f(13);
                                        eg1Var.m();
                                        int f7 = eg1Var.f(13);
                                        eg1Var.m();
                                        eg1Var.m();
                                        dw4 dw4Var = new dw4();
                                        dw4Var.a = str;
                                        dw4Var.r = ns7.n("video/mp2t");
                                        dw4Var.s = ns7.n("video/mp4v-es");
                                        dw4Var.z = f6;
                                        dw4Var.A = f7;
                                        dw4Var.H = f;
                                        dw4Var.v = Collections.singletonList(copyOf);
                                        cyb.t(dw4Var, rkcVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (eg1Var.e()) {
                                        }
                                        if (eg1Var.f(2) != 0) {
                                        }
                                        eg1Var.m();
                                        int f52 = eg1Var.f(16);
                                        eg1Var.m();
                                        if (eg1Var.e()) {
                                        }
                                        eg1Var.m();
                                        int f62 = eg1Var.f(13);
                                        eg1Var.m();
                                        int f72 = eg1Var.f(13);
                                        eg1Var.m();
                                        eg1Var.m();
                                        dw4 dw4Var2 = new dw4();
                                        dw4Var2.a = str;
                                        dw4Var2.r = ns7.n("video/mp2t");
                                        dw4Var2.s = ns7.n("video/mp4v-es");
                                        dw4Var2.z = f62;
                                        dw4Var2.A = f72;
                                        dw4Var2.H = f;
                                        dw4Var2.v = Collections.singletonList(copyOf);
                                        cyb.t(dw4Var2, rkcVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (eg1Var.e()) {
                                    }
                                    if (eg1Var.f(2) != 0) {
                                    }
                                    eg1Var.m();
                                    int f522 = eg1Var.f(16);
                                    eg1Var.m();
                                    if (eg1Var.e()) {
                                    }
                                    eg1Var.m();
                                    int f622 = eg1Var.f(13);
                                    eg1Var.m();
                                    int f722 = eg1Var.f(13);
                                    eg1Var.m();
                                    eg1Var.m();
                                    dw4 dw4Var22 = new dw4();
                                    dw4Var22.a = str;
                                    dw4Var22.r = ns7.n("video/mp2t");
                                    dw4Var22.s = ns7.n("video/mp4v-es");
                                    dw4Var22.z = f622;
                                    dw4Var22.A = f722;
                                    dw4Var22.H = f;
                                    dw4Var22.v = Collections.singletonList(copyOf);
                                    cyb.t(dw4Var22, rkcVar);
                                    this.j = true;
                                } else {
                                    v0e.g("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (eg1Var.e()) {
                                    }
                                    if (eg1Var.f(2) != 0) {
                                    }
                                    eg1Var.m();
                                    int f5222 = eg1Var.f(16);
                                    eg1Var.m();
                                    if (eg1Var.e()) {
                                    }
                                    eg1Var.m();
                                    int f6222 = eg1Var.f(13);
                                    eg1Var.m();
                                    int f7222 = eg1Var.f(13);
                                    eg1Var.m();
                                    eg1Var.m();
                                    dw4 dw4Var222 = new dw4();
                                    dw4Var222.a = str;
                                    dw4Var222.r = ns7.n("video/mp2t");
                                    dw4Var222.s = ns7.n("video/mp4v-es");
                                    dw4Var222.z = f6222;
                                    dw4Var222.A = f7222;
                                    dw4Var222.H = f;
                                    dw4Var222.v = Collections.singletonList(copyOf);
                                    cyb.t(dw4Var222, rkcVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            v0e.g("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            ep5Var.c = false;
                            ep5Var.a = 0;
                            ep5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            ep5Var.b = ep5Var.a;
                            ep5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            v0e.g("H263Reader", "Unexpected start code value");
                            ep5Var.c = false;
                            ep5Var.a = 0;
                            ep5Var.d = (byte) 0;
                        } else {
                            ep5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        ep5Var.d = (byte) 1;
                        ep5Var.c = true;
                    }
                }
                ep5Var.b(i4, 3, ep5.f);
            }
            this.f.a(i5, b, bArr);
            if (rw7Var != null) {
                if (i9 > 0) {
                    rw7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (rw7Var.b(i3)) {
                    int m = h1e.m(rw7Var.e, rw7Var.d);
                    String str2 = ovc.a;
                    byte[] bArr2 = rw7Var.d;
                    jd8 jd8Var2 = this.b;
                    jd8Var2.L(m, bArr2);
                    this.a.a(this.k, jd8Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (jd8Var.a[b + 2] == 1) {
                        rw7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    fp5 fp5Var = this.f;
                    long j = this.k;
                    fp5Var.e = i8;
                    fp5Var.d = false;
                    fp5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    fp5Var.c = i8 != 182 ? z : false;
                    fp5Var.f = 0;
                    fp5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            fp5 fp5Var2 = this.f;
            long j2 = this.k;
            fp5Var2.e = i8;
            fp5Var2.d = false;
            fp5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            fp5Var2.c = i8 != 182 ? z : false;
            fp5Var2.f = 0;
            fp5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // x04
    public final void d() {
        h1e.a(this.c);
        ep5 ep5Var = this.d;
        ep5Var.c = false;
        ep5Var.a = 0;
        ep5Var.d = (byte) 0;
        fp5 fp5Var = this.f;
        if (fp5Var != null) {
            fp5Var.b = false;
            fp5Var.c = false;
            fp5Var.d = false;
            fp5Var.e = -1;
        }
        rw7 rw7Var = this.e;
        if (rw7Var != null) {
            rw7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // x04
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        fp5 fp5Var = this.f;
        fp5Var.b = false;
        fp5Var.c = false;
        fp5Var.d = false;
        fp5Var.e = -1;
    }

    @Override // x04
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // x04
    public final void h(re4 re4Var, mpc mpcVar) {
        mpcVar.a();
        mpcVar.b();
        this.h = mpcVar.e;
        mpcVar.b();
        rkc I1 = re4Var.I1(mpcVar.d, 2);
        this.i = I1;
        this.f = new fp5(I1);
        this.a.b(re4Var, mpcVar);
    }

    @Override // x04
    public final void e() {
    }
}
