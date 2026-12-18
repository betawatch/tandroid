// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class m9a implements rkc {
    public boolean C;
    public ew4 D;
    public ew4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final h9a a;
    public final dx3 d;
    public final ax3 e;
    public l9a f;
    public ew4 g;
    public xw3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final xf1 b = new xf1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public qkc[] o = new qkc[1000];
    public final lq c = new lq(new xt9((byte) 24));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public m9a(re3 re3Var, dx3 dx3Var, ax3 ax3Var) {
        this.d = dx3Var;
        this.e = ax3Var;
        this.a = new h9a(re3Var);
    }

    public final synchronized boolean A(boolean z) {
        ew4 ew4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((k9a) this.c.m(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((ew4Var = this.E) == null || ew4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        xw3 xw3Var = this.h;
        if (xw3Var == null || xw3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        xw3 xw3Var = this.h;
        if (xw3Var == null || xw3Var.e() != 1) {
            return;
        }
        ww3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(ew4 ew4Var, bb4 bb4Var) {
        vw3 vw3Var;
        boolean z;
        ew4 ew4Var2;
        ew4 ew4Var3 = this.g;
        if (ew4Var3 == null) {
            z = true;
            vw3Var = null;
        } else {
            vw3Var = ew4Var3.x;
            z = false;
        }
        this.g = ew4Var;
        vw3 vw3Var2 = ew4Var.x;
        dx3 dx3Var = this.d;
        if (dx3Var != null) {
            int X0 = dx3Var.X0(ew4Var);
            dw4 a = ew4Var.a();
            a.W = X0;
            ew4Var2 = new ew4(a);
        } else {
            ew4Var2 = ew4Var;
        }
        bb4Var.c = ew4Var2;
        bb4Var.b = this.h;
        if (dx3Var != null) {
            if (z || !Objects.equals(vw3Var, vw3Var2)) {
                xw3 xw3Var = this.h;
                ax3 ax3Var = this.e;
                xw3 f = dx3Var.f(ax3Var, ew4Var);
                this.h = f;
                bb4Var.b = f;
                if (xw3Var != null) {
                    xw3Var.c(ax3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(bb4 bb4Var, xd3 xd3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        xf1 xf1Var = this.b;
        synchronized (this) {
            xd3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    ew4 ew4Var = ((k9a) this.c.m(v)).a;
                    if (z2 || ew4Var != this.g) {
                        D(ew4Var, bb4Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            xd3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                xd3Var.addFlag(TLObject.FLAG_29);
                            }
                            xd3Var.e = this.n[w];
                            xf1Var.a = this.l[w];
                            xf1Var.b = this.k[w];
                            xf1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            xd3Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                xd3Var.setFlags(4);
                xd3Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                ew4 ew4Var2 = this.E;
                if (ew4Var2 == null || (!z2 && ew4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(ew4Var2, bb4Var);
                }
            }
        }
        if (i2 == -4 && !xd3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                h9a h9aVar = this.a;
                xf1 xf1Var2 = this.b;
                if (z4) {
                    h9a.f(h9aVar.e, xd3Var, xf1Var2, h9aVar.c);
                } else {
                    h9aVar.e = h9a.f(h9aVar.e, xd3Var, xf1Var2, h9aVar.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        h9a h9aVar = this.a;
        q01 q01Var = h9aVar.d;
        if (((ik) q01Var.c) != null) {
            re3 re3Var = h9aVar.a;
            synchronized (re3Var) {
                ((ug3) re3Var.d).c.z(q01Var);
                q01 q01Var2 = q01Var;
                while (q01Var2 != null) {
                    ik ikVar = (ik) q01Var2.c;
                    ikVar.getClass();
                    re3Var.B(ikVar);
                    q01Var2 = (q01) q01Var2.d;
                    if (q01Var2 == null || ((ik) q01Var2.c) == null) {
                        q01Var2 = null;
                    }
                }
            }
            q01Var.c = null;
            q01Var.d = null;
        }
        q01 q01Var3 = h9aVar.d;
        int i = h9aVar.b;
        nif.q(((ik) q01Var3.c) == null);
        q01Var3.a = 0L;
        q01Var3.b = i;
        q01 q01Var4 = h9aVar.d;
        h9aVar.e = q01Var4;
        h9aVar.f = q01Var4;
        h9aVar.g = 0L;
        h9aVar.a.D();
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
        lq lqVar = this.c;
        SparseArray sparseArray = (SparseArray) lqVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((xt9) lqVar.d).accept(sparseArray.valueAt(i2));
        }
        lqVar.b = -1;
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
        h9a h9aVar = this.a;
        h9aVar.e = h9aVar.d;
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
        m9a m9aVar;
        Throwable th;
        int w;
        long j2;
        m9a m9aVar2;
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
                        m9aVar = this;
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
                        m9aVar2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        m9aVar2 = this;
                        j3 = j;
                        p = m9aVar2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    m9aVar2.t = j3;
                    m9aVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                m9aVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            m9aVar = this;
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
                nif.f(z);
                this.s += i;
            }
        }
        z = false;
        nif.f(z);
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
        ew4 ew4Var = this.E;
        if (ew4Var == null || (i3 = ew4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // rkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, qkc qkcVar) {
        int i4;
        if (this.C) {
            ew4 ew4Var = this.D;
            ew4Var.getClass();
            g(ew4Var);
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
                    v0e.g("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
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
                h(j2, i4, (this.a.g - i2) - i3, i2, qkcVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, qkcVar);
    }

    @Override // rkc
    public final void b(jd8 jd8Var, int i, int i2) {
        while (i > 0) {
            h9a h9aVar = this.a;
            int c = h9aVar.c(i);
            q01 q01Var = h9aVar.f;
            ik ikVar = (ik) q01Var.c;
            jd8Var.k(((int) (h9aVar.g - q01Var.a)) + ikVar.b, c, ikVar.a);
            i -= c;
            long j = h9aVar.g + c;
            h9aVar.g = j;
            q01 q01Var2 = h9aVar.f;
            if (j == q01Var2.b) {
                h9aVar.f = (q01) q01Var2.d;
            }
        }
    }

    @Override // rkc
    public final int c(ab3 ab3Var, int i, boolean z) {
        h9a h9aVar = this.a;
        int c = h9aVar.c(i);
        q01 q01Var = h9aVar.f;
        ik ikVar = (ik) q01Var.c;
        int read = ab3Var.read(ikVar.a, ((int) (h9aVar.g - q01Var.a)) + ikVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = h9aVar.g + read;
        h9aVar.g = j;
        q01 q01Var2 = h9aVar.f;
        if (j == q01Var2.b) {
            h9aVar.f = (q01) q01Var2.d;
        }
        return read;
    }

    @Override // rkc
    public final /* synthetic */ void e(int i, jd8 jd8Var) {
        cyb.d(this, jd8Var, i);
    }

    @Override // rkc
    public final int f(ab3 ab3Var, int i, boolean z) {
        return c(ab3Var, i, z);
    }

    @Override // rkc
    public final void g(ew4 ew4Var) {
        ew4 q = q(ew4Var);
        boolean z = false;
        this.C = false;
        this.D = ew4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((k9a) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((k9a) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (ns7.h(str) != 1 && ns7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (ns7.h(str2) != 1 && ns7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        l9a l9aVar = this.f;
        if (l9aVar == null || !z) {
            return;
        }
        l9aVar.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((k9a) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, qkc qkcVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            nif.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = qkcVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        ew4 ew4Var = this.E;
        ew4Var.getClass();
        dx3 dx3Var = this.d;
        cx3 g = dx3Var != null ? dx3Var.g(this.e, ew4Var) : cx3.t;
        lq lqVar = this.c;
        int z = z();
        k9a k9aVar = new k9a(ew4Var, g);
        SparseArray sparseArray2 = (SparseArray) lqVar.c;
        if (lqVar.b == -1) {
            nif.q(sparseArray2.size() == 0);
            lqVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            nif.f(z >= keyAt);
            if (keyAt == z) {
                ((xt9) lqVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, k9aVar);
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
            qkc[] qkcVarArr = new qkc[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, qkcVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, qkcVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = qkcVarArr;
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
        lq lqVar = this.c;
        SparseArray sparseArray = (SparseArray) lqVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((xt9) lqVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = lqVar.b;
            if (i8 > 0) {
                lqVar.b = i8 - 1;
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
        m9a m9aVar;
        long j2;
        h9a h9aVar = this.a;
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
                                    m9aVar = this;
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
                    m9aVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        h9aVar.b(j2);
    }

    public final void l() {
        long j;
        h9a h9aVar = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        h9aVar.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        nif.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        nif.f(z >= 0 && z <= this.p - this.s);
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
        lq lqVar = this.c;
        SparseArray sparseArray = (SparseArray) lqVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((xt9) lqVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        lqVar.b = sparseArray.size() > 0 ? Math.min(lqVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        q01 q01Var;
        h9a h9aVar = this.a;
        long n = n(i);
        int i2 = h9aVar.b;
        nif.f(n <= h9aVar.g);
        h9aVar.g = n;
        if (n != 0) {
            q01 q01Var2 = h9aVar.d;
            if (n != q01Var2.a) {
                while (true) {
                    long j = h9aVar.g;
                    long j2 = q01Var2.b;
                    q01Var = (q01) q01Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        q01Var2 = q01Var;
                    }
                }
                q01Var.getClass();
                if (((ik) q01Var.c) != null) {
                    re3 re3Var = h9aVar.a;
                    synchronized (re3Var) {
                        ((ug3) re3Var.d).c.z(q01Var);
                        q01 q01Var3 = q01Var;
                        while (q01Var3 != null) {
                            ik ikVar = (ik) q01Var3.c;
                            ikVar.getClass();
                            re3Var.B(ikVar);
                            q01Var3 = (q01) q01Var3.d;
                            if (q01Var3 == null || ((ik) q01Var3.c) == null) {
                                q01Var3 = null;
                            }
                        }
                    }
                    q01Var.c = null;
                    q01Var.d = null;
                }
                q01 q01Var4 = new q01(q01Var2.b, i2);
                q01Var2.d = q01Var4;
                if (h9aVar.g == q01Var2.b) {
                    q01Var2 = q01Var4;
                }
                h9aVar.f = q01Var2;
                if (h9aVar.e == q01Var) {
                    h9aVar.e = q01Var4;
                    return;
                }
                return;
            }
        }
        h9aVar.a(h9aVar.d);
        q01 q01Var5 = new q01(h9aVar.g, i2);
        h9aVar.d = q01Var5;
        h9aVar.e = q01Var5;
        h9aVar.f = q01Var5;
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

    public ew4 q(ew4 ew4Var) {
        if (this.I == 0 || ew4Var.y == Long.MAX_VALUE) {
            return ew4Var;
        }
        dw4 a = ew4Var.a();
        a.x = ew4Var.y + this.I;
        return new ew4(a);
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

    public final synchronized ew4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // rkc
    public final void d(long j) {
    }
}
