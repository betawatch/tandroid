// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class aaa implements llc {
    public boolean C;
    public gx4 D;
    public gx4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final v9a a;
    public final jy3 d;
    public final gy3 e;
    public z9a f;
    public gx4 g;
    public dy3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final ug1 b = new ug1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public klc[] o = new klc[1000];
    public final lr c = new lr(new ou9((byte) 24));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public aaa(z63 z63Var, jy3 jy3Var, gy3 gy3Var) {
        this.d = jy3Var;
        this.e = gy3Var;
        this.a = new v9a(z63Var);
    }

    public final synchronized boolean A(boolean z) {
        gx4 gx4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((y9a) this.c.m(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((gx4Var = this.E) == null || gx4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        dy3 dy3Var = this.h;
        if (dy3Var == null || dy3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        dy3 dy3Var = this.h;
        if (dy3Var == null || dy3Var.e() != 1) {
            return;
        }
        cy3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(gx4 gx4Var, yi4 yi4Var) {
        by3 by3Var;
        boolean z;
        gx4 gx4Var2;
        gx4 gx4Var3 = this.g;
        if (gx4Var3 == null) {
            z = true;
            by3Var = null;
        } else {
            by3Var = gx4Var3.x;
            z = false;
        }
        this.g = gx4Var;
        by3 by3Var2 = gx4Var.x;
        jy3 jy3Var = this.d;
        if (jy3Var != null) {
            int D0 = jy3Var.D0(gx4Var);
            fx4 a = gx4Var.a();
            a.W = D0;
            gx4Var2 = new gx4(a);
        } else {
            gx4Var2 = gx4Var;
        }
        yi4Var.c = gx4Var2;
        yi4Var.b = this.h;
        if (jy3Var != null) {
            if (z || !Objects.equals(by3Var, by3Var2)) {
                dy3 dy3Var = this.h;
                gy3 gy3Var = this.e;
                dy3 g = jy3Var.g(gy3Var, gx4Var);
                this.h = g;
                yi4Var.b = g;
                if (dy3Var != null) {
                    dy3Var.c(gy3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(yi4 yi4Var, ze3 ze3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        ug1 ug1Var = this.b;
        synchronized (this) {
            ze3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    gx4 gx4Var = ((y9a) this.c.m(v)).a;
                    if (z2 || gx4Var != this.g) {
                        D(gx4Var, yi4Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            ze3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                ze3Var.addFlag(TLObject.FLAG_29);
                            }
                            ze3Var.e = this.n[w];
                            ug1Var.a = this.l[w];
                            ug1Var.b = this.k[w];
                            ug1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            ze3Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                ze3Var.setFlags(4);
                ze3Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                gx4 gx4Var2 = this.E;
                if (gx4Var2 == null || (!z2 && gx4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(gx4Var2, yi4Var);
                }
            }
        }
        if (i2 == -4 && !ze3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                v9a v9aVar = this.a;
                ug1 ug1Var2 = this.b;
                if (z4) {
                    v9a.f(v9aVar.e, ze3Var, ug1Var2, v9aVar.c);
                } else {
                    v9aVar.e = v9a.f(v9aVar.e, ze3Var, ug1Var2, v9aVar.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        v9a v9aVar = this.a;
        p11 p11Var = v9aVar.d;
        if (((il) p11Var.c) != null) {
            z63 z63Var = v9aVar.a;
            synchronized (z63Var) {
                ((wh3) z63Var.d).c.z(p11Var);
                p11 p11Var2 = p11Var;
                while (p11Var2 != null) {
                    il ilVar = (il) p11Var2.c;
                    ilVar.getClass();
                    z63Var.z(ilVar);
                    p11Var2 = (p11) p11Var2.d;
                    if (p11Var2 == null || ((il) p11Var2.c) == null) {
                        p11Var2 = null;
                    }
                }
            }
            p11Var.c = null;
            p11Var.d = null;
        }
        p11 p11Var3 = v9aVar.d;
        int i = v9aVar.b;
        tjf.q(((il) p11Var3.c) == null);
        p11Var3.a = 0L;
        p11Var3.b = i;
        p11 p11Var4 = v9aVar.d;
        v9aVar.e = p11Var4;
        v9aVar.f = p11Var4;
        v9aVar.g = 0L;
        v9aVar.a.B();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.x = -1;
        this.y = -1;
        this.A = true;
        this.t = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = Long.MIN_VALUE;
        this.z = false;
        lr lrVar = this.c;
        SparseArray sparseArray = (SparseArray) lrVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((ou9) lrVar.d).accept(sparseArray.valueAt(i2));
        }
        lrVar.b = -1;
        sparseArray.clear();
        if (z) {
            this.D = null;
            this.E = null;
            this.B = true;
            this.G = true;
        }
    }

    public final synchronized void H() {
        this.s = 0;
        v9a v9aVar = this.a;
        v9aVar.e = v9aVar.d;
    }

    public final synchronized boolean I(int i) {
        H();
        int i2 = this.q;
        if (i < i2 || i > this.p + i2) {
            return false;
        }
        int i3 = this.x;
        if (i3 != -1 && i >= i3) {
            return false;
        }
        int i4 = this.y;
        if (i4 != -1 && i >= i4) {
            return false;
        }
        this.t = Long.MIN_VALUE;
        this.s = i - i2;
        return true;
    }

    public final synchronized boolean J(long j, boolean z) {
        aaa aaaVar;
        Throwable th;
        int w;
        long j2;
        aaa aaaVar2;
        long j3;
        int p;
        try {
            try {
                H();
                w = w(this.s);
                long j4 = this.u;
                j2 = this.w;
                if (j4 != Long.MIN_VALUE) {
                    try {
                        j2 = Math.min(j2, j4);
                    } catch (Throwable th2) {
                        th = th2;
                        aaaVar = this;
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
            try {
                int i = this.s;
                int i2 = this.p;
                if ((i != i2) && j >= this.n[w] && (j <= j2 || z)) {
                    if (this.G) {
                        int i3 = i2 - i;
                        int i4 = 0;
                        while (true) {
                            if (i4 < i3) {
                                if (this.n[w] >= j) {
                                    i3 = i4;
                                    break;
                                }
                                w++;
                                if (w == this.i) {
                                    w = 0;
                                }
                                i4++;
                            } else if (!z) {
                                i3 = -1;
                            }
                        }
                        int i5 = i3;
                        aaaVar2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        aaaVar2 = this;
                        j3 = j;
                        p = aaaVar2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    aaaVar2.t = j3;
                    aaaVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                aaaVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            aaaVar = this;
            th = th;
            throw th;
        }
        return false;
    }

    public final synchronized void K(long j) {
        if (j == this.u) {
            return;
        }
        this.u = j;
        this.x = -1;
        this.y = -1;
        if (j != Long.MIN_VALUE && j <= this.w) {
            for (int i = 0; i < this.p; i++) {
                int w = w(i);
                M(this.q + i, this.m[w], this.n[w]);
                if (this.x != -1) {
                    break;
                }
            }
        }
    }

    public final synchronized void L(int i) {
        boolean z;
        if (i >= 0) {
            if (this.s + i <= this.p) {
                z = true;
                tjf.f(z);
                this.s += i;
            }
        }
        z = false;
        tjf.f(z);
        this.s += i;
    }

    public final void M(int i, int i2, long j) {
        int i3;
        long j2 = this.u;
        if (j2 == Long.MIN_VALUE || this.x != -1) {
            return;
        }
        if (j < j2) {
            this.y = -1;
            return;
        }
        int i4 = this.y;
        if (i4 == -1) {
            this.y = i;
            i4 = i;
        }
        int i5 = (i - i4) + 1;
        boolean z = (i2 & 1) != 0;
        boolean z2 = (i2 & TLObject.FLAG_29) != 0;
        gx4 gx4Var = this.E;
        if (gx4Var == null || (i3 = gx4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // llc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, klc klcVar) {
        int i4;
        if (this.C) {
            gx4 gx4Var = this.D;
            gx4Var.getClass();
            g(gx4Var);
        }
        int i5 = i & 1;
        boolean z = i5 != 0;
        if (this.A) {
            if (!z) {
                return;
            } else {
                this.A = false;
            }
        }
        long j2 = this.I + j;
        if (this.G) {
            if (j2 < this.t) {
                return;
            }
            if (i5 == 0) {
                if (!this.H) {
                    b2e.g("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
                    this.H = true;
                }
                i4 = i | 1;
                if (this.J) {
                    if (!z) {
                        return;
                    }
                    synchronized (this) {
                        if (this.p == 0) {
                            r3 = j2 > this.v;
                        } else if (t() >= j2) {
                            r3 = false;
                        } else {
                            n(this.q + i(j2));
                        }
                    }
                    if (!r3) {
                        return;
                    } else {
                        this.J = false;
                    }
                }
                h(j2, i4, (this.a.g - i2) - i3, i2, klcVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, klcVar);
    }

    @Override // llc
    public final void b(yd8 yd8Var, int i, int i2) {
        while (i > 0) {
            v9a v9aVar = this.a;
            int c = v9aVar.c(i);
            p11 p11Var = v9aVar.f;
            il ilVar = (il) p11Var.c;
            yd8Var.k(((int) (v9aVar.g - p11Var.a)) + ilVar.b, c, ilVar.a);
            i -= c;
            long j = v9aVar.g + c;
            v9aVar.g = j;
            p11 p11Var2 = v9aVar.f;
            if (j == p11Var2.b) {
                v9aVar.f = (p11) p11Var2.d;
            }
        }
    }

    @Override // llc
    public final int c(cc3 cc3Var, int i, boolean z) {
        v9a v9aVar = this.a;
        int c = v9aVar.c(i);
        p11 p11Var = v9aVar.f;
        il ilVar = (il) p11Var.c;
        int read = cc3Var.read(ilVar.a, ((int) (v9aVar.g - p11Var.a)) + ilVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = v9aVar.g + read;
        v9aVar.g = j;
        p11 p11Var2 = v9aVar.f;
        if (j == p11Var2.b) {
            v9aVar.f = (p11) p11Var2.d;
        }
        return read;
    }

    @Override // llc
    public final /* synthetic */ void e(int i, yd8 yd8Var) {
        bxb.e(this, yd8Var, i);
    }

    @Override // llc
    public final int f(cc3 cc3Var, int i, boolean z) {
        return c(cc3Var, i, z);
    }

    @Override // llc
    public final void g(gx4 gx4Var) {
        gx4 q = q(gx4Var);
        boolean z = false;
        this.C = false;
        this.D = gx4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((y9a) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((y9a) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (lt7.h(str) != 1 && lt7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (lt7.h(str2) != 1 && lt7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        z9a z9aVar = this.f;
        if (z9aVar == null || !z) {
            return;
        }
        z9aVar.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((y9a) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, klc klcVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            tjf.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = klcVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        gx4 gx4Var = this.E;
        gx4Var.getClass();
        jy3 jy3Var = this.d;
        iy3 h = jy3Var != null ? jy3Var.h(this.e, gx4Var) : iy3.t;
        lr lrVar = this.c;
        int z = z();
        y9a y9aVar = new y9a(gx4Var, h);
        SparseArray sparseArray2 = (SparseArray) lrVar.c;
        if (lrVar.b == -1) {
            tjf.q(sparseArray2.size() == 0);
            lrVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            tjf.f(z >= keyAt);
            if (keyAt == z) {
                ((ou9) lrVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, y9aVar);
        int i4 = this.p + 1;
        this.p = i4;
        int i5 = this.i;
        if (i4 == i5) {
            int i6 = i5 + 1000;
            long[] jArr = new long[i6];
            long[] jArr2 = new long[i6];
            long[] jArr3 = new long[i6];
            int[] iArr = new int[i6];
            int[] iArr2 = new int[i6];
            klc[] klcVarArr = new klc[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, klcVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, klcVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = klcVarArr;
            this.j = jArr;
            this.r = 0;
            this.i = i6;
        }
    }

    public final int i(long j) {
        int i = this.p;
        int w = w(i - 1);
        while (i > this.s && this.n[w] >= j) {
            i--;
            w--;
            if (w == -1) {
                w = this.i - 1;
            }
        }
        return i;
    }

    public final long j(int i) {
        this.v = Math.max(this.v, u(i));
        this.p -= i;
        int i2 = this.q + i;
        this.q = i2;
        int i3 = this.r + i;
        this.r = i3;
        int i4 = this.i;
        if (i3 >= i4) {
            this.r = i3 - i4;
        }
        int i5 = this.s - i;
        this.s = i5;
        int i6 = 0;
        if (i5 < 0) {
            this.s = 0;
        }
        lr lrVar = this.c;
        SparseArray sparseArray = (SparseArray) lrVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((ou9) lrVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = lrVar.b;
            if (i8 > 0) {
                lrVar.b = i8 - 1;
            }
            i6 = i7;
        }
        if (this.p != 0) {
            return this.k[this.r];
        }
        int i9 = this.r;
        if (i9 == 0) {
            i9 = this.i;
        }
        return this.k[i9 - 1] + this.l[r7];
    }

    public final void k(long j, boolean z) {
        Throwable th;
        aaa aaaVar;
        long j2;
        v9a v9aVar = this.a;
        synchronized (this) {
            try {
                try {
                    int i = this.p;
                    j2 = -1;
                    if (i != 0) {
                        long[] jArr = this.n;
                        int i2 = this.r;
                        if (j >= jArr[i2]) {
                            if (z) {
                                try {
                                    int i3 = this.s;
                                    if (i3 != i) {
                                        i = i3 + 1;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    aaaVar = this;
                                    throw th;
                                }
                            }
                            int p = p(i2, i, j, false);
                            if (p != -1) {
                                j2 = j(p);
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    aaaVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        v9aVar.b(j2);
    }

    public final void l() {
        long j;
        v9a v9aVar = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        v9aVar.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        tjf.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        tjf.f(z >= 0 && z <= this.p - this.s);
        int i2 = this.p - z;
        this.p = i2;
        this.w = Math.max(this.v, u(i2));
        if (z == 0 && this.z) {
            z2 = true;
        }
        this.z = z2;
        int i3 = this.x;
        if (i3 != -1 && i < i3) {
            this.x = -1;
        }
        int i4 = this.y;
        if (i4 != -1 && i < i4) {
            this.y = -1;
        }
        lr lrVar = this.c;
        SparseArray sparseArray = (SparseArray) lrVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((ou9) lrVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        lrVar.b = sparseArray.size() > 0 ? Math.min(lrVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        p11 p11Var;
        v9a v9aVar = this.a;
        long n = n(i);
        int i2 = v9aVar.b;
        tjf.f(n <= v9aVar.g);
        v9aVar.g = n;
        if (n != 0) {
            p11 p11Var2 = v9aVar.d;
            if (n != p11Var2.a) {
                while (true) {
                    long j = v9aVar.g;
                    long j2 = p11Var2.b;
                    p11Var = (p11) p11Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        p11Var2 = p11Var;
                    }
                }
                p11Var.getClass();
                if (((il) p11Var.c) != null) {
                    z63 z63Var = v9aVar.a;
                    synchronized (z63Var) {
                        ((wh3) z63Var.d).c.z(p11Var);
                        p11 p11Var3 = p11Var;
                        while (p11Var3 != null) {
                            il ilVar = (il) p11Var3.c;
                            ilVar.getClass();
                            z63Var.z(ilVar);
                            p11Var3 = (p11) p11Var3.d;
                            if (p11Var3 == null || ((il) p11Var3.c) == null) {
                                p11Var3 = null;
                            }
                        }
                    }
                    p11Var.c = null;
                    p11Var.d = null;
                }
                p11 p11Var4 = new p11(p11Var2.b, i2);
                p11Var2.d = p11Var4;
                if (v9aVar.g == p11Var2.b) {
                    p11Var2 = p11Var4;
                }
                v9aVar.f = p11Var2;
                if (v9aVar.e == p11Var) {
                    v9aVar.e = p11Var4;
                    return;
                }
                return;
            }
        }
        v9aVar.a(v9aVar.d);
        p11 p11Var5 = new p11(v9aVar.g, i2);
        v9aVar.d = p11Var5;
        v9aVar.e = p11Var5;
        v9aVar.f = p11Var5;
    }

    public final int p(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.n[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.m[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.i) {
                i = 0;
            }
        }
        return i3;
    }

    public gx4 q(gx4 gx4Var) {
        if (this.I == 0 || gx4Var.y == Long.MAX_VALUE) {
            return gx4Var;
        }
        fx4 a = gx4Var.a();
        a.x = gx4Var.y + this.I;
        return new gx4(a);
    }

    public final synchronized long r() {
        return this.p == 0 ? Long.MIN_VALUE : this.n[this.r];
    }

    public final synchronized long s() {
        return this.w;
    }

    public final synchronized long t() {
        return Math.max(this.v, u(this.s));
    }

    public final long u(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int w = w(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.n[w]);
            if ((this.m[w] & 1) != 0) {
                return j;
            }
            w--;
            if (w == -1) {
                w = this.i - 1;
            }
        }
        return j;
    }

    public final int v() {
        return this.q + this.s;
    }

    public final int w(int i) {
        int i2 = this.r + i;
        int i3 = this.i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final synchronized int x(long j, boolean z) {
        try {
            try {
                int w = w(this.s);
                int i = this.s;
                int i2 = this.p;
                if (!(i != i2) || j < this.n[w]) {
                    return 0;
                }
                if (j > this.w && z) {
                    return i2 - i;
                }
                int p = p(w, i2 - i, j, true);
                if (p == -1) {
                    return 0;
                }
                return p;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final synchronized gx4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // llc
    public final void d(long j) {
    }
}
