// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ch5 implements kw3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final i4a a;
    public final m28 b;
    public final boolean[] c = new boolean[4];
    public final ah5 d;
    public final kn7 e;
    public bh5 f;
    public long g;
    public String h;
    public a7c i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public ch5(i4a i4aVar) {
        this.a = i4aVar;
        ah5 ah5Var = new ah5();
        ah5Var.e = new byte[128];
        this.d = ah5Var;
        this.k = -9223372036854775807L;
        this.e = new kn7(nr7.H2);
        this.b = new m28();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // kw3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(m28 m28Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = m28Var.b;
        int i6 = m28Var.c;
        byte[] bArr = m28Var.a;
        this.g += m28Var.a();
        this.i.e(m28Var.a(), m28Var);
        while (true) {
            int b = kld.b(bArr, i5, i6, this.c);
            ah5 ah5Var = this.d;
            kn7 kn7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    ah5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (kn7Var != null) {
                    kn7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = m28Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    ah5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = ah5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            ald.f("H263Reader", "Unexpected start code value");
                            ah5Var.c = false;
                            ah5Var.a = 0;
                            ah5Var.d = (byte) 0;
                        } else {
                            ah5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                qmb.c();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                ah5Var.a -= i10;
                                ah5Var.c = false;
                                a7c a7cVar = this.i;
                                int i11 = ah5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) ah5Var.e, ah5Var.a);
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
                                        ald.f("H263Reader", "Invalid aspect ratio");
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
                                            ald.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        ne1Var.m();
                                        int f5 = ne1Var.f(16);
                                        ne1Var.m();
                                        if (ne1Var.e()) {
                                            if (f5 == 0) {
                                                ald.f("H263Reader", "Invalid vop_increment_time_resolution");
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
                                        jq4 jq4Var = new jq4();
                                        jq4Var.a = str;
                                        jq4Var.r = pj7.n("video/mp2t");
                                        jq4Var.s = pj7.n("video/mp4v-es");
                                        jq4Var.z = f6;
                                        jq4Var.A = f7;
                                        jq4Var.H = f;
                                        jq4Var.v = Collections.singletonList(copyOf);
                                        nsb.w(jq4Var, a7cVar);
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
                                        jq4 jq4Var2 = new jq4();
                                        jq4Var2.a = str;
                                        jq4Var2.r = pj7.n("video/mp2t");
                                        jq4Var2.s = pj7.n("video/mp4v-es");
                                        jq4Var2.z = f62;
                                        jq4Var2.A = f72;
                                        jq4Var2.H = f;
                                        jq4Var2.v = Collections.singletonList(copyOf);
                                        nsb.w(jq4Var2, a7cVar);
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
                                    jq4 jq4Var22 = new jq4();
                                    jq4Var22.a = str;
                                    jq4Var22.r = pj7.n("video/mp2t");
                                    jq4Var22.s = pj7.n("video/mp4v-es");
                                    jq4Var22.z = f622;
                                    jq4Var22.A = f722;
                                    jq4Var22.H = f;
                                    jq4Var22.v = Collections.singletonList(copyOf);
                                    nsb.w(jq4Var22, a7cVar);
                                    this.j = true;
                                } else {
                                    ald.f("H263Reader", "Invalid aspect ratio");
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
                                    jq4 jq4Var222 = new jq4();
                                    jq4Var222.a = str;
                                    jq4Var222.r = pj7.n("video/mp2t");
                                    jq4Var222.s = pj7.n("video/mp4v-es");
                                    jq4Var222.z = f6222;
                                    jq4Var222.A = f7222;
                                    jq4Var222.H = f;
                                    jq4Var222.v = Collections.singletonList(copyOf);
                                    nsb.w(jq4Var222, a7cVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            ald.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            ah5Var.c = false;
                            ah5Var.a = 0;
                            ah5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            ah5Var.b = ah5Var.a;
                            ah5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            ald.f("H263Reader", "Unexpected start code value");
                            ah5Var.c = false;
                            ah5Var.a = 0;
                            ah5Var.d = (byte) 0;
                        } else {
                            ah5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        ah5Var.d = (byte) 1;
                        ah5Var.c = true;
                    }
                }
                ah5Var.b(i4, 3, ah5.f);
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
                    int m = kld.m(kn7Var.e, kn7Var.d);
                    String str2 = jhc.a;
                    byte[] bArr2 = kn7Var.d;
                    m28 m28Var2 = this.b;
                    m28Var2.L(m, bArr2);
                    this.a.a(this.k, m28Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (m28Var.a[b + 2] == 1) {
                        kn7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    bh5 bh5Var = this.f;
                    long j = this.k;
                    bh5Var.e = i8;
                    bh5Var.d = false;
                    bh5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    bh5Var.c = i8 != 182 ? z : false;
                    bh5Var.f = 0;
                    bh5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            bh5 bh5Var2 = this.f;
            long j2 = this.k;
            bh5Var2.e = i8;
            bh5Var2.d = false;
            bh5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            bh5Var2.c = i8 != 182 ? z : false;
            bh5Var2.f = 0;
            bh5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // kw3
    public final void d() {
        kld.a(this.c);
        ah5 ah5Var = this.d;
        ah5Var.c = false;
        ah5Var.a = 0;
        ah5Var.d = (byte) 0;
        bh5 bh5Var = this.f;
        if (bh5Var != null) {
            bh5Var.b = false;
            bh5Var.c = false;
            bh5Var.d = false;
            bh5Var.e = -1;
        }
        kn7 kn7Var = this.e;
        if (kn7Var != null) {
            kn7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // kw3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        bh5 bh5Var = this.f;
        bh5Var.b = false;
        bh5Var.c = false;
        bh5Var.d = false;
        bh5Var.e = -1;
    }

    @Override // kw3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // kw3
    public final void h(n94 n94Var, nbc nbcVar) {
        nbcVar.a();
        nbcVar.b();
        this.h = nbcVar.e;
        nbcVar.b();
        a7c c0 = n94Var.c0(nbcVar.d, 2);
        this.i = c0;
        this.f = new bh5(c0);
        this.a.b(n94Var, nbcVar);
    }

    @Override // kw3
    public final void e() {
    }
}
