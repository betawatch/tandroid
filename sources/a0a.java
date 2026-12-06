// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class a0a implements p9c {
    public boolean C;
    public or4 D;
    public or4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final wz9 a;
    public final wt3 d;
    public final tt3 e;
    public zz9 f;
    public or4 g;
    public qt3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final xe1 b = new xe1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public o9c[] o = new o9c[1000];
    public final cq c = new cq(new kw9((byte) 18));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public a0a(f27 f27Var, wt3 wt3Var, tt3 tt3Var) {
        this.d = wt3Var;
        this.e = tt3Var;
        this.a = new wz9(f27Var);
    }

    public final synchronized boolean A(boolean z) {
        or4 or4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((yz9) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((or4Var = this.E) == null || or4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        qt3 qt3Var = this.h;
        if (qt3Var == null || qt3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        qt3 qt3Var = this.h;
        if (qt3Var == null || qt3Var.e() != 1) {
            return;
        }
        pt3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(or4 or4Var, xp4 xp4Var) {
        ot3 ot3Var;
        boolean z;
        or4 or4Var2;
        or4 or4Var3 = this.g;
        if (or4Var3 == null) {
            z = true;
            ot3Var = null;
        } else {
            ot3Var = or4Var3.x;
            z = false;
        }
        this.g = or4Var;
        ot3 ot3Var2 = or4Var.x;
        wt3 wt3Var = this.d;
        if (wt3Var != null) {
            int w = wt3Var.w(or4Var);
            nr4 a = or4Var.a();
            a.W = w;
            or4Var2 = new or4(a);
        } else {
            or4Var2 = or4Var;
        }
        xp4Var.c = or4Var2;
        xp4Var.b = this.h;
        if (wt3Var != null) {
            if (z || !Objects.equals(ot3Var, ot3Var2)) {
                qt3 qt3Var = this.h;
                tt3 tt3Var = this.e;
                qt3 c = wt3Var.c(tt3Var, or4Var);
                this.h = c;
                xp4Var.b = c;
                if (qt3Var != null) {
                    qt3Var.c(tt3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(xp4 xp4Var, wb3 wb3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        xe1 xe1Var = this.b;
        synchronized (this) {
            wb3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    or4 or4Var = ((yz9) this.c.l(v)).a;
                    if (z2 || or4Var != this.g) {
                        D(or4Var, xp4Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            wb3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                wb3Var.addFlag(TLObject.FLAG_29);
                            }
                            wb3Var.e = this.n[w];
                            xe1Var.a = this.l[w];
                            xe1Var.b = this.k[w];
                            xe1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            wb3Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                wb3Var.setFlags(4);
                wb3Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                or4 or4Var2 = this.E;
                if (or4Var2 == null || (!z2 && or4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(or4Var2, xp4Var);
                }
            }
        }
        if (i2 == -4 && !wb3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                wz9 wz9Var = this.a;
                xe1 xe1Var2 = this.b;
                if (z4) {
                    wz9.f(wz9Var.e, wb3Var, xe1Var2, wz9Var.c);
                } else {
                    wz9Var.e = wz9.f(wz9Var.e, wb3Var, xe1Var2, wz9Var.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        wz9 wz9Var = this.a;
        xz0 xz0Var = wz9Var.d;
        if (((bk) xz0Var.c) != null) {
            f27 f27Var = wz9Var.a;
            synchronized (f27Var) {
                ((je3) f27Var.d).c.z(xz0Var);
                xz0 xz0Var2 = xz0Var;
                while (xz0Var2 != null) {
                    bk bkVar = (bk) xz0Var2.c;
                    bkVar.getClass();
                    f27Var.g0(bkVar);
                    xz0Var2 = (xz0) xz0Var2.d;
                    if (xz0Var2 == null || ((bk) xz0Var2.c) == null) {
                        xz0Var2 = null;
                    }
                }
            }
            xz0Var.c = null;
            xz0Var.d = null;
        }
        xz0 xz0Var3 = wz9Var.d;
        int i = wz9Var.b;
        u4f.p(((bk) xz0Var3.c) == null);
        xz0Var3.a = 0L;
        xz0Var3.b = i;
        xz0 xz0Var4 = wz9Var.d;
        wz9Var.e = xz0Var4;
        wz9Var.f = xz0Var4;
        wz9Var.g = 0L;
        wz9Var.a.z0();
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
        cq cqVar = this.c;
        SparseArray sparseArray = (SparseArray) cqVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((kw9) cqVar.d).accept(sparseArray.valueAt(i2));
        }
        cqVar.b = -1;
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
        wz9 wz9Var = this.a;
        wz9Var.e = wz9Var.d;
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
        a0a a0aVar;
        Throwable th;
        int w;
        long j2;
        a0a a0aVar2;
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
                        a0aVar = this;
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
                        a0aVar2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        a0aVar2 = this;
                        j3 = j;
                        p = a0aVar2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    a0aVar2.t = j3;
                    a0aVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                a0aVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            a0aVar = this;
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
                u4f.f(z);
                this.s += i;
            }
        }
        z = false;
        u4f.f(z);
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
        or4 or4Var = this.E;
        if (or4Var == null || (i3 = or4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // p9c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, o9c o9cVar) {
        int i4;
        if (this.C) {
            or4 or4Var = this.D;
            or4Var.getClass();
            g(or4Var);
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
                    vnd.f("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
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
                h(j2, i4, (this.a.g - i2) - i3, i2, o9cVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, o9cVar);
    }

    @Override // p9c
    public final void b(r48 r48Var, int i, int i2) {
        while (i > 0) {
            wz9 wz9Var = this.a;
            int c = wz9Var.c(i);
            xz0 xz0Var = wz9Var.f;
            bk bkVar = (bk) xz0Var.c;
            r48Var.k(((int) (wz9Var.g - xz0Var.a)) + bkVar.b, c, bkVar.a);
            i -= c;
            long j = wz9Var.g + c;
            wz9Var.g = j;
            xz0 xz0Var2 = wz9Var.f;
            if (j == xz0Var2.b) {
                wz9Var.f = (xz0) xz0Var2.d;
            }
        }
    }

    @Override // p9c
    public final int c(d93 d93Var, int i, boolean z) {
        wz9 wz9Var = this.a;
        int c = wz9Var.c(i);
        xz0 xz0Var = wz9Var.f;
        bk bkVar = (bk) xz0Var.c;
        int read = d93Var.read(bkVar.a, ((int) (wz9Var.g - xz0Var.a)) + bkVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = wz9Var.g + read;
        wz9Var.g = j;
        xz0 xz0Var2 = wz9Var.f;
        if (j == xz0Var2.b) {
            wz9Var.f = (xz0) xz0Var2.d;
        }
        return read;
    }

    @Override // p9c
    public final /* synthetic */ void e(int i, r48 r48Var) {
        pvb.b(this, r48Var, i);
    }

    @Override // p9c
    public final int f(d93 d93Var, int i, boolean z) {
        return c(d93Var, i, z);
    }

    @Override // p9c
    public final void g(or4 or4Var) {
        or4 q = q(or4Var);
        boolean z = false;
        this.C = false;
        this.D = or4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((yz9) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((yz9) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (al7.h(str) != 1 && al7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (al7.h(str2) != 1 && al7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        zz9 zz9Var = this.f;
        if (zz9Var == null || !z) {
            return;
        }
        zz9Var.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((yz9) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, o9c o9cVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            u4f.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = o9cVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        or4 or4Var = this.E;
        or4Var.getClass();
        wt3 wt3Var = this.d;
        vt3 e = wt3Var != null ? wt3Var.e(this.e, or4Var) : vt3.t;
        cq cqVar = this.c;
        int z = z();
        yz9 yz9Var = new yz9(or4Var, e);
        SparseArray sparseArray2 = (SparseArray) cqVar.c;
        if (cqVar.b == -1) {
            u4f.p(sparseArray2.size() == 0);
            cqVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            u4f.f(z >= keyAt);
            if (keyAt == z) {
                ((kw9) cqVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, yz9Var);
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
            o9c[] o9cVarArr = new o9c[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, o9cVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, o9cVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = o9cVarArr;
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
        cq cqVar = this.c;
        SparseArray sparseArray = (SparseArray) cqVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((kw9) cqVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = cqVar.b;
            if (i8 > 0) {
                cqVar.b = i8 - 1;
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
        a0a a0aVar;
        long j2;
        wz9 wz9Var = this.a;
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
                                    a0aVar = this;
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
                    a0aVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        wz9Var.b(j2);
    }

    public final void l() {
        long j;
        wz9 wz9Var = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        wz9Var.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        u4f.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        u4f.f(z >= 0 && z <= this.p - this.s);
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
        cq cqVar = this.c;
        SparseArray sparseArray = (SparseArray) cqVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((kw9) cqVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        cqVar.b = sparseArray.size() > 0 ? Math.min(cqVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        xz0 xz0Var;
        wz9 wz9Var = this.a;
        long n = n(i);
        int i2 = wz9Var.b;
        u4f.f(n <= wz9Var.g);
        wz9Var.g = n;
        if (n != 0) {
            xz0 xz0Var2 = wz9Var.d;
            if (n != xz0Var2.a) {
                while (true) {
                    long j = wz9Var.g;
                    long j2 = xz0Var2.b;
                    xz0Var = (xz0) xz0Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        xz0Var2 = xz0Var;
                    }
                }
                xz0Var.getClass();
                if (((bk) xz0Var.c) != null) {
                    f27 f27Var = wz9Var.a;
                    synchronized (f27Var) {
                        ((je3) f27Var.d).c.z(xz0Var);
                        xz0 xz0Var3 = xz0Var;
                        while (xz0Var3 != null) {
                            bk bkVar = (bk) xz0Var3.c;
                            bkVar.getClass();
                            f27Var.g0(bkVar);
                            xz0Var3 = (xz0) xz0Var3.d;
                            if (xz0Var3 == null || ((bk) xz0Var3.c) == null) {
                                xz0Var3 = null;
                            }
                        }
                    }
                    xz0Var.c = null;
                    xz0Var.d = null;
                }
                xz0 xz0Var4 = new xz0(xz0Var2.b, i2);
                xz0Var2.d = xz0Var4;
                if (wz9Var.g == xz0Var2.b) {
                    xz0Var2 = xz0Var4;
                }
                wz9Var.f = xz0Var2;
                if (wz9Var.e == xz0Var) {
                    wz9Var.e = xz0Var4;
                    return;
                }
                return;
            }
        }
        wz9Var.a(wz9Var.d);
        xz0 xz0Var5 = new xz0(wz9Var.g, i2);
        wz9Var.d = xz0Var5;
        wz9Var.e = xz0Var5;
        wz9Var.f = xz0Var5;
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

    public or4 q(or4 or4Var) {
        if (this.I == 0 || or4Var.y == Long.MAX_VALUE) {
            return or4Var;
        }
        nr4 a = or4Var.a();
        a.x = or4Var.y + this.I;
        return new or4(a);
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

    public final synchronized or4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // p9c
    public final void d(long j) {
    }
}
