// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qh5 implements hx3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final q3a a;
    public final h48 b;
    public final boolean[] c = new boolean[4];
    public final oh5 d;
    public final un7 e;
    public ph5 f;
    public long g;
    public String h;
    public m8f i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public qh5(q3a q3aVar) {
        this.a = q3aVar;
        oh5 oh5Var = new oh5();
        oh5Var.e = new byte[128];
        this.d = oh5Var;
        this.k = -9223372036854775807L;
        this.e = new un7(ws7.H2);
        this.b = new h48();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // hx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(h48 h48Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = h48Var.b;
        int i6 = h48Var.c;
        byte[] bArr = h48Var.a;
        this.g += h48Var.a();
        this.i.e(h48Var.a(), h48Var);
        while (true) {
            int b = jpg.b(bArr, i5, i6, this.c);
            oh5 oh5Var = this.d;
            un7 un7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    oh5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (un7Var != null) {
                    un7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = h48Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    oh5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = oh5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            log.g("H263Reader", "Unexpected start code value");
                            oh5Var.c = false;
                            oh5Var.a = 0;
                            oh5Var.d = (byte) 0;
                        } else {
                            oh5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                une.a();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                oh5Var.a -= i10;
                                oh5Var.c = false;
                                m8f m8fVar = this.i;
                                int i11 = oh5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) oh5Var.e, oh5Var.a);
                                af1 af1Var = new af1(copyOf.length, copyOf);
                                af1Var.o(i11);
                                af1Var.o(4);
                                af1Var.m();
                                af1Var.n(8);
                                if (af1Var.e()) {
                                    af1Var.n(4);
                                    af1Var.n(3);
                                }
                                int f2 = af1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = af1Var.f(8);
                                    int f4 = af1Var.f(8);
                                    if (f4 == 0) {
                                        log.g("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (af1Var.e()) {
                                            af1Var.n(2);
                                            af1Var.n(1);
                                            if (af1Var.e()) {
                                                af1Var.n(15);
                                                af1Var.m();
                                                af1Var.n(15);
                                                af1Var.m();
                                                af1Var.n(15);
                                                af1Var.m();
                                                af1Var.n(3);
                                                af1Var.n(11);
                                                af1Var.m();
                                                af1Var.n(15);
                                                af1Var.m();
                                            }
                                        }
                                        if (af1Var.f(2) != 0) {
                                            log.g("H263Reader", "Unhandled video object layer shape");
                                        }
                                        af1Var.m();
                                        int f5 = af1Var.f(16);
                                        af1Var.m();
                                        if (af1Var.e()) {
                                            if (f5 == 0) {
                                                log.g("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                af1Var.n(i12);
                                            }
                                        }
                                        af1Var.m();
                                        int f6 = af1Var.f(13);
                                        af1Var.m();
                                        int f7 = af1Var.f(13);
                                        af1Var.m();
                                        af1Var.m();
                                        pq4 pq4Var = new pq4();
                                        pq4Var.a = str;
                                        pq4Var.r = rj7.n("video/mp2t");
                                        pq4Var.s = rj7.n("video/mp4v-es");
                                        pq4Var.z = f6;
                                        pq4Var.A = f7;
                                        pq4Var.H = f;
                                        pq4Var.v = Collections.singletonList(copyOf);
                                        loa.t(pq4Var, m8fVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (af1Var.e()) {
                                        }
                                        if (af1Var.f(2) != 0) {
                                        }
                                        af1Var.m();
                                        int f52 = af1Var.f(16);
                                        af1Var.m();
                                        if (af1Var.e()) {
                                        }
                                        af1Var.m();
                                        int f62 = af1Var.f(13);
                                        af1Var.m();
                                        int f72 = af1Var.f(13);
                                        af1Var.m();
                                        af1Var.m();
                                        pq4 pq4Var2 = new pq4();
                                        pq4Var2.a = str;
                                        pq4Var2.r = rj7.n("video/mp2t");
                                        pq4Var2.s = rj7.n("video/mp4v-es");
                                        pq4Var2.z = f62;
                                        pq4Var2.A = f72;
                                        pq4Var2.H = f;
                                        pq4Var2.v = Collections.singletonList(copyOf);
                                        loa.t(pq4Var2, m8fVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (af1Var.e()) {
                                    }
                                    if (af1Var.f(2) != 0) {
                                    }
                                    af1Var.m();
                                    int f522 = af1Var.f(16);
                                    af1Var.m();
                                    if (af1Var.e()) {
                                    }
                                    af1Var.m();
                                    int f622 = af1Var.f(13);
                                    af1Var.m();
                                    int f722 = af1Var.f(13);
                                    af1Var.m();
                                    af1Var.m();
                                    pq4 pq4Var22 = new pq4();
                                    pq4Var22.a = str;
                                    pq4Var22.r = rj7.n("video/mp2t");
                                    pq4Var22.s = rj7.n("video/mp4v-es");
                                    pq4Var22.z = f622;
                                    pq4Var22.A = f722;
                                    pq4Var22.H = f;
                                    pq4Var22.v = Collections.singletonList(copyOf);
                                    loa.t(pq4Var22, m8fVar);
                                    this.j = true;
                                } else {
                                    log.g("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (af1Var.e()) {
                                    }
                                    if (af1Var.f(2) != 0) {
                                    }
                                    af1Var.m();
                                    int f5222 = af1Var.f(16);
                                    af1Var.m();
                                    if (af1Var.e()) {
                                    }
                                    af1Var.m();
                                    int f6222 = af1Var.f(13);
                                    af1Var.m();
                                    int f7222 = af1Var.f(13);
                                    af1Var.m();
                                    af1Var.m();
                                    pq4 pq4Var222 = new pq4();
                                    pq4Var222.a = str;
                                    pq4Var222.r = rj7.n("video/mp2t");
                                    pq4Var222.s = rj7.n("video/mp4v-es");
                                    pq4Var222.z = f6222;
                                    pq4Var222.A = f7222;
                                    pq4Var222.H = f;
                                    pq4Var222.v = Collections.singletonList(copyOf);
                                    loa.t(pq4Var222, m8fVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            log.g("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            oh5Var.c = false;
                            oh5Var.a = 0;
                            oh5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            oh5Var.b = oh5Var.a;
                            oh5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            log.g("H263Reader", "Unexpected start code value");
                            oh5Var.c = false;
                            oh5Var.a = 0;
                            oh5Var.d = (byte) 0;
                        } else {
                            oh5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        oh5Var.d = (byte) 1;
                        oh5Var.c = true;
                    }
                }
                oh5Var.b(i4, 3, oh5.f);
            }
            this.f.a(i5, b, bArr);
            if (un7Var != null) {
                if (i9 > 0) {
                    un7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (un7Var.b(i3)) {
                    int m = jpg.m(un7Var.e, un7Var.d);
                    String str2 = pjf.a;
                    byte[] bArr2 = un7Var.d;
                    h48 h48Var2 = this.b;
                    h48Var2.L(m, bArr2);
                    this.a.a(this.k, h48Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (h48Var.a[b + 2] == 1) {
                        un7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    ph5 ph5Var = this.f;
                    long j = this.k;
                    ph5Var.e = i8;
                    ph5Var.d = false;
                    ph5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    ph5Var.c = i8 != 182 ? z : false;
                    ph5Var.f = 0;
                    ph5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            ph5 ph5Var2 = this.f;
            long j2 = this.k;
            ph5Var2.e = i8;
            ph5Var2.d = false;
            ph5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            ph5Var2.c = i8 != 182 ? z : false;
            ph5Var2.f = 0;
            ph5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // hx3
    public final void d() {
        jpg.a(this.c);
        oh5 oh5Var = this.d;
        oh5Var.c = false;
        oh5Var.a = 0;
        oh5Var.d = (byte) 0;
        ph5 ph5Var = this.f;
        if (ph5Var != null) {
            ph5Var.b = false;
            ph5Var.c = false;
            ph5Var.d = false;
            ph5Var.e = -1;
        }
        un7 un7Var = this.e;
        if (un7Var != null) {
            un7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // hx3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        ph5 ph5Var = this.f;
        ph5Var.b = false;
        ph5Var.c = false;
        ph5Var.d = false;
        ph5Var.e = -1;
    }

    @Override // hx3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // hx3
    public final void h(y94 y94Var, mdf mdfVar) {
        mdfVar.a();
        mdfVar.b();
        this.h = mdfVar.e;
        mdfVar.b();
        m8f D1 = y94Var.D1(mdfVar.d, 2);
        this.i = D1;
        this.f = new ph5(D1);
        this.a.b(y94Var, mdfVar);
    }

    @Override // hx3
    public final void e() {
    }
}
