// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class d1a implements axe {
    public boolean C;
    public dt4 D;
    public dt4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final y0a a;
    public final ev3 d;
    public final bv3 e;
    public c1a f;
    public dt4 g;
    public yu3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final hf1 b = new hf1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public zwe[] o = new zwe[1000];
    public final wq c = new wq(new dm9((byte) 24));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public d1a(bl2 bl2Var, ev3 ev3Var, bv3 bv3Var) {
        this.d = ev3Var;
        this.e = bv3Var;
        this.a = new y0a(bl2Var);
    }

    public final synchronized boolean A(boolean z) {
        dt4 dt4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((b1a) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((dt4Var = this.E) == null || dt4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        yu3 yu3Var = this.h;
        if (yu3Var == null || yu3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        yu3 yu3Var = this.h;
        if (yu3Var == null || yu3Var.e() != 1) {
            return;
        }
        xu3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(dt4 dt4Var, dy3 dy3Var) {
        wu3 wu3Var;
        boolean z;
        dt4 dt4Var2;
        dt4 dt4Var3 = this.g;
        if (dt4Var3 == null) {
            z = true;
            wu3Var = null;
        } else {
            wu3Var = dt4Var3.x;
            z = false;
        }
        this.g = dt4Var;
        wu3 wu3Var2 = dt4Var.x;
        ev3 ev3Var = this.d;
        if (ev3Var != null) {
            int v = ev3Var.v(dt4Var);
            ct4 a = dt4Var.a();
            a.W = v;
            dt4Var2 = new dt4(a);
        } else {
            dt4Var2 = dt4Var;
        }
        dy3Var.c = dt4Var2;
        dy3Var.b = this.h;
        if (ev3Var != null) {
            if (z || !Objects.equals(wu3Var, wu3Var2)) {
                yu3 yu3Var = this.h;
                bv3 bv3Var = this.e;
                yu3 b = ev3Var.b(bv3Var, dt4Var);
                this.h = b;
                dy3Var.b = b;
                if (yu3Var != null) {
                    yu3Var.c(bv3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(dy3 dy3Var, wb3 wb3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        hf1 hf1Var = this.b;
        synchronized (this) {
            wb3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    dt4 dt4Var = ((b1a) this.c.l(v)).a;
                    if (z2 || dt4Var != this.g) {
                        D(dt4Var, dy3Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            wb3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                wb3Var.addFlag(TLObject.FLAG_29);
                            }
                            wb3Var.e = this.n[w];
                            hf1Var.a = this.l[w];
                            hf1Var.b = this.k[w];
                            hf1Var.c = this.o[w];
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
                dt4 dt4Var2 = this.E;
                if (dt4Var2 == null || (!z2 && dt4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(dt4Var2, dy3Var);
                }
            }
        }
        if (i2 == -4 && !wb3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                y0a y0aVar = this.a;
                hf1 hf1Var2 = this.b;
                if (z4) {
                    y0a.f(y0aVar.e, wb3Var, hf1Var2, y0aVar.c);
                } else {
                    y0aVar.e = y0a.f(y0aVar.e, wb3Var, hf1Var2, y0aVar.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        y0a y0aVar = this.a;
        j01 j01Var = y0aVar.d;
        if (((tk) j01Var.c) != null) {
            bl2 bl2Var = y0aVar.a;
            synchronized (bl2Var) {
                ((ve3) bl2Var.d).c.z(j01Var);
                j01 j01Var2 = j01Var;
                while (j01Var2 != null) {
                    tk tkVar = (tk) j01Var2.c;
                    tkVar.getClass();
                    bl2Var.G(tkVar);
                    j01Var2 = (j01) j01Var2.d;
                    if (j01Var2 == null || ((tk) j01Var2.c) == null) {
                        j01Var2 = null;
                    }
                }
            }
            j01Var.c = null;
            j01Var.d = null;
        }
        j01 j01Var3 = y0aVar.d;
        int i = y0aVar.b;
        evh.q(((tk) j01Var3.c) == null);
        j01Var3.a = 0L;
        j01Var3.b = i;
        j01 j01Var4 = y0aVar.d;
        y0aVar.e = j01Var4;
        y0aVar.f = j01Var4;
        y0aVar.g = 0L;
        y0aVar.a.J();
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
        wq wqVar = this.c;
        SparseArray sparseArray = (SparseArray) wqVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((dm9) wqVar.d).accept(sparseArray.valueAt(i2));
        }
        wqVar.b = -1;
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
        y0a y0aVar = this.a;
        y0aVar.e = y0aVar.d;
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
        d1a d1aVar;
        Throwable th;
        int w;
        long j2;
        d1a d1aVar2;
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
                        d1aVar = this;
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
                        d1aVar2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        d1aVar2 = this;
                        j3 = j;
                        p = d1aVar2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    d1aVar2.t = j3;
                    d1aVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                d1aVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            d1aVar = this;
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
                evh.f(z);
                this.s += i;
            }
        }
        z = false;
        evh.f(z);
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
        dt4 dt4Var = this.E;
        if (dt4Var == null || (i3 = dt4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // axe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, zwe zweVar) {
        int i4;
        if (this.C) {
            dt4 dt4Var = this.D;
            dt4Var.getClass();
            g(dt4Var);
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
                    cdg.g("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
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
                h(j2, i4, (this.a.g - i2) - i3, i2, zweVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, zweVar);
    }

    @Override // axe
    public final void b(z68 z68Var, int i, int i2) {
        while (i > 0) {
            y0a y0aVar = this.a;
            int c = y0aVar.c(i);
            j01 j01Var = y0aVar.f;
            tk tkVar = (tk) j01Var.c;
            z68Var.k(((int) (y0aVar.g - j01Var.a)) + tkVar.b, c, tkVar.a);
            i -= c;
            long j = y0aVar.g + c;
            y0aVar.g = j;
            j01 j01Var2 = y0aVar.f;
            if (j == j01Var2.b) {
                y0aVar.f = (j01) j01Var2.d;
            }
        }
    }

    @Override // axe
    public final int c(z83 z83Var, int i, boolean z) {
        y0a y0aVar = this.a;
        int c = y0aVar.c(i);
        j01 j01Var = y0aVar.f;
        tk tkVar = (tk) j01Var.c;
        int read = z83Var.read(tkVar.a, ((int) (y0aVar.g - j01Var.a)) + tkVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = y0aVar.g + read;
        y0aVar.g = j;
        j01 j01Var2 = y0aVar.f;
        if (j == j01Var2.b) {
            y0aVar.f = (j01) j01Var2.d;
        }
        return read;
    }

    @Override // axe
    public final /* synthetic */ void e(int i, z68 z68Var) {
        emb.f(this, z68Var, i);
    }

    @Override // axe
    public final int f(z83 z83Var, int i, boolean z) {
        return c(z83Var, i, z);
    }

    @Override // axe
    public final void g(dt4 dt4Var) {
        dt4 q = q(dt4Var);
        boolean z = false;
        this.C = false;
        this.D = dt4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((b1a) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((b1a) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (sm7.h(str) != 1 && sm7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (sm7.h(str2) != 1 && sm7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        c1a c1aVar = this.f;
        if (c1aVar == null || !z) {
            return;
        }
        c1aVar.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((b1a) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, zwe zweVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            evh.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = zweVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        dt4 dt4Var = this.E;
        dt4Var.getClass();
        ev3 ev3Var = this.d;
        dv3 d = ev3Var != null ? ev3Var.d(this.e, dt4Var) : dv3.t;
        wq wqVar = this.c;
        int z = z();
        b1a b1aVar = new b1a(dt4Var, d);
        SparseArray sparseArray2 = (SparseArray) wqVar.c;
        if (wqVar.b == -1) {
            evh.q(sparseArray2.size() == 0);
            wqVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            evh.f(z >= keyAt);
            if (keyAt == z) {
                ((dm9) wqVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, b1aVar);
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
            zwe[] zweVarArr = new zwe[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, zweVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, zweVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = zweVarArr;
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
        wq wqVar = this.c;
        SparseArray sparseArray = (SparseArray) wqVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((dm9) wqVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = wqVar.b;
            if (i8 > 0) {
                wqVar.b = i8 - 1;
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
        d1a d1aVar;
        long j2;
        y0a y0aVar = this.a;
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
                                    d1aVar = this;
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
                    d1aVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        y0aVar.b(j2);
    }

    public final void l() {
        long j;
        y0a y0aVar = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        y0aVar.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        evh.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        evh.f(z >= 0 && z <= this.p - this.s);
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
        wq wqVar = this.c;
        SparseArray sparseArray = (SparseArray) wqVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((dm9) wqVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        wqVar.b = sparseArray.size() > 0 ? Math.min(wqVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        j01 j01Var;
        y0a y0aVar = this.a;
        long n = n(i);
        int i2 = y0aVar.b;
        evh.f(n <= y0aVar.g);
        y0aVar.g = n;
        if (n != 0) {
            j01 j01Var2 = y0aVar.d;
            if (n != j01Var2.a) {
                while (true) {
                    long j = y0aVar.g;
                    long j2 = j01Var2.b;
                    j01Var = (j01) j01Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        j01Var2 = j01Var;
                    }
                }
                j01Var.getClass();
                if (((tk) j01Var.c) != null) {
                    bl2 bl2Var = y0aVar.a;
                    synchronized (bl2Var) {
                        ((ve3) bl2Var.d).c.z(j01Var);
                        j01 j01Var3 = j01Var;
                        while (j01Var3 != null) {
                            tk tkVar = (tk) j01Var3.c;
                            tkVar.getClass();
                            bl2Var.G(tkVar);
                            j01Var3 = (j01) j01Var3.d;
                            if (j01Var3 == null || ((tk) j01Var3.c) == null) {
                                j01Var3 = null;
                            }
                        }
                    }
                    j01Var.c = null;
                    j01Var.d = null;
                }
                j01 j01Var4 = new j01(j01Var2.b, i2);
                j01Var2.d = j01Var4;
                if (y0aVar.g == j01Var2.b) {
                    j01Var2 = j01Var4;
                }
                y0aVar.f = j01Var2;
                if (y0aVar.e == j01Var) {
                    y0aVar.e = j01Var4;
                    return;
                }
                return;
            }
        }
        y0aVar.a(y0aVar.d);
        j01 j01Var5 = new j01(y0aVar.g, i2);
        y0aVar.d = j01Var5;
        y0aVar.e = j01Var5;
        y0aVar.f = j01Var5;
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

    public dt4 q(dt4 dt4Var) {
        if (this.I == 0 || dt4Var.y == Long.MAX_VALUE) {
            return dt4Var;
        }
        ct4 a = dt4Var.a();
        a.x = dt4Var.y + this.I;
        return new dt4(a);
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

    public final synchronized dt4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // axe
    public final void d(long j) {
    }
}
