// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class v1a implements dcc {
    public boolean C;
    public hs4 D;
    public hs4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final r1a a;
    public final ou3 d;
    public final lu3 e;
    public u1a f;
    public hs4 g;
    public iu3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final gf1 b = new gf1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public ccc[] o = new ccc[1000];
    public final kq c = new kq(new gy9((byte) 19));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public v1a(v37 v37Var, ou3 ou3Var, lu3 lu3Var) {
        this.d = ou3Var;
        this.e = lu3Var;
        this.a = new r1a(v37Var);
    }

    public final synchronized boolean A(boolean z) {
        hs4 hs4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((t1a) this.c.k(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((hs4Var = this.E) == null || hs4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        iu3 iu3Var = this.h;
        if (iu3Var == null || iu3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        iu3 iu3Var = this.h;
        if (iu3Var == null || iu3Var.e() != 1) {
            return;
        }
        hu3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(hs4 hs4Var, qq4 qq4Var) {
        gu3 gu3Var;
        boolean z;
        hs4 hs4Var2;
        hs4 hs4Var3 = this.g;
        if (hs4Var3 == null) {
            z = true;
            gu3Var = null;
        } else {
            gu3Var = hs4Var3.x;
            z = false;
        }
        this.g = hs4Var;
        gu3 gu3Var2 = hs4Var.x;
        ou3 ou3Var = this.d;
        if (ou3Var != null) {
            int o = ou3Var.o(hs4Var);
            gs4 a = hs4Var.a();
            a.W = o;
            hs4Var2 = new hs4(a);
        } else {
            hs4Var2 = hs4Var;
        }
        qq4Var.c = hs4Var2;
        qq4Var.b = this.h;
        if (ou3Var != null) {
            if (z || !Objects.equals(gu3Var, gu3Var2)) {
                iu3 iu3Var = this.h;
                lu3 lu3Var = this.e;
                iu3 c = ou3Var.c(lu3Var, hs4Var);
                this.h = c;
                qq4Var.b = c;
                if (iu3Var != null) {
                    iu3Var.c(lu3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(qq4 qq4Var, nc3 nc3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        gf1 gf1Var = this.b;
        synchronized (this) {
            nc3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    hs4 hs4Var = ((t1a) this.c.k(v)).a;
                    if (z2 || hs4Var != this.g) {
                        D(hs4Var, qq4Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            nc3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                nc3Var.addFlag(TLObject.FLAG_29);
                            }
                            nc3Var.e = this.n[w];
                            gf1Var.a = this.l[w];
                            gf1Var.b = this.k[w];
                            gf1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            nc3Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                nc3Var.setFlags(4);
                nc3Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                hs4 hs4Var2 = this.E;
                if (hs4Var2 == null || (!z2 && hs4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(hs4Var2, qq4Var);
                }
            }
        }
        if (i2 == -4 && !nc3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                r1a r1aVar = this.a;
                gf1 gf1Var2 = this.b;
                if (z4) {
                    r1a.f(r1aVar.e, nc3Var, gf1Var2, r1aVar.c);
                } else {
                    r1aVar.e = r1a.f(r1aVar.e, nc3Var, gf1Var2, r1aVar.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        r1a r1aVar = this.a;
        c01 c01Var = r1aVar.d;
        if (((hk) c01Var.c) != null) {
            v37 v37Var = r1aVar.a;
            synchronized (v37Var) {
                ((af3) v37Var.d).c.z(c01Var);
                c01 c01Var2 = c01Var;
                while (c01Var2 != null) {
                    hk hkVar = (hk) c01Var2.c;
                    hkVar.getClass();
                    v37Var.e0(hkVar);
                    c01Var2 = (c01) c01Var2.d;
                    if (c01Var2 == null || ((hk) c01Var2.c) == null) {
                        c01Var2 = null;
                    }
                }
            }
            c01Var.c = null;
            c01Var.d = null;
        }
        c01 c01Var3 = r1aVar.d;
        int i = r1aVar.b;
        k7f.p(((hk) c01Var3.c) == null);
        c01Var3.a = 0L;
        c01Var3.b = i;
        c01 c01Var4 = r1aVar.d;
        r1aVar.e = c01Var4;
        r1aVar.f = c01Var4;
        r1aVar.g = 0L;
        r1aVar.a.u0();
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
        kq kqVar = this.c;
        SparseArray sparseArray = (SparseArray) kqVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((gy9) kqVar.d).accept(sparseArray.valueAt(i2));
        }
        kqVar.b = -1;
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
        r1a r1aVar = this.a;
        r1aVar.e = r1aVar.d;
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
        v1a v1aVar;
        Throwable th;
        int w;
        long j2;
        v1a v1aVar2;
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
                        v1aVar = this;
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
                        v1aVar2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        v1aVar2 = this;
                        j3 = j;
                        p = v1aVar2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    v1aVar2.t = j3;
                    v1aVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                v1aVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            v1aVar = this;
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
                k7f.f(z);
                this.s += i;
            }
        }
        z = false;
        k7f.f(z);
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
        hs4 hs4Var = this.E;
        if (hs4Var == null || (i3 = hs4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // dcc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, ccc cccVar) {
        int i4;
        if (this.C) {
            hs4 hs4Var = this.D;
            hs4Var.getClass();
            g(hs4Var);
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
                    jqd.f("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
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
                h(j2, i4, (this.a.g - i2) - i3, i2, cccVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, cccVar);
    }

    @Override // dcc
    public final void b(s68 s68Var, int i, int i2) {
        while (i > 0) {
            r1a r1aVar = this.a;
            int c = r1aVar.c(i);
            c01 c01Var = r1aVar.f;
            hk hkVar = (hk) c01Var.c;
            s68Var.k(((int) (r1aVar.g - c01Var.a)) + hkVar.b, c, hkVar.a);
            i -= c;
            long j = r1aVar.g + c;
            r1aVar.g = j;
            c01 c01Var2 = r1aVar.f;
            if (j == c01Var2.b) {
                r1aVar.f = (c01) c01Var2.d;
            }
        }
    }

    @Override // dcc
    public final int c(u93 u93Var, int i, boolean z) {
        r1a r1aVar = this.a;
        int c = r1aVar.c(i);
        c01 c01Var = r1aVar.f;
        hk hkVar = (hk) c01Var.c;
        int read = u93Var.read(hkVar.a, ((int) (r1aVar.g - c01Var.a)) + hkVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = r1aVar.g + read;
        r1aVar.g = j;
        c01 c01Var2 = r1aVar.f;
        if (j == c01Var2.b) {
            r1aVar.f = (c01) c01Var2.d;
        }
        return read;
    }

    @Override // dcc
    public final /* synthetic */ void e(int i, s68 s68Var) {
        j4c.b(this, s68Var, i);
    }

    @Override // dcc
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override // dcc
    public final void g(hs4 hs4Var) {
        hs4 q = q(hs4Var);
        boolean z = false;
        this.C = false;
        this.D = hs4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((t1a) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((t1a) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (tm7.h(str) != 1 && tm7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (tm7.h(str2) != 1 && tm7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        u1a u1aVar = this.f;
        if (u1aVar == null || !z) {
            return;
        }
        u1aVar.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((t1a) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, ccc cccVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            k7f.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = cccVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        hs4 hs4Var = this.E;
        hs4Var.getClass();
        ou3 ou3Var = this.d;
        nu3 e = ou3Var != null ? ou3Var.e(this.e, hs4Var) : nu3.t;
        kq kqVar = this.c;
        int z = z();
        t1a t1aVar = new t1a(hs4Var, e);
        SparseArray sparseArray2 = (SparseArray) kqVar.c;
        if (kqVar.b == -1) {
            k7f.p(sparseArray2.size() == 0);
            kqVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            k7f.f(z >= keyAt);
            if (keyAt == z) {
                ((gy9) kqVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, t1aVar);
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
            ccc[] cccVarArr = new ccc[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, cccVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, cccVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = cccVarArr;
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
        kq kqVar = this.c;
        SparseArray sparseArray = (SparseArray) kqVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((gy9) kqVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = kqVar.b;
            if (i8 > 0) {
                kqVar.b = i8 - 1;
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
        v1a v1aVar;
        long j2;
        r1a r1aVar = this.a;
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
                                    v1aVar = this;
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
                    v1aVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        r1aVar.b(j2);
    }

    public final void l() {
        long j;
        r1a r1aVar = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        r1aVar.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        k7f.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        k7f.f(z >= 0 && z <= this.p - this.s);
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
        kq kqVar = this.c;
        SparseArray sparseArray = (SparseArray) kqVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((gy9) kqVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        kqVar.b = sparseArray.size() > 0 ? Math.min(kqVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        c01 c01Var;
        r1a r1aVar = this.a;
        long n = n(i);
        int i2 = r1aVar.b;
        k7f.f(n <= r1aVar.g);
        r1aVar.g = n;
        if (n != 0) {
            c01 c01Var2 = r1aVar.d;
            if (n != c01Var2.a) {
                while (true) {
                    long j = r1aVar.g;
                    long j2 = c01Var2.b;
                    c01Var = (c01) c01Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        c01Var2 = c01Var;
                    }
                }
                c01Var.getClass();
                if (((hk) c01Var.c) != null) {
                    v37 v37Var = r1aVar.a;
                    synchronized (v37Var) {
                        ((af3) v37Var.d).c.z(c01Var);
                        c01 c01Var3 = c01Var;
                        while (c01Var3 != null) {
                            hk hkVar = (hk) c01Var3.c;
                            hkVar.getClass();
                            v37Var.e0(hkVar);
                            c01Var3 = (c01) c01Var3.d;
                            if (c01Var3 == null || ((hk) c01Var3.c) == null) {
                                c01Var3 = null;
                            }
                        }
                    }
                    c01Var.c = null;
                    c01Var.d = null;
                }
                c01 c01Var4 = new c01(c01Var2.b, i2);
                c01Var2.d = c01Var4;
                if (r1aVar.g == c01Var2.b) {
                    c01Var2 = c01Var4;
                }
                r1aVar.f = c01Var2;
                if (r1aVar.e == c01Var) {
                    r1aVar.e = c01Var4;
                    return;
                }
                return;
            }
        }
        r1aVar.a(r1aVar.d);
        c01 c01Var5 = new c01(r1aVar.g, i2);
        r1aVar.d = c01Var5;
        r1aVar.e = c01Var5;
        r1aVar.f = c01Var5;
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

    public hs4 q(hs4 hs4Var) {
        if (this.I == 0 || hs4Var.y == Long.MAX_VALUE) {
            return hs4Var;
        }
        gs4 a = hs4Var.a();
        a.x = hs4Var.y + this.I;
        return new hs4(a);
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

    public final synchronized hs4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // dcc
    public final void d(long j) {
    }
}
