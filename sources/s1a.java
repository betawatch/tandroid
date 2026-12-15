// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class s1a implements wbc {
    public boolean C;
    public fs4 D;
    public fs4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final o1a a;
    public final mu3 d;
    public final ju3 e;
    public r1a f;
    public fs4 g;
    public gu3 h;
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
    public vbc[] o = new vbc[1000];
    public final kq c = new kq(new dy9((byte) 19));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public s1a(s37 s37Var, mu3 mu3Var, ju3 ju3Var) {
        this.d = mu3Var;
        this.e = ju3Var;
        this.a = new o1a(s37Var);
    }

    public final synchronized boolean A(boolean z) {
        fs4 fs4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((q1a) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((fs4Var = this.E) == null || fs4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        gu3 gu3Var = this.h;
        if (gu3Var == null || gu3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        gu3 gu3Var = this.h;
        if (gu3Var == null || gu3Var.e() != 1) {
            return;
        }
        fu3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(fs4 fs4Var, oq4 oq4Var) {
        eu3 eu3Var;
        boolean z;
        fs4 fs4Var2;
        fs4 fs4Var3 = this.g;
        if (fs4Var3 == null) {
            z = true;
            eu3Var = null;
        } else {
            eu3Var = fs4Var3.x;
            z = false;
        }
        this.g = fs4Var;
        eu3 eu3Var2 = fs4Var.x;
        mu3 mu3Var = this.d;
        if (mu3Var != null) {
            int o = mu3Var.o(fs4Var);
            es4 a = fs4Var.a();
            a.W = o;
            fs4Var2 = new fs4(a);
        } else {
            fs4Var2 = fs4Var;
        }
        oq4Var.c = fs4Var2;
        oq4Var.b = this.h;
        if (mu3Var != null) {
            if (z || !Objects.equals(eu3Var, eu3Var2)) {
                gu3 gu3Var = this.h;
                ju3 ju3Var = this.e;
                gu3 c = mu3Var.c(ju3Var, fs4Var);
                this.h = c;
                oq4Var.b = c;
                if (gu3Var != null) {
                    gu3Var.c(ju3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(oq4 oq4Var, nc3 nc3Var, int i, boolean z) {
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
                    fs4 fs4Var = ((q1a) this.c.l(v)).a;
                    if (z2 || fs4Var != this.g) {
                        D(fs4Var, oq4Var);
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
                fs4 fs4Var2 = this.E;
                if (fs4Var2 == null || (!z2 && fs4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(fs4Var2, oq4Var);
                }
            }
        }
        if (i2 == -4 && !nc3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                o1a o1aVar = this.a;
                gf1 gf1Var2 = this.b;
                if (z4) {
                    o1a.f(o1aVar.e, nc3Var, gf1Var2, o1aVar.c);
                } else {
                    o1aVar.e = o1a.f(o1aVar.e, nc3Var, gf1Var2, o1aVar.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        o1a o1aVar = this.a;
        c01 c01Var = o1aVar.d;
        if (((hk) c01Var.c) != null) {
            s37 s37Var = o1aVar.a;
            synchronized (s37Var) {
                ((af3) s37Var.d).c.z(c01Var);
                c01 c01Var2 = c01Var;
                while (c01Var2 != null) {
                    hk hkVar = (hk) c01Var2.c;
                    hkVar.getClass();
                    s37Var.e0(hkVar);
                    c01Var2 = (c01) c01Var2.d;
                    if (c01Var2 == null || ((hk) c01Var2.c) == null) {
                        c01Var2 = null;
                    }
                }
            }
            c01Var.c = null;
            c01Var.d = null;
        }
        c01 c01Var3 = o1aVar.d;
        int i = o1aVar.b;
        a7f.p(((hk) c01Var3.c) == null);
        c01Var3.a = 0L;
        c01Var3.b = i;
        c01 c01Var4 = o1aVar.d;
        o1aVar.e = c01Var4;
        o1aVar.f = c01Var4;
        o1aVar.g = 0L;
        o1aVar.a.u0();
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
            ((dy9) kqVar.d).accept(sparseArray.valueAt(i2));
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
        o1a o1aVar = this.a;
        o1aVar.e = o1aVar.d;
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
        s1a s1aVar;
        Throwable th;
        int w;
        long j2;
        s1a s1aVar2;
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
                        s1aVar = this;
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
                        s1aVar2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        s1aVar2 = this;
                        j3 = j;
                        p = s1aVar2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    s1aVar2.t = j3;
                    s1aVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                s1aVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            s1aVar = this;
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
                a7f.f(z);
                this.s += i;
            }
        }
        z = false;
        a7f.f(z);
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
        fs4 fs4Var = this.E;
        if (fs4Var == null || (i3 = fs4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // wbc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, vbc vbcVar) {
        int i4;
        if (this.C) {
            fs4 fs4Var = this.D;
            fs4Var.getClass();
            g(fs4Var);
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
                    zpd.f("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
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
                h(j2, i4, (this.a.g - i2) - i3, i2, vbcVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, vbcVar);
    }

    @Override // wbc
    public final void b(p68 p68Var, int i, int i2) {
        while (i > 0) {
            o1a o1aVar = this.a;
            int c = o1aVar.c(i);
            c01 c01Var = o1aVar.f;
            hk hkVar = (hk) c01Var.c;
            p68Var.k(((int) (o1aVar.g - c01Var.a)) + hkVar.b, c, hkVar.a);
            i -= c;
            long j = o1aVar.g + c;
            o1aVar.g = j;
            c01 c01Var2 = o1aVar.f;
            if (j == c01Var2.b) {
                o1aVar.f = (c01) c01Var2.d;
            }
        }
    }

    @Override // wbc
    public final int c(u93 u93Var, int i, boolean z) {
        o1a o1aVar = this.a;
        int c = o1aVar.c(i);
        c01 c01Var = o1aVar.f;
        hk hkVar = (hk) c01Var.c;
        int read = u93Var.read(hkVar.a, ((int) (o1aVar.g - c01Var.a)) + hkVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = o1aVar.g + read;
        o1aVar.g = j;
        c01 c01Var2 = o1aVar.f;
        if (j == c01Var2.b) {
            o1aVar.f = (c01) c01Var2.d;
        }
        return read;
    }

    @Override // wbc
    public final /* synthetic */ void e(int i, p68 p68Var) {
        c4c.b(this, p68Var, i);
    }

    @Override // wbc
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override // wbc
    public final void g(fs4 fs4Var) {
        fs4 q = q(fs4Var);
        boolean z = false;
        this.C = false;
        this.D = fs4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((q1a) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((q1a) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (qm7.h(str) != 1 && qm7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (qm7.h(str2) != 1 && qm7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        r1a r1aVar = this.f;
        if (r1aVar == null || !z) {
            return;
        }
        r1aVar.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((q1a) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, vbc vbcVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            a7f.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = vbcVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        fs4 fs4Var = this.E;
        fs4Var.getClass();
        mu3 mu3Var = this.d;
        lu3 e = mu3Var != null ? mu3Var.e(this.e, fs4Var) : lu3.t;
        kq kqVar = this.c;
        int z = z();
        q1a q1aVar = new q1a(fs4Var, e);
        SparseArray sparseArray2 = (SparseArray) kqVar.c;
        if (kqVar.b == -1) {
            a7f.p(sparseArray2.size() == 0);
            kqVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            a7f.f(z >= keyAt);
            if (keyAt == z) {
                ((dy9) kqVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, q1aVar);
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
            vbc[] vbcVarArr = new vbc[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, vbcVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, vbcVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = vbcVarArr;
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
            ((dy9) kqVar.d).accept(sparseArray.valueAt(i6));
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
        s1a s1aVar;
        long j2;
        o1a o1aVar = this.a;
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
                                    s1aVar = this;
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
                    s1aVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        o1aVar.b(j2);
    }

    public final void l() {
        long j;
        o1a o1aVar = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        o1aVar.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        a7f.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        a7f.f(z >= 0 && z <= this.p - this.s);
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
            ((dy9) kqVar.d).accept(sparseArray.valueAt(size));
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
        o1a o1aVar = this.a;
        long n = n(i);
        int i2 = o1aVar.b;
        a7f.f(n <= o1aVar.g);
        o1aVar.g = n;
        if (n != 0) {
            c01 c01Var2 = o1aVar.d;
            if (n != c01Var2.a) {
                while (true) {
                    long j = o1aVar.g;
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
                    s37 s37Var = o1aVar.a;
                    synchronized (s37Var) {
                        ((af3) s37Var.d).c.z(c01Var);
                        c01 c01Var3 = c01Var;
                        while (c01Var3 != null) {
                            hk hkVar = (hk) c01Var3.c;
                            hkVar.getClass();
                            s37Var.e0(hkVar);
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
                if (o1aVar.g == c01Var2.b) {
                    c01Var2 = c01Var4;
                }
                o1aVar.f = c01Var2;
                if (o1aVar.e == c01Var) {
                    o1aVar.e = c01Var4;
                    return;
                }
                return;
            }
        }
        o1aVar.a(o1aVar.d);
        c01 c01Var5 = new c01(o1aVar.g, i2);
        o1aVar.d = c01Var5;
        o1aVar.e = c01Var5;
        o1aVar.f = c01Var5;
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

    public fs4 q(fs4 fs4Var) {
        if (this.I == 0 || fs4Var.y == Long.MAX_VALUE) {
            return fs4Var;
        }
        es4 a = fs4Var.a();
        a.x = fs4Var.y + this.I;
        return new fs4(a);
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

    public final synchronized fs4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // wbc
    public final void d(long j) {
    }
}
