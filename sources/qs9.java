// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class qs9 implements p8f {
    public boolean C;
    public wo4 D;
    public wo4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final ls9 a;
    public final fs3 d;
    public final cs3 e;
    public ps9 f;
    public wo4 g;
    public zr3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final ne1 b = new ne1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public o8f[] o = new o8f[1000];
    public final yq c = new yq(new bl9((byte) 23));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public qs9(qg2 qg2Var, fs3 fs3Var, cs3 cs3Var) {
        this.d = fs3Var;
        this.e = cs3Var;
        this.a = new ls9(qg2Var);
    }

    public final synchronized boolean A(boolean z) {
        wo4 wo4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((os9) this.c.u(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((wo4Var = this.E) == null || wo4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        zr3 zr3Var = this.h;
        if (zr3Var == null || zr3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        zr3 zr3Var = this.h;
        if (zr3Var == null || zr3Var.e() != 1) {
            return;
        }
        yr3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(wo4 wo4Var, nf3 nf3Var) {
        xr3 xr3Var;
        boolean z;
        wo4 wo4Var2;
        wo4 wo4Var3 = this.g;
        if (wo4Var3 == null) {
            z = true;
            xr3Var = null;
        } else {
            xr3Var = wo4Var3.x;
            z = false;
        }
        this.g = wo4Var;
        xr3 xr3Var2 = wo4Var.x;
        fs3 fs3Var = this.d;
        if (fs3Var != null) {
            int u = fs3Var.u(wo4Var);
            vo4 a = wo4Var.a();
            a.W = u;
            wo4Var2 = new wo4(a);
        } else {
            wo4Var2 = wo4Var;
        }
        nf3Var.c = wo4Var2;
        nf3Var.b = this.h;
        if (fs3Var != null) {
            if (z || !Objects.equals(xr3Var, xr3Var2)) {
                zr3 zr3Var = this.h;
                cs3 cs3Var = this.e;
                zr3 d = fs3Var.d(cs3Var, wo4Var);
                this.h = d;
                nf3Var.b = d;
                if (zr3Var != null) {
                    zr3Var.c(cs3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(nf3 nf3Var, d93 d93Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        ne1 ne1Var = this.b;
        synchronized (this) {
            d93Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    wo4 wo4Var = ((os9) this.c.u(v)).a;
                    if (z2 || wo4Var != this.g) {
                        D(wo4Var, nf3Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            d93Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                d93Var.addFlag(TLObject.FLAG_29);
                            }
                            d93Var.e = this.n[w];
                            ne1Var.a = this.l[w];
                            ne1Var.b = this.k[w];
                            ne1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            d93Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                d93Var.setFlags(4);
                d93Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                wo4 wo4Var2 = this.E;
                if (wo4Var2 == null || (!z2 && wo4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(wo4Var2, nf3Var);
                }
            }
        }
        if (i2 == -4 && !d93Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                ls9 ls9Var = this.a;
                ne1 ne1Var2 = this.b;
                if (z4) {
                    ls9.f(ls9Var.e, d93Var, ne1Var2, ls9Var.c);
                } else {
                    ls9Var.e = ls9.f(ls9Var.e, d93Var, ne1Var2, ls9Var.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        ls9 ls9Var = this.a;
        tz0 tz0Var = ls9Var.d;
        if (((vk) tz0Var.c) != null) {
            qg2 qg2Var = ls9Var.a;
            synchronized (qg2Var) {
                ((bc3) qg2Var.d).c.z(tz0Var);
                tz0 tz0Var2 = tz0Var;
                while (tz0Var2 != null) {
                    vk vkVar = (vk) tz0Var2.c;
                    vkVar.getClass();
                    qg2Var.H(vkVar);
                    tz0Var2 = (tz0) tz0Var2.d;
                    if (tz0Var2 == null || ((vk) tz0Var2.c) == null) {
                        tz0Var2 = null;
                    }
                }
            }
            tz0Var.c = null;
            tz0Var.d = null;
        }
        tz0 tz0Var3 = ls9Var.d;
        int i = ls9Var.b;
        d7i.q(((vk) tz0Var3.c) == null);
        tz0Var3.a = 0L;
        tz0Var3.b = i;
        tz0 tz0Var4 = ls9Var.d;
        ls9Var.e = tz0Var4;
        ls9Var.f = tz0Var4;
        ls9Var.g = 0L;
        ls9Var.a.N();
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
        yq yqVar = this.c;
        SparseArray sparseArray = (SparseArray) yqVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((bl9) yqVar.d).accept(sparseArray.valueAt(i2));
        }
        yqVar.b = -1;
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
        ls9 ls9Var = this.a;
        ls9Var.e = ls9Var.d;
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
        qs9 qs9Var;
        Throwable th;
        int w;
        long j2;
        qs9 qs9Var2;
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
                        qs9Var = this;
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
                        qs9Var2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        qs9Var2 = this;
                        j3 = j;
                        p = qs9Var2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    qs9Var2.t = j3;
                    qs9Var2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                qs9Var = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            qs9Var = this;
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
                d7i.f(z);
                this.s += i;
            }
        }
        z = false;
        d7i.f(z);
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
        wo4 wo4Var = this.E;
        if (wo4Var == null || (i3 = wo4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // p8f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, o8f o8fVar) {
        int i4;
        if (this.C) {
            wo4 wo4Var = this.D;
            wo4Var.getClass();
            g(wo4Var);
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
                    dog.g("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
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
                h(j2, i4, (this.a.g - i2) - i3, i2, o8fVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, o8fVar);
    }

    @Override // p8f
    public final void b(r18 r18Var, int i, int i2) {
        while (i > 0) {
            ls9 ls9Var = this.a;
            int c = ls9Var.c(i);
            tz0 tz0Var = ls9Var.f;
            vk vkVar = (vk) tz0Var.c;
            r18Var.k(((int) (ls9Var.g - tz0Var.a)) + vkVar.b, c, vkVar.a);
            i -= c;
            long j = ls9Var.g + c;
            ls9Var.g = j;
            tz0 tz0Var2 = ls9Var.f;
            if (j == tz0Var2.b) {
                ls9Var.f = (tz0) tz0Var2.d;
            }
        }
    }

    @Override // p8f
    public final int c(h63 h63Var, int i, boolean z) {
        ls9 ls9Var = this.a;
        int c = ls9Var.c(i);
        tz0 tz0Var = ls9Var.f;
        vk vkVar = (vk) tz0Var.c;
        int read = h63Var.read(vkVar.a, ((int) (ls9Var.g - tz0Var.a)) + vkVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = ls9Var.g + read;
        ls9Var.g = j;
        tz0 tz0Var2 = ls9Var.f;
        if (j == tz0Var2.b) {
            ls9Var.f = (tz0) tz0Var2.d;
        }
        return read;
    }

    @Override // p8f
    public final /* synthetic */ void e(int i, r18 r18Var) {
        dja.d(this, r18Var, i);
    }

    @Override // p8f
    public final int f(h63 h63Var, int i, boolean z) {
        return c(h63Var, i, z);
    }

    @Override // p8f
    public final void g(wo4 wo4Var) {
        wo4 q = q(wo4Var);
        boolean z = false;
        this.C = false;
        this.D = wo4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((os9) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((os9) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (ch7.h(str) != 1 && ch7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (ch7.h(str2) != 1 && ch7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        ps9 ps9Var = this.f;
        if (ps9Var == null || !z) {
            return;
        }
        ps9Var.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((os9) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, o8f o8fVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            d7i.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = o8fVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        wo4 wo4Var = this.E;
        wo4Var.getClass();
        fs3 fs3Var = this.d;
        es3 e = fs3Var != null ? fs3Var.e(this.e, wo4Var) : es3.t;
        yq yqVar = this.c;
        int z = z();
        os9 os9Var = new os9(wo4Var, e);
        SparseArray sparseArray2 = (SparseArray) yqVar.c;
        if (yqVar.b == -1) {
            d7i.q(sparseArray2.size() == 0);
            yqVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            d7i.f(z >= keyAt);
            if (keyAt == z) {
                ((bl9) yqVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, os9Var);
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
            o8f[] o8fVarArr = new o8f[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, o8fVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, o8fVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = o8fVarArr;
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
        yq yqVar = this.c;
        SparseArray sparseArray = (SparseArray) yqVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((bl9) yqVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = yqVar.b;
            if (i8 > 0) {
                yqVar.b = i8 - 1;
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
        qs9 qs9Var;
        long j2;
        ls9 ls9Var = this.a;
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
                                    qs9Var = this;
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
                    qs9Var = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        ls9Var.b(j2);
    }

    public final void l() {
        long j;
        ls9 ls9Var = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        ls9Var.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        d7i.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        d7i.f(z >= 0 && z <= this.p - this.s);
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
        yq yqVar = this.c;
        SparseArray sparseArray = (SparseArray) yqVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((bl9) yqVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        yqVar.b = sparseArray.size() > 0 ? Math.min(yqVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        tz0 tz0Var;
        ls9 ls9Var = this.a;
        long n = n(i);
        int i2 = ls9Var.b;
        d7i.f(n <= ls9Var.g);
        ls9Var.g = n;
        if (n != 0) {
            tz0 tz0Var2 = ls9Var.d;
            if (n != tz0Var2.a) {
                while (true) {
                    long j = ls9Var.g;
                    long j2 = tz0Var2.b;
                    tz0Var = (tz0) tz0Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        tz0Var2 = tz0Var;
                    }
                }
                tz0Var.getClass();
                if (((vk) tz0Var.c) != null) {
                    qg2 qg2Var = ls9Var.a;
                    synchronized (qg2Var) {
                        ((bc3) qg2Var.d).c.z(tz0Var);
                        tz0 tz0Var3 = tz0Var;
                        while (tz0Var3 != null) {
                            vk vkVar = (vk) tz0Var3.c;
                            vkVar.getClass();
                            qg2Var.H(vkVar);
                            tz0Var3 = (tz0) tz0Var3.d;
                            if (tz0Var3 == null || ((vk) tz0Var3.c) == null) {
                                tz0Var3 = null;
                            }
                        }
                    }
                    tz0Var.c = null;
                    tz0Var.d = null;
                }
                tz0 tz0Var4 = new tz0(tz0Var2.b, i2);
                tz0Var2.d = tz0Var4;
                if (ls9Var.g == tz0Var2.b) {
                    tz0Var2 = tz0Var4;
                }
                ls9Var.f = tz0Var2;
                if (ls9Var.e == tz0Var) {
                    ls9Var.e = tz0Var4;
                    return;
                }
                return;
            }
        }
        ls9Var.a(ls9Var.d);
        tz0 tz0Var5 = new tz0(ls9Var.g, i2);
        ls9Var.d = tz0Var5;
        ls9Var.e = tz0Var5;
        ls9Var.f = tz0Var5;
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

    public wo4 q(wo4 wo4Var) {
        if (this.I == 0 || wo4Var.y == Long.MAX_VALUE) {
            return wo4Var;
        }
        vo4 a = wo4Var.a();
        a.x = wo4Var.y + this.I;
        return new wo4(a);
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

    public final synchronized wo4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // p8f
    public final void d(long j) {
    }
}
