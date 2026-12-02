// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class bh5 implements jw3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final j4a a;
    public final n28 b;
    public final boolean[] c = new boolean[4];
    public final zg5 d;
    public final kn7 e;
    public ah5 f;
    public long g;
    public String h;
    public c7c i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public bh5(j4a j4aVar) {
        this.a = j4aVar;
        zg5 zg5Var = new zg5();
        zg5Var.e = new byte[128];
        this.d = zg5Var;
        this.k = -9223372036854775807L;
        this.e = new kn7(or7.H2);
        this.b = new n28();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // jw3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(n28 n28Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = n28Var.b;
        int i6 = n28Var.c;
        byte[] bArr = n28Var.a;
        this.g += n28Var.a();
        this.i.e(n28Var.a(), n28Var);
        while (true) {
            int b = lld.b(bArr, i5, i6, this.c);
            zg5 zg5Var = this.d;
            kn7 kn7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    zg5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (kn7Var != null) {
                    kn7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = n28Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    zg5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = zg5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            bld.f("H263Reader", "Unexpected start code value");
                            zg5Var.c = false;
                            zg5Var.a = 0;
                            zg5Var.d = (byte) 0;
                        } else {
                            zg5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                rmb.c();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                zg5Var.a -= i10;
                                zg5Var.c = false;
                                c7c c7cVar = this.i;
                                int i11 = zg5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) zg5Var.e, zg5Var.a);
                                ne1 ne1Var = new ne1(copyOf.length, copyOf);
                                ne1Var.o(i11);
                                ne1Var.o(4);
                                ne1Var.m();
                                ne1Var.n(8);
                                if (ne1Var.e()) {
                                    ne1Var.n(4);
                                    ne1Var.n(3);
                                }
                                int f2 = ne1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = ne1Var.f(8);
                                    int f4 = ne1Var.f(8);
                                    if (f4 == 0) {
                                        bld.f("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (ne1Var.e()) {
                                            ne1Var.n(2);
                                            ne1Var.n(1);
                                            if (ne1Var.e()) {
                                                ne1Var.n(15);
                                                ne1Var.m();
                                                ne1Var.n(15);
                                                ne1Var.m();
                                                ne1Var.n(15);
                                                ne1Var.m();
                                                ne1Var.n(3);
                                                ne1Var.n(11);
                                                ne1Var.m();
                                                ne1Var.n(15);
                                                ne1Var.m();
                                            }
                                        }
                                        if (ne1Var.f(2) != 0) {
                                            bld.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        ne1Var.m();
                                        int f5 = ne1Var.f(16);
                                        ne1Var.m();
                                        if (ne1Var.e()) {
                                            if (f5 == 0) {
                                                bld.f("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                ne1Var.n(i12);
                                            }
                                        }
                                        ne1Var.m();
                                        int f6 = ne1Var.f(13);
                                        ne1Var.m();
                                        int f7 = ne1Var.f(13);
                                        ne1Var.m();
                                        ne1Var.m();
                                        iq4 iq4Var = new iq4();
                                        iq4Var.a = str;
                                        iq4Var.r = pj7.n("video/mp2t");
                                        iq4Var.s = pj7.n("video/mp4v-es");
                                        iq4Var.z = f6;
                                        iq4Var.A = f7;
                                        iq4Var.H = f;
                                        iq4Var.v = Collections.singletonList(copyOf);
                                        psb.w(iq4Var, c7cVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (ne1Var.e()) {
                                        }
                                        if (ne1Var.f(2) != 0) {
                                        }
                                        ne1Var.m();
                                        int f52 = ne1Var.f(16);
                                        ne1Var.m();
                                        if (ne1Var.e()) {
                                        }
                                        ne1Var.m();
                                        int f62 = ne1Var.f(13);
                                        ne1Var.m();
                                        int f72 = ne1Var.f(13);
                                        ne1Var.m();
                                        ne1Var.m();
                                        iq4 iq4Var2 = new iq4();
                                        iq4Var2.a = str;
                                        iq4Var2.r = pj7.n("video/mp2t");
                                        iq4Var2.s = pj7.n("video/mp4v-es");
                                        iq4Var2.z = f62;
                                        iq4Var2.A = f72;
                                        iq4Var2.H = f;
                                        iq4Var2.v = Collections.singletonList(copyOf);
                                        psb.w(iq4Var2, c7cVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (ne1Var.e()) {
                                    }
                                    if (ne1Var.f(2) != 0) {
                                    }
                                    ne1Var.m();
                                    int f522 = ne1Var.f(16);
                                    ne1Var.m();
                                    if (ne1Var.e()) {
                                    }
                                    ne1Var.m();
                                    int f622 = ne1Var.f(13);
                                    ne1Var.m();
                                    int f722 = ne1Var.f(13);
                                    ne1Var.m();
                                    ne1Var.m();
                                    iq4 iq4Var22 = new iq4();
                                    iq4Var22.a = str;
                                    iq4Var22.r = pj7.n("video/mp2t");
                                    iq4Var22.s = pj7.n("video/mp4v-es");
                                    iq4Var22.z = f622;
                                    iq4Var22.A = f722;
                                    iq4Var22.H = f;
                                    iq4Var22.v = Collections.singletonList(copyOf);
                                    psb.w(iq4Var22, c7cVar);
                                    this.j = true;
                                } else {
                                    bld.f("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (ne1Var.e()) {
                                    }
                                    if (ne1Var.f(2) != 0) {
                                    }
                                    ne1Var.m();
                                    int f5222 = ne1Var.f(16);
                                    ne1Var.m();
                                    if (ne1Var.e()) {
                                    }
                                    ne1Var.m();
                                    int f6222 = ne1Var.f(13);
                                    ne1Var.m();
                                    int f7222 = ne1Var.f(13);
                                    ne1Var.m();
                                    ne1Var.m();
                                    iq4 iq4Var222 = new iq4();
                                    iq4Var222.a = str;
                                    iq4Var222.r = pj7.n("video/mp2t");
                                    iq4Var222.s = pj7.n("video/mp4v-es");
                                    iq4Var222.z = f6222;
                                    iq4Var222.A = f7222;
                                    iq4Var222.H = f;
                                    iq4Var222.v = Collections.singletonList(copyOf);
                                    psb.w(iq4Var222, c7cVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            bld.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            zg5Var.c = false;
                            zg5Var.a = 0;
                            zg5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            zg5Var.b = zg5Var.a;
                            zg5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            bld.f("H263Reader", "Unexpected start code value");
                            zg5Var.c = false;
                            zg5Var.a = 0;
                            zg5Var.d = (byte) 0;
                        } else {
                            zg5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        zg5Var.d = (byte) 1;
                        zg5Var.c = true;
                    }
                }
                zg5Var.b(i4, 3, zg5.f);
            }
            this.f.a(i5, b, bArr);
            if (kn7Var != null) {
                if (i9 > 0) {
                    kn7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (kn7Var.b(i3)) {
                    int m = lld.m(kn7Var.e, kn7Var.d);
                    String str2 = mhc.a;
                    byte[] bArr2 = kn7Var.d;
                    n28 n28Var2 = this.b;
                    n28Var2.L(m, bArr2);
                    this.a.a(this.k, n28Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (n28Var.a[b + 2] == 1) {
                        kn7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    ah5 ah5Var = this.f;
                    long j = this.k;
                    ah5Var.e = i8;
                    ah5Var.d = false;
                    ah5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    ah5Var.c = i8 != 182 ? z : false;
                    ah5Var.f = 0;
                    ah5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            ah5 ah5Var2 = this.f;
            long j2 = this.k;
            ah5Var2.e = i8;
            ah5Var2.d = false;
            ah5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            ah5Var2.c = i8 != 182 ? z : false;
            ah5Var2.f = 0;
            ah5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // jw3
    public final void d() {
        lld.a(this.c);
        zg5 zg5Var = this.d;
        zg5Var.c = false;
        zg5Var.a = 0;
        zg5Var.d = (byte) 0;
        ah5 ah5Var = this.f;
        if (ah5Var != null) {
            ah5Var.b = false;
            ah5Var.c = false;
            ah5Var.d = false;
            ah5Var.e = -1;
        }
        kn7 kn7Var = this.e;
        if (kn7Var != null) {
            kn7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // jw3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        ah5 ah5Var = this.f;
        ah5Var.b = false;
        ah5Var.c = false;
        ah5Var.d = false;
        ah5Var.e = -1;
    }

    @Override // jw3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // jw3
    public final void h(m94 m94Var, qbc qbcVar) {
        qbcVar.a();
        qbcVar.b();
        this.h = qbcVar.e;
        qbcVar.b();
        c7c c0 = m94Var.c0(qbcVar.d, 2);
        this.i = c0;
        this.f = new ah5(c0);
        this.a.b(m94Var, qbcVar);
    }

    @Override // jw3
    public final void e() {
    }
}
