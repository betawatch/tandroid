// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class oj5 implements lx3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final f7a a;
    public final o58 b;
    public final boolean[] c = new boolean[4];
    public final mj5 d;
    public final lp7 e;
    public nj5 f;
    public long g;
    public String h;
    public dac i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public oj5(f7a f7aVar) {
        this.a = f7aVar;
        mj5 mj5Var = new mj5();
        mj5Var.e = new byte[128];
        this.d = mj5Var;
        this.k = -9223372036854775807L;
        this.e = new lp7(ru7.H2);
        this.b = new o58();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // lx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(o58 o58Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = o58Var.b;
        int i6 = o58Var.c;
        byte[] bArr = o58Var.a;
        this.g += o58Var.a();
        this.i.e(o58Var.a(), o58Var);
        while (true) {
            int b = rod.b(bArr, i5, i6, this.c);
            mj5 mj5Var = this.d;
            lp7 lp7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    mj5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (lp7Var != null) {
                    lp7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = o58Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    mj5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = mj5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            hod.f("H263Reader", "Unexpected start code value");
                            mj5Var.c = false;
                            mj5Var.a = 0;
                            mj5Var.d = (byte) 0;
                        } else {
                            mj5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                xpb.b();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                mj5Var.a -= i10;
                                mj5Var.c = false;
                                dac dacVar = this.i;
                                int i11 = mj5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) mj5Var.e, mj5Var.a);
                                jf1 jf1Var = new jf1(copyOf.length, copyOf);
                                jf1Var.o(i11);
                                jf1Var.o(4);
                                jf1Var.m();
                                jf1Var.n(8);
                                if (jf1Var.e()) {
                                    jf1Var.n(4);
                                    jf1Var.n(3);
                                }
                                int f2 = jf1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = jf1Var.f(8);
                                    int f4 = jf1Var.f(8);
                                    if (f4 == 0) {
                                        hod.f("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (jf1Var.e()) {
                                            jf1Var.n(2);
                                            jf1Var.n(1);
                                            if (jf1Var.e()) {
                                                jf1Var.n(15);
                                                jf1Var.m();
                                                jf1Var.n(15);
                                                jf1Var.m();
                                                jf1Var.n(15);
                                                jf1Var.m();
                                                jf1Var.n(3);
                                                jf1Var.n(11);
                                                jf1Var.m();
                                                jf1Var.n(15);
                                                jf1Var.m();
                                            }
                                        }
                                        if (jf1Var.f(2) != 0) {
                                            hod.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        jf1Var.m();
                                        int f5 = jf1Var.f(16);
                                        jf1Var.m();
                                        if (jf1Var.e()) {
                                            if (f5 == 0) {
                                                hod.f("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                jf1Var.n(i12);
                                            }
                                        }
                                        jf1Var.m();
                                        int f6 = jf1Var.f(13);
                                        jf1Var.m();
                                        int f7 = jf1Var.f(13);
                                        jf1Var.m();
                                        jf1Var.m();
                                        rr4 rr4Var = new rr4();
                                        rr4Var.a = str;
                                        rr4Var.r = tl7.n("video/mp2t");
                                        rr4Var.s = tl7.n("video/mp4v-es");
                                        rr4Var.z = f6;
                                        rr4Var.A = f7;
                                        rr4Var.H = f;
                                        rr4Var.v = Collections.singletonList(copyOf);
                                        gwb.v(rr4Var, dacVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (jf1Var.e()) {
                                        }
                                        if (jf1Var.f(2) != 0) {
                                        }
                                        jf1Var.m();
                                        int f52 = jf1Var.f(16);
                                        jf1Var.m();
                                        if (jf1Var.e()) {
                                        }
                                        jf1Var.m();
                                        int f62 = jf1Var.f(13);
                                        jf1Var.m();
                                        int f72 = jf1Var.f(13);
                                        jf1Var.m();
                                        jf1Var.m();
                                        rr4 rr4Var2 = new rr4();
                                        rr4Var2.a = str;
                                        rr4Var2.r = tl7.n("video/mp2t");
                                        rr4Var2.s = tl7.n("video/mp4v-es");
                                        rr4Var2.z = f62;
                                        rr4Var2.A = f72;
                                        rr4Var2.H = f;
                                        rr4Var2.v = Collections.singletonList(copyOf);
                                        gwb.v(rr4Var2, dacVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (jf1Var.e()) {
                                    }
                                    if (jf1Var.f(2) != 0) {
                                    }
                                    jf1Var.m();
                                    int f522 = jf1Var.f(16);
                                    jf1Var.m();
                                    if (jf1Var.e()) {
                                    }
                                    jf1Var.m();
                                    int f622 = jf1Var.f(13);
                                    jf1Var.m();
                                    int f722 = jf1Var.f(13);
                                    jf1Var.m();
                                    jf1Var.m();
                                    rr4 rr4Var22 = new rr4();
                                    rr4Var22.a = str;
                                    rr4Var22.r = tl7.n("video/mp2t");
                                    rr4Var22.s = tl7.n("video/mp4v-es");
                                    rr4Var22.z = f622;
                                    rr4Var22.A = f722;
                                    rr4Var22.H = f;
                                    rr4Var22.v = Collections.singletonList(copyOf);
                                    gwb.v(rr4Var22, dacVar);
                                    this.j = true;
                                } else {
                                    hod.f("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (jf1Var.e()) {
                                    }
                                    if (jf1Var.f(2) != 0) {
                                    }
                                    jf1Var.m();
                                    int f5222 = jf1Var.f(16);
                                    jf1Var.m();
                                    if (jf1Var.e()) {
                                    }
                                    jf1Var.m();
                                    int f6222 = jf1Var.f(13);
                                    jf1Var.m();
                                    int f7222 = jf1Var.f(13);
                                    jf1Var.m();
                                    jf1Var.m();
                                    rr4 rr4Var222 = new rr4();
                                    rr4Var222.a = str;
                                    rr4Var222.r = tl7.n("video/mp2t");
                                    rr4Var222.s = tl7.n("video/mp4v-es");
                                    rr4Var222.z = f6222;
                                    rr4Var222.A = f7222;
                                    rr4Var222.H = f;
                                    rr4Var222.v = Collections.singletonList(copyOf);
                                    gwb.v(rr4Var222, dacVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            hod.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            mj5Var.c = false;
                            mj5Var.a = 0;
                            mj5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            mj5Var.b = mj5Var.a;
                            mj5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            hod.f("H263Reader", "Unexpected start code value");
                            mj5Var.c = false;
                            mj5Var.a = 0;
                            mj5Var.d = (byte) 0;
                        } else {
                            mj5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        mj5Var.d = (byte) 1;
                        mj5Var.c = true;
                    }
                }
                mj5Var.b(i4, 3, mj5.f);
            }
            this.f.a(i5, b, bArr);
            if (lp7Var != null) {
                if (i9 > 0) {
                    lp7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (lp7Var.b(i3)) {
                    int m = rod.m(lp7Var.e, lp7Var.d);
                    String str2 = nkc.a;
                    byte[] bArr2 = lp7Var.d;
                    o58 o58Var2 = this.b;
                    o58Var2.L(m, bArr2);
                    this.a.a(this.k, o58Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (o58Var.a[b + 2] == 1) {
                        lp7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    nj5 nj5Var = this.f;
                    long j = this.k;
                    nj5Var.e = i8;
                    nj5Var.d = false;
                    nj5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    nj5Var.c = i8 != 182 ? z : false;
                    nj5Var.f = 0;
                    nj5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            nj5 nj5Var2 = this.f;
            long j2 = this.k;
            nj5Var2.e = i8;
            nj5Var2.d = false;
            nj5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            nj5Var2.c = i8 != 182 ? z : false;
            nj5Var2.f = 0;
            nj5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // lx3
    public final void d() {
        rod.a(this.c);
        mj5 mj5Var = this.d;
        mj5Var.c = false;
        mj5Var.a = 0;
        mj5Var.d = (byte) 0;
        nj5 nj5Var = this.f;
        if (nj5Var != null) {
            nj5Var.b = false;
            nj5Var.c = false;
            nj5Var.d = false;
            nj5Var.e = -1;
        }
        lp7 lp7Var = this.e;
        if (lp7Var != null) {
            lp7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // lx3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        nj5 nj5Var = this.f;
        nj5Var.b = false;
        nj5Var.c = false;
        nj5Var.d = false;
        nj5Var.e = -1;
    }

    @Override // lx3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // lx3
    public final void h(na4 na4Var, tec tecVar) {
        tecVar.a();
        tecVar.b();
        this.h = tecVar.e;
        tecVar.b();
        dac o0 = na4Var.o0(tecVar.d, 2);
        this.i = o0;
        this.f = new nj5(o0);
        this.a.b(na4Var, tecVar);
    }

    @Override // lx3
    public final void e() {
    }
}
