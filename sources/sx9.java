// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class sx9 implements c7c {
    public boolean C;
    public jq4 D;
    public jq4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final ox9 a;
    public final ws3 d;
    public final ts3 e;
    public rx9 f;
    public jq4 g;
    public qs3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final ge1 b = new ge1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public b7c[] o = new b7c[1000];
    public final jp c = new jp(new ew9((byte) 15));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public sx9(u07 u07Var, ws3 ws3Var, ts3 ts3Var) {
        this.d = ws3Var;
        this.e = ts3Var;
        this.a = new ox9(u07Var);
    }

    public final synchronized boolean A(boolean z) {
        jq4 jq4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((qx9) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((jq4Var = this.E) == null || jq4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        qs3 qs3Var = this.h;
        if (qs3Var == null || qs3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        qs3 qs3Var = this.h;
        if (qs3Var == null || qs3Var.e() != 1) {
            return;
        }
        ps3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(jq4 jq4Var, jl4 jl4Var) {
        os3 os3Var;
        boolean z;
        jq4 jq4Var2;
        jq4 jq4Var3 = this.g;
        if (jq4Var3 == null) {
            z = true;
            os3Var = null;
        } else {
            os3Var = jq4Var3.x;
            z = false;
        }
        this.g = jq4Var;
        os3 os3Var2 = jq4Var.x;
        ws3 ws3Var = this.d;
        if (ws3Var != null) {
            int x = ws3Var.x(jq4Var);
            iq4 a = jq4Var.a();
            a.W = x;
            jq4Var2 = new jq4(a);
        } else {
            jq4Var2 = jq4Var;
        }
        jl4Var.c = jq4Var2;
        jl4Var.b = this.h;
        if (ws3Var != null) {
            if (z || !Objects.equals(os3Var, os3Var2)) {
                qs3 qs3Var = this.h;
                ts3 ts3Var = this.e;
                qs3 c = ws3Var.c(ts3Var, jq4Var);
                this.h = c;
                jl4Var.b = c;
                if (qs3Var != null) {
                    qs3Var.c(ts3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(jl4 jl4Var, ya3 ya3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        ge1 ge1Var = this.b;
        synchronized (this) {
            ya3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    jq4 jq4Var = ((qx9) this.c.l(v)).a;
                    if (z2 || jq4Var != this.g) {
                        D(jq4Var, jl4Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            ya3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                ya3Var.addFlag(TLObject.FLAG_29);
                            }
                            ya3Var.e = this.n[w];
                            ge1Var.a = this.l[w];
                            ge1Var.b = this.k[w];
                            ge1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            ya3Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                ya3Var.setFlags(4);
                ya3Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                jq4 jq4Var2 = this.E;
                if (jq4Var2 == null || (!z2 && jq4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(jq4Var2, jl4Var);
                }
            }
        }
        if (i2 == -4 && !ya3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                ox9 ox9Var = this.a;
                ge1 ge1Var2 = this.b;
                if (z4) {
                    ox9.f(ox9Var.e, ya3Var, ge1Var2, ox9Var.c);
                } else {
                    ox9Var.e = ox9.f(ox9Var.e, ya3Var, ge1Var2, ox9Var.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        ox9 ox9Var = this.a;
        fz0 fz0Var = ox9Var.d;
        if (((mj) fz0Var.c) != null) {
            u07 u07Var = ox9Var.a;
            synchronized (u07Var) {
                ((kd3) u07Var.d).c.z(fz0Var);
                fz0 fz0Var2 = fz0Var;
                while (fz0Var2 != null) {
                    mj mjVar = (mj) fz0Var2.c;
                    mjVar.getClass();
                    u07Var.h0(mjVar);
                    fz0Var2 = (fz0) fz0Var2.d;
                    if (fz0Var2 == null || ((mj) fz0Var2.c) == null) {
                        fz0Var2 = null;
                    }
                }
            }
            fz0Var.c = null;
            fz0Var.d = null;
        }
        fz0 fz0Var3 = ox9Var.d;
        int i = ox9Var.b;
        y1f.p(((mj) fz0Var3.c) == null);
        fz0Var3.a = 0L;
        fz0Var3.b = i;
        fz0 fz0Var4 = ox9Var.d;
        ox9Var.e = fz0Var4;
        ox9Var.f = fz0Var4;
        ox9Var.g = 0L;
        ox9Var.a.A0();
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
        jp jpVar = this.c;
        SparseArray sparseArray = (SparseArray) jpVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((ew9) jpVar.d).accept(sparseArray.valueAt(i2));
        }
        jpVar.b = -1;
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
        ox9 ox9Var = this.a;
        ox9Var.e = ox9Var.d;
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
        sx9 sx9Var;
        Throwable th;
        int w;
        long j2;
        sx9 sx9Var2;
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
                        sx9Var = this;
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
                        sx9Var2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        sx9Var2 = this;
                        j3 = j;
                        p = sx9Var2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    sx9Var2.t = j3;
                    sx9Var2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                sx9Var = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            sx9Var = this;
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
                y1f.f(z);
                this.s += i;
            }
        }
        z = false;
        y1f.f(z);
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
        jq4 jq4Var = this.E;
        if (jq4Var == null || (i3 = jq4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // c7c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, b7c b7cVar) {
        int i4;
        if (this.C) {
            jq4 jq4Var = this.D;
            jq4Var.getClass();
            g(jq4Var);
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
                    bld.f("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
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
                h(j2, i4, (this.a.g - i2) - i3, i2, b7cVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, b7cVar);
    }

    @Override // c7c
    public final void b(n28 n28Var, int i, int i2) {
        while (i > 0) {
            ox9 ox9Var = this.a;
            int c = ox9Var.c(i);
            fz0 fz0Var = ox9Var.f;
            mj mjVar = (mj) fz0Var.c;
            n28Var.k(((int) (ox9Var.g - fz0Var.a)) + mjVar.b, c, mjVar.a);
            i -= c;
            long j = ox9Var.g + c;
            ox9Var.g = j;
            fz0 fz0Var2 = ox9Var.f;
            if (j == fz0Var2.b) {
                ox9Var.f = (fz0) fz0Var2.d;
            }
        }
    }

    @Override // c7c
    public final int c(f83 f83Var, int i, boolean z) {
        ox9 ox9Var = this.a;
        int c = ox9Var.c(i);
        fz0 fz0Var = ox9Var.f;
        mj mjVar = (mj) fz0Var.c;
        int read = f83Var.read(mjVar.a, ((int) (ox9Var.g - fz0Var.a)) + mjVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = ox9Var.g + read;
        ox9Var.g = j;
        fz0 fz0Var2 = ox9Var.f;
        if (j == fz0Var2.b) {
            ox9Var.f = (fz0) fz0Var2.d;
        }
        return read;
    }

    @Override // c7c
    public final /* synthetic */ void e(int i, n28 n28Var) {
        psb.b(this, n28Var, i);
    }

    @Override // c7c
    public final int f(f83 f83Var, int i, boolean z) {
        return c(f83Var, i, z);
    }

    @Override // c7c
    public final void g(jq4 jq4Var) {
        jq4 q = q(jq4Var);
        boolean z = false;
        this.C = false;
        this.D = jq4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((qx9) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((qx9) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (pj7.h(str) != 1 && pj7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (pj7.h(str2) != 1 && pj7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        rx9 rx9Var = this.f;
        if (rx9Var == null || !z) {
            return;
        }
        rx9Var.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((qx9) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, b7c b7cVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            y1f.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = b7cVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        jq4 jq4Var = this.E;
        jq4Var.getClass();
        ws3 ws3Var = this.d;
        vs3 f = ws3Var != null ? ws3Var.f(this.e, jq4Var) : vs3.t;
        jp jpVar = this.c;
        int z = z();
        qx9 qx9Var = new qx9(jq4Var, f);
        SparseArray sparseArray2 = (SparseArray) jpVar.c;
        if (jpVar.b == -1) {
            y1f.p(sparseArray2.size() == 0);
            jpVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            y1f.f(z >= keyAt);
            if (keyAt == z) {
                ((ew9) jpVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, qx9Var);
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
            b7c[] b7cVarArr = new b7c[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, b7cVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, b7cVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = b7cVarArr;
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
        jp jpVar = this.c;
        SparseArray sparseArray = (SparseArray) jpVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((ew9) jpVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = jpVar.b;
            if (i8 > 0) {
                jpVar.b = i8 - 1;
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
        sx9 sx9Var;
        long j2;
        ox9 ox9Var = this.a;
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
                                    sx9Var = this;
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
                    sx9Var = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        ox9Var.b(j2);
    }

    public final void l() {
        long j;
        ox9 ox9Var = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        ox9Var.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        y1f.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        y1f.f(z >= 0 && z <= this.p - this.s);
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
        jp jpVar = this.c;
        SparseArray sparseArray = (SparseArray) jpVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((ew9) jpVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        jpVar.b = sparseArray.size() > 0 ? Math.min(jpVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        fz0 fz0Var;
        ox9 ox9Var = this.a;
        long n = n(i);
        int i2 = ox9Var.b;
        y1f.f(n <= ox9Var.g);
        ox9Var.g = n;
        if (n != 0) {
            fz0 fz0Var2 = ox9Var.d;
            if (n != fz0Var2.a) {
                while (true) {
                    long j = ox9Var.g;
                    long j2 = fz0Var2.b;
                    fz0Var = (fz0) fz0Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        fz0Var2 = fz0Var;
                    }
                }
                fz0Var.getClass();
                if (((mj) fz0Var.c) != null) {
                    u07 u07Var = ox9Var.a;
                    synchronized (u07Var) {
                        ((kd3) u07Var.d).c.z(fz0Var);
                        fz0 fz0Var3 = fz0Var;
                        while (fz0Var3 != null) {
                            mj mjVar = (mj) fz0Var3.c;
                            mjVar.getClass();
                            u07Var.h0(mjVar);
                            fz0Var3 = (fz0) fz0Var3.d;
                            if (fz0Var3 == null || ((mj) fz0Var3.c) == null) {
                                fz0Var3 = null;
                            }
                        }
                    }
                    fz0Var.c = null;
                    fz0Var.d = null;
                }
                fz0 fz0Var4 = new fz0(fz0Var2.b, i2);
                fz0Var2.d = fz0Var4;
                if (ox9Var.g == fz0Var2.b) {
                    fz0Var2 = fz0Var4;
                }
                ox9Var.f = fz0Var2;
                if (ox9Var.e == fz0Var) {
                    ox9Var.e = fz0Var4;
                    return;
                }
                return;
            }
        }
        ox9Var.a(ox9Var.d);
        fz0 fz0Var5 = new fz0(ox9Var.g, i2);
        ox9Var.d = fz0Var5;
        ox9Var.e = fz0Var5;
        ox9Var.f = fz0Var5;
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

    public jq4 q(jq4 jq4Var) {
        if (this.I == 0 || jq4Var.y == Long.MAX_VALUE) {
            return jq4Var;
        }
        iq4 a = jq4Var.a();
        a.x = jq4Var.y + this.I;
        return new jq4(a);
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

    public final synchronized jq4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // c7c
    public final void d(long j) {
    }
}
