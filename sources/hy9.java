// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class hy9 implements u7c {
    public boolean C;
    public cr4 D;
    public cr4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final dy9 a;
    public final qt3 d;
    public final nt3 e;
    public gy9 f;
    public cr4 g;
    public kt3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final se1 b = new se1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public t7c[] o = new t7c[1000];
    public final wp c = new wp(new cx9((byte) 14));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public hy9(n17 n17Var, qt3 qt3Var, nt3 nt3Var) {
        this.d = qt3Var;
        this.e = nt3Var;
        this.a = new dy9(n17Var);
    }

    public final synchronized boolean A(boolean z) {
        cr4 cr4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((fy9) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((cr4Var = this.E) == null || cr4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        kt3 kt3Var = this.h;
        if (kt3Var == null || kt3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        kt3 kt3Var = this.h;
        if (kt3Var == null || kt3Var.e() != 1) {
            return;
        }
        jt3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(cr4 cr4Var, dm4 dm4Var) {
        it3 it3Var;
        boolean z;
        cr4 cr4Var2;
        cr4 cr4Var3 = this.g;
        if (cr4Var3 == null) {
            z = true;
            it3Var = null;
        } else {
            it3Var = cr4Var3.x;
            z = false;
        }
        this.g = cr4Var;
        it3 it3Var2 = cr4Var.x;
        qt3 qt3Var = this.d;
        if (qt3Var != null) {
            int x = qt3Var.x(cr4Var);
            br4 a = cr4Var.a();
            a.W = x;
            cr4Var2 = new cr4(a);
        } else {
            cr4Var2 = cr4Var;
        }
        dm4Var.c = cr4Var2;
        dm4Var.b = this.h;
        if (qt3Var != null) {
            if (z || !Objects.equals(it3Var, it3Var2)) {
                kt3 kt3Var = this.h;
                nt3 nt3Var = this.e;
                kt3 c = qt3Var.c(nt3Var, cr4Var);
                this.h = c;
                dm4Var.b = c;
                if (kt3Var != null) {
                    kt3Var.c(nt3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(dm4 dm4Var, rb3 rb3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        se1 se1Var = this.b;
        synchronized (this) {
            rb3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    cr4 cr4Var = ((fy9) this.c.l(v)).a;
                    if (z2 || cr4Var != this.g) {
                        D(cr4Var, dm4Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            rb3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                rb3Var.addFlag(TLObject.FLAG_29);
                            }
                            rb3Var.e = this.n[w];
                            se1Var.a = this.l[w];
                            se1Var.b = this.k[w];
                            se1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            rb3Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                rb3Var.setFlags(4);
                rb3Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                cr4 cr4Var2 = this.E;
                if (cr4Var2 == null || (!z2 && cr4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(cr4Var2, dm4Var);
                }
            }
        }
        if (i2 == -4 && !rb3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                dy9 dy9Var = this.a;
                se1 se1Var2 = this.b;
                if (z4) {
                    dy9.f(dy9Var.e, rb3Var, se1Var2, dy9Var.c);
                } else {
                    dy9Var.e = dy9.f(dy9Var.e, rb3Var, se1Var2, dy9Var.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        dy9 dy9Var = this.a;
        rz0 rz0Var = dy9Var.d;
        if (((uj) rz0Var.c) != null) {
            n17 n17Var = dy9Var.a;
            synchronized (n17Var) {
                ((de3) n17Var.d).c.z(rz0Var);
                rz0 rz0Var2 = rz0Var;
                while (rz0Var2 != null) {
                    uj ujVar = (uj) rz0Var2.c;
                    ujVar.getClass();
                    n17Var.i0(ujVar);
                    rz0Var2 = (rz0) rz0Var2.d;
                    if (rz0Var2 == null || ((uj) rz0Var2.c) == null) {
                        rz0Var2 = null;
                    }
                }
            }
            rz0Var.c = null;
            rz0Var.d = null;
        }
        rz0 rz0Var3 = dy9Var.d;
        int i = dy9Var.b;
        v2f.p(((uj) rz0Var3.c) == null);
        rz0Var3.a = 0L;
        rz0Var3.b = i;
        rz0 rz0Var4 = dy9Var.d;
        dy9Var.e = rz0Var4;
        dy9Var.f = rz0Var4;
        dy9Var.g = 0L;
        dy9Var.a.B0();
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
        wp wpVar = this.c;
        SparseArray sparseArray = (SparseArray) wpVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((cx9) wpVar.d).accept(sparseArray.valueAt(i2));
        }
        wpVar.b = -1;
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
        dy9 dy9Var = this.a;
        dy9Var.e = dy9Var.d;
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
        hy9 hy9Var;
        Throwable th;
        int w;
        long j2;
        hy9 hy9Var2;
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
                        hy9Var = this;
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
                        hy9Var2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        hy9Var2 = this;
                        j3 = j;
                        p = hy9Var2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    hy9Var2.t = j3;
                    hy9Var2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                hy9Var = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            hy9Var = this;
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
                v2f.f(z);
                this.s += i;
            }
        }
        z = false;
        v2f.f(z);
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
        cr4 cr4Var = this.E;
        if (cr4Var == null || (i3 = cr4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // u7c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, t7c t7cVar) {
        int i4;
        if (this.C) {
            cr4 cr4Var = this.D;
            cr4Var.getClass();
            g(cr4Var);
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
                    amd.f("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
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
                h(j2, i4, (this.a.g - i2) - i3, i2, t7cVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, t7cVar);
    }

    @Override // u7c
    public final void b(c38 c38Var, int i, int i2) {
        while (i > 0) {
            dy9 dy9Var = this.a;
            int c = dy9Var.c(i);
            rz0 rz0Var = dy9Var.f;
            uj ujVar = (uj) rz0Var.c;
            c38Var.k(((int) (dy9Var.g - rz0Var.a)) + ujVar.b, c, ujVar.a);
            i -= c;
            long j = dy9Var.g + c;
            dy9Var.g = j;
            rz0 rz0Var2 = dy9Var.f;
            if (j == rz0Var2.b) {
                dy9Var.f = (rz0) rz0Var2.d;
            }
        }
    }

    @Override // u7c
    public final int c(y83 y83Var, int i, boolean z) {
        dy9 dy9Var = this.a;
        int c = dy9Var.c(i);
        rz0 rz0Var = dy9Var.f;
        uj ujVar = (uj) rz0Var.c;
        int read = y83Var.read(ujVar.a, ((int) (dy9Var.g - rz0Var.a)) + ujVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = dy9Var.g + read;
        dy9Var.g = j;
        rz0 rz0Var2 = dy9Var.f;
        if (j == rz0Var2.b) {
            dy9Var.f = (rz0) rz0Var2.d;
        }
        return read;
    }

    @Override // u7c
    public final /* synthetic */ void e(int i, c38 c38Var) {
        ttb.b(this, c38Var, i);
    }

    @Override // u7c
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override // u7c
    public final void g(cr4 cr4Var) {
        cr4 q = q(cr4Var);
        boolean z = false;
        this.C = false;
        this.D = cr4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((fy9) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((fy9) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (ik7.h(str) != 1 && ik7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (ik7.h(str2) != 1 && ik7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        gy9 gy9Var = this.f;
        if (gy9Var == null || !z) {
            return;
        }
        gy9Var.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((fy9) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, t7c t7cVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            v2f.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = t7cVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        cr4 cr4Var = this.E;
        cr4Var.getClass();
        qt3 qt3Var = this.d;
        pt3 f = qt3Var != null ? qt3Var.f(this.e, cr4Var) : pt3.t;
        wp wpVar = this.c;
        int z = z();
        fy9 fy9Var = new fy9(cr4Var, f);
        SparseArray sparseArray2 = (SparseArray) wpVar.c;
        if (wpVar.b == -1) {
            v2f.p(sparseArray2.size() == 0);
            wpVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            v2f.f(z >= keyAt);
            if (keyAt == z) {
                ((cx9) wpVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, fy9Var);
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
            t7c[] t7cVarArr = new t7c[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, t7cVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, t7cVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = t7cVarArr;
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
        wp wpVar = this.c;
        SparseArray sparseArray = (SparseArray) wpVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((cx9) wpVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = wpVar.b;
            if (i8 > 0) {
                wpVar.b = i8 - 1;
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
        hy9 hy9Var;
        long j2;
        dy9 dy9Var = this.a;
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
                                    hy9Var = this;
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
                    hy9Var = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        dy9Var.b(j2);
    }

    public final void l() {
        long j;
        dy9 dy9Var = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        dy9Var.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        v2f.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        v2f.f(z >= 0 && z <= this.p - this.s);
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
        wp wpVar = this.c;
        SparseArray sparseArray = (SparseArray) wpVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((cx9) wpVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        wpVar.b = sparseArray.size() > 0 ? Math.min(wpVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        rz0 rz0Var;
        dy9 dy9Var = this.a;
        long n = n(i);
        int i2 = dy9Var.b;
        v2f.f(n <= dy9Var.g);
        dy9Var.g = n;
        if (n != 0) {
            rz0 rz0Var2 = dy9Var.d;
            if (n != rz0Var2.a) {
                while (true) {
                    long j = dy9Var.g;
                    long j2 = rz0Var2.b;
                    rz0Var = (rz0) rz0Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        rz0Var2 = rz0Var;
                    }
                }
                rz0Var.getClass();
                if (((uj) rz0Var.c) != null) {
                    n17 n17Var = dy9Var.a;
                    synchronized (n17Var) {
                        ((de3) n17Var.d).c.z(rz0Var);
                        rz0 rz0Var3 = rz0Var;
                        while (rz0Var3 != null) {
                            uj ujVar = (uj) rz0Var3.c;
                            ujVar.getClass();
                            n17Var.i0(ujVar);
                            rz0Var3 = (rz0) rz0Var3.d;
                            if (rz0Var3 == null || ((uj) rz0Var3.c) == null) {
                                rz0Var3 = null;
                            }
                        }
                    }
                    rz0Var.c = null;
                    rz0Var.d = null;
                }
                rz0 rz0Var4 = new rz0(rz0Var2.b, i2);
                rz0Var2.d = rz0Var4;
                if (dy9Var.g == rz0Var2.b) {
                    rz0Var2 = rz0Var4;
                }
                dy9Var.f = rz0Var2;
                if (dy9Var.e == rz0Var) {
                    dy9Var.e = rz0Var4;
                    return;
                }
                return;
            }
        }
        dy9Var.a(dy9Var.d);
        rz0 rz0Var5 = new rz0(dy9Var.g, i2);
        dy9Var.d = rz0Var5;
        dy9Var.e = rz0Var5;
        dy9Var.f = rz0Var5;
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

    public cr4 q(cr4 cr4Var) {
        if (this.I == 0 || cr4Var.y == Long.MAX_VALUE) {
            return cr4Var;
        }
        br4 a = cr4Var.a();
        a.x = cr4Var.y + this.I;
        return new cr4(a);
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

    public final synchronized cr4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // u7c
    public final void d(long j) {
    }
}
