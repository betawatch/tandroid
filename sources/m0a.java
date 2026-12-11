// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class m0a implements dac {
    public boolean C;
    public sr4 D;
    public sr4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final i0a a;
    public final yt3 d;
    public final vt3 e;
    public l0a f;
    public sr4 g;
    public st3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final cf1 b = new cf1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public cac[] o = new cac[1000];
    public final jq c = new jq(new xw9((byte) 18));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public m0a(x27 x27Var, yt3 yt3Var, vt3 vt3Var) {
        this.d = yt3Var;
        this.e = vt3Var;
        this.a = new i0a(x27Var);
    }

    public final synchronized boolean A(boolean z) {
        sr4 sr4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((k0a) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((sr4Var = this.E) == null || sr4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        st3 st3Var = this.h;
        if (st3Var == null || st3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        st3 st3Var = this.h;
        if (st3Var == null || st3Var.e() != 1) {
            return;
        }
        rt3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(sr4 sr4Var, bq4 bq4Var) {
        qt3 qt3Var;
        boolean z;
        sr4 sr4Var2;
        sr4 sr4Var3 = this.g;
        if (sr4Var3 == null) {
            z = true;
            qt3Var = null;
        } else {
            qt3Var = sr4Var3.x;
            z = false;
        }
        this.g = sr4Var;
        qt3 qt3Var2 = sr4Var.x;
        yt3 yt3Var = this.d;
        if (yt3Var != null) {
            int x = yt3Var.x(sr4Var);
            rr4 a = sr4Var.a();
            a.W = x;
            sr4Var2 = new sr4(a);
        } else {
            sr4Var2 = sr4Var;
        }
        bq4Var.c = sr4Var2;
        bq4Var.b = this.h;
        if (yt3Var != null) {
            if (z || !Objects.equals(qt3Var, qt3Var2)) {
                st3 st3Var = this.h;
                vt3 vt3Var = this.e;
                st3 c = yt3Var.c(vt3Var, sr4Var);
                this.h = c;
                bq4Var.b = c;
                if (st3Var != null) {
                    st3Var.c(vt3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(bq4 bq4Var, zb3 zb3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        cf1 cf1Var = this.b;
        synchronized (this) {
            zb3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    sr4 sr4Var = ((k0a) this.c.l(v)).a;
                    if (z2 || sr4Var != this.g) {
                        D(sr4Var, bq4Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            zb3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                zb3Var.addFlag(TLObject.FLAG_29);
                            }
                            zb3Var.e = this.n[w];
                            cf1Var.a = this.l[w];
                            cf1Var.b = this.k[w];
                            cf1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            zb3Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                zb3Var.setFlags(4);
                zb3Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                sr4 sr4Var2 = this.E;
                if (sr4Var2 == null || (!z2 && sr4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(sr4Var2, bq4Var);
                }
            }
        }
        if (i2 == -4 && !zb3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                i0a i0aVar = this.a;
                cf1 cf1Var2 = this.b;
                if (z4) {
                    i0a.f(i0aVar.e, zb3Var, cf1Var2, i0aVar.c);
                } else {
                    i0aVar.e = i0a.f(i0aVar.e, zb3Var, cf1Var2, i0aVar.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        i0a i0aVar = this.a;
        c01 c01Var = i0aVar.d;
        if (((gk) c01Var.c) != null) {
            x27 x27Var = i0aVar.a;
            synchronized (x27Var) {
                ((me3) x27Var.d).c.z(c01Var);
                c01 c01Var2 = c01Var;
                while (c01Var2 != null) {
                    gk gkVar = (gk) c01Var2.c;
                    gkVar.getClass();
                    x27Var.f0(gkVar);
                    c01Var2 = (c01) c01Var2.d;
                    if (c01Var2 == null || ((gk) c01Var2.c) == null) {
                        c01Var2 = null;
                    }
                }
            }
            c01Var.c = null;
            c01Var.d = null;
        }
        c01 c01Var3 = i0aVar.d;
        int i = i0aVar.b;
        g5f.p(((gk) c01Var3.c) == null);
        c01Var3.a = 0L;
        c01Var3.b = i;
        c01 c01Var4 = i0aVar.d;
        i0aVar.e = c01Var4;
        i0aVar.f = c01Var4;
        i0aVar.g = 0L;
        i0aVar.a.x0();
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
        jq jqVar = this.c;
        SparseArray sparseArray = (SparseArray) jqVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((xw9) jqVar.d).accept(sparseArray.valueAt(i2));
        }
        jqVar.b = -1;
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
        i0a i0aVar = this.a;
        i0aVar.e = i0aVar.d;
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
        m0a m0aVar;
        Throwable th;
        int w;
        long j2;
        m0a m0aVar2;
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
                        m0aVar = this;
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
                        m0aVar2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        m0aVar2 = this;
                        j3 = j;
                        p = m0aVar2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    m0aVar2.t = j3;
                    m0aVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                m0aVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            m0aVar = this;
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
                g5f.f(z);
                this.s += i;
            }
        }
        z = false;
        g5f.f(z);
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
        sr4 sr4Var = this.E;
        if (sr4Var == null || (i3 = sr4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // dac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, cac cacVar) {
        int i4;
        if (this.C) {
            sr4 sr4Var = this.D;
            sr4Var.getClass();
            g(sr4Var);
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
                    hod.f("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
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
                h(j2, i4, (this.a.g - i2) - i3, i2, cacVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, cacVar);
    }

    @Override // dac
    public final void b(o58 o58Var, int i, int i2) {
        while (i > 0) {
            i0a i0aVar = this.a;
            int c = i0aVar.c(i);
            c01 c01Var = i0aVar.f;
            gk gkVar = (gk) c01Var.c;
            o58Var.k(((int) (i0aVar.g - c01Var.a)) + gkVar.b, c, gkVar.a);
            i -= c;
            long j = i0aVar.g + c;
            i0aVar.g = j;
            c01 c01Var2 = i0aVar.f;
            if (j == c01Var2.b) {
                i0aVar.f = (c01) c01Var2.d;
            }
        }
    }

    @Override // dac
    public final int c(g93 g93Var, int i, boolean z) {
        i0a i0aVar = this.a;
        int c = i0aVar.c(i);
        c01 c01Var = i0aVar.f;
        gk gkVar = (gk) c01Var.c;
        int read = g93Var.read(gkVar.a, ((int) (i0aVar.g - c01Var.a)) + gkVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = i0aVar.g + read;
        i0aVar.g = j;
        c01 c01Var2 = i0aVar.f;
        if (j == c01Var2.b) {
            i0aVar.f = (c01) c01Var2.d;
        }
        return read;
    }

    @Override // dac
    public final /* synthetic */ void e(int i, o58 o58Var) {
        gwb.b(this, o58Var, i);
    }

    @Override // dac
    public final int f(g93 g93Var, int i, boolean z) {
        return c(g93Var, i, z);
    }

    @Override // dac
    public final void g(sr4 sr4Var) {
        sr4 q = q(sr4Var);
        boolean z = false;
        this.C = false;
        this.D = sr4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((k0a) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((k0a) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (tl7.h(str) != 1 && tl7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (tl7.h(str2) != 1 && tl7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        l0a l0aVar = this.f;
        if (l0aVar == null || !z) {
            return;
        }
        l0aVar.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((k0a) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, cac cacVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            g5f.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = cacVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        sr4 sr4Var = this.E;
        sr4Var.getClass();
        yt3 yt3Var = this.d;
        xt3 e = yt3Var != null ? yt3Var.e(this.e, sr4Var) : xt3.t;
        jq jqVar = this.c;
        int z = z();
        k0a k0aVar = new k0a(sr4Var, e);
        SparseArray sparseArray2 = (SparseArray) jqVar.c;
        if (jqVar.b == -1) {
            g5f.p(sparseArray2.size() == 0);
            jqVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            g5f.f(z >= keyAt);
            if (keyAt == z) {
                ((xw9) jqVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, k0aVar);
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
            cac[] cacVarArr = new cac[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, cacVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, cacVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = cacVarArr;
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
        jq jqVar = this.c;
        SparseArray sparseArray = (SparseArray) jqVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((xw9) jqVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = jqVar.b;
            if (i8 > 0) {
                jqVar.b = i8 - 1;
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
        m0a m0aVar;
        long j2;
        i0a i0aVar = this.a;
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
                                    m0aVar = this;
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
                    m0aVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        i0aVar.b(j2);
    }

    public final void l() {
        long j;
        i0a i0aVar = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        i0aVar.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        g5f.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        g5f.f(z >= 0 && z <= this.p - this.s);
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
        jq jqVar = this.c;
        SparseArray sparseArray = (SparseArray) jqVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((xw9) jqVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        jqVar.b = sparseArray.size() > 0 ? Math.min(jqVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        c01 c01Var;
        i0a i0aVar = this.a;
        long n = n(i);
        int i2 = i0aVar.b;
        g5f.f(n <= i0aVar.g);
        i0aVar.g = n;
        if (n != 0) {
            c01 c01Var2 = i0aVar.d;
            if (n != c01Var2.a) {
                while (true) {
                    long j = i0aVar.g;
                    long j2 = c01Var2.b;
                    c01Var = (c01) c01Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        c01Var2 = c01Var;
                    }
                }
                c01Var.getClass();
                if (((gk) c01Var.c) != null) {
                    x27 x27Var = i0aVar.a;
                    synchronized (x27Var) {
                        ((me3) x27Var.d).c.z(c01Var);
                        c01 c01Var3 = c01Var;
                        while (c01Var3 != null) {
                            gk gkVar = (gk) c01Var3.c;
                            gkVar.getClass();
                            x27Var.f0(gkVar);
                            c01Var3 = (c01) c01Var3.d;
                            if (c01Var3 == null || ((gk) c01Var3.c) == null) {
                                c01Var3 = null;
                            }
                        }
                    }
                    c01Var.c = null;
                    c01Var.d = null;
                }
                c01 c01Var4 = new c01(c01Var2.b, i2);
                c01Var2.d = c01Var4;
                if (i0aVar.g == c01Var2.b) {
                    c01Var2 = c01Var4;
                }
                i0aVar.f = c01Var2;
                if (i0aVar.e == c01Var) {
                    i0aVar.e = c01Var4;
                    return;
                }
                return;
            }
        }
        i0aVar.a(i0aVar.d);
        c01 c01Var5 = new c01(i0aVar.g, i2);
        i0aVar.d = c01Var5;
        i0aVar.e = c01Var5;
        i0aVar.f = c01Var5;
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

    public sr4 q(sr4 sr4Var) {
        if (this.I == 0 || sr4Var.y == Long.MAX_VALUE) {
            return sr4Var;
        }
        rr4 a = sr4Var.a();
        a.x = sr4Var.y + this.I;
        return new sr4(a);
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

    public final synchronized sr4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // dac
    public final void d(long j) {
    }
}
