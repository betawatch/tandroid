// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class h66 extends k89 {
    public int A;
    public g66 B;
    public final d66 C;
    public final e66 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public f66 p;
    public mr2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public h66(int i, boolean z) {
        this.o = true;
        this.r = false;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = true;
        this.y = -1;
        this.z = true;
        this.A = TLObject.FLAG_31;
        this.B = null;
        d66 d66Var = new d66();
        d66Var.c();
        this.C = d66Var;
        this.D = new e66();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(w89 w89Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        mr2 mr2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || w89Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((l89) J0.getLayoutParams()).a() - ((l89) I0.getLayoutParams()).a()) + 1;
        }
        return Math.min(mr2Var.k(), mr2Var.a(I0) - mr2Var.d(J0));
    }

    public final int B0(w89 w89Var) {
        if (r() != 0) {
            F0();
            mr2 mr2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && w89Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (w89Var.b() - Math.max(((l89) J0.getLayoutParams()).a(), ((l89) I0.getLayoutParams()).a())) - 1) : Math.max(0, Math.min(((l89) J0.getLayoutParams()).a(), ((l89) I0.getLayoutParams()).a()));
                if (z) {
                    return Math.round((max * (Math.abs(mr2Var.a(I0) - mr2Var.d(J0)) / (Math.abs(((l89) J0.getLayoutParams()).a() - ((l89) I0.getLayoutParams()).a()) + 1))) + (mr2Var.j() - mr2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(w89 w89Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        mr2 mr2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || w89Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return w89Var.b();
        }
        return (int) (((mr2Var.a(I0) - mr2Var.d(J0)) / (Math.abs(((l89) J0.getLayoutParams()).a() - ((l89) I0.getLayoutParams()).a()) + 1)) * w89Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < k89.G(q(0))) != this.v ? -1 : 1;
        return !this.o ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public final int E0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i == 17) {
                    if (this.o) {
                        return TLObject.FLAG_31;
                    }
                    return -1;
                }
                if (i == 33) {
                    if (this.o) {
                        return -1;
                    }
                    return TLObject.FLAG_31;
                }
                if (i != 66) {
                    if (i != 130 || !this.o) {
                        return TLObject.FLAG_31;
                    }
                } else if (this.o) {
                    return TLObject.FLAG_31;
                }
            } else if (!this.o && X0()) {
                return -1;
            }
        } else if (this.o || !X0()) {
            return -1;
        }
        return 1;
    }

    public final void F0() {
        if (this.p == null) {
            f66 f66Var = new f66();
            f66Var.a = true;
            f66Var.h = 0;
            f66Var.i = 0;
            f66Var.k = null;
            this.p = f66Var;
        }
    }

    public final int G0(bh2 bh2Var, f66 f66Var, w89 w89Var, boolean z) {
        int i = f66Var.c;
        int i2 = f66Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                f66Var.g = i2 + i;
            }
            b1(bh2Var, f66Var);
        }
        int i3 = f66Var.c + f66Var.h;
        while (true) {
            if ((!f66Var.l && i3 <= 0) || !f66Var.b(w89Var)) {
                break;
            }
            e66 e66Var = this.D;
            e66Var.a = 0;
            e66Var.b = false;
            e66Var.c = false;
            e66Var.d = false;
            Y0(bh2Var, w89Var, f66Var, e66Var);
            if (!e66Var.b) {
                int i4 = f66Var.b;
                int i5 = e66Var.a;
                f66Var.b = (f66Var.f * i5) + i4;
                if (!e66Var.c || f66Var.k != null || !w89Var.g) {
                    f66Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = f66Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    f66Var.g = i7;
                    int i8 = f66Var.c;
                    if (i8 < 0) {
                        f66Var.g = i7 + i8;
                    }
                    b1(bh2Var, f66Var);
                }
                if (z && e66Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - f66Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((l89) O0.getLayoutParams()).a();
    }

    public final View I0(boolean z) {
        return this.v ? O0(0, r(), z, true) : O0(r() - 1, -1, z, true);
    }

    public final View J0(boolean z) {
        return this.v ? O0(r() - 1, -1, z, true) : O0(0, r(), z, true);
    }

    public final int K0() {
        View O0 = O0(0, r(), false, true);
        if (O0 == null) {
            return -1;
        }
        return ((l89) O0.getLayoutParams()).a();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((l89) O0.getLayoutParams()).a();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((l89) O0.getLayoutParams()).a();
    }

    public final View N0(int i, int i2) {
        int i3;
        int i4;
        F0();
        if (i2 <= i && i2 >= i) {
            return q(i);
        }
        if (this.q.d(q(i)) < this.q.j()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return !this.o ? this.c.C(i, i2, i3, i4) : this.d.C(i, i2, i3, i4);
    }

    public final View O0(int i, int i2, boolean z, boolean z2) {
        F0();
        int i3 = jq7.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.C(i, i2, i4, i3) : this.d.C(i, i2, i4, i3);
    }

    public View P0(bh2 bh2Var, w89 w89Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = k89.G(q);
            if (G >= 0 && G < i3) {
                if (((l89) q.getLayoutParams()).a.j()) {
                    if (view2 == null) {
                        view2 = q;
                    }
                } else {
                    if (this.q.d(q) < f && this.q.a(q) >= j) {
                        return q;
                    }
                    if (view == null) {
                        view = q;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    @Override // k89
    public View Q(View view, int i, bh2 bh2Var, w89 w89Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, w89Var);
            f66 f66Var = this.p;
            f66Var.g = TLObject.FLAG_31;
            f66Var.a = false;
            G0(bh2Var, f66Var, w89Var, true);
            boolean z = this.v;
            View N0 = E0 == -1 ? z ? N0(r() - 1, -1) : N0(0, r()) : z ? N0(0, r()) : N0(r() - 1, -1);
            View U0 = E0 == -1 ? U0() : T0();
            if (!U0.hasFocusable()) {
                return N0;
            }
            if (N0 != null) {
                return U0;
            }
        }
        return null;
    }

    public int Q0() {
        return 0;
    }

    public final int R0(int i, bh2 bh2Var, w89 w89Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, bh2Var, w89Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, bh2 bh2Var, w89 w89Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, bh2Var, w89Var);
        int i3 = i + i2;
        if (!z || (j = i3 - this.q.j()) <= 0) {
            return i2;
        }
        this.q.p(-j);
        return i2 - j;
    }

    public final View T0() {
        return q(this.v ? 0 : r() - 1);
    }

    public final View U0() {
        return q(this.v ? r() - 1 : 0);
    }

    public int V0(w89 w89Var) {
        if (w89Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = eqf.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(bh2 bh2Var, w89 w89Var, f66 f66Var, e66 e66Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = f66Var.c(bh2Var);
        if (c == null) {
            e66Var.b = true;
            return;
        }
        l89 l89Var = (l89) c.getLayoutParams();
        List list = f66Var.k;
        boolean z = this.v;
        int i5 = f66Var.f;
        if (list == null) {
            if (z == (i5 == -1)) {
                a(-1, c, false);
            } else {
                a(0, c, false);
            }
        } else {
            if (z == (i5 == -1)) {
                a(-1, c, true);
            } else {
                a(0, c, true);
            }
        }
        O(c);
        e66Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = f66Var.f;
            i3 = f66Var.b;
            int i7 = e66Var.a;
            if (i6 == -1) {
                int i8 = i3 - i7;
                i = i3;
                i3 = i8;
            } else {
                i = i7 + i3;
            }
        } else {
            int E = E();
            int c2 = this.q.c(c) + E;
            int i9 = f66Var.f;
            int i10 = f66Var.b;
            int i11 = e66Var.a;
            if (i9 == -1) {
                int i12 = i10 - i11;
                i4 = i10;
                i3 = E;
                i = c2;
                i2 = i12;
            } else {
                int i13 = i10 + i11;
                i = c2;
                i2 = i10;
                i3 = E;
                i4 = i13;
            }
        }
        k89.N(c, i2, i3, i4, i);
        if (l89Var.a.j() || l89Var.a.m()) {
            e66Var.c = true;
        }
        e66Var.d = c.hasFocusable();
    }

    /* JADX WARN: Code restructure failed: missing block: B:234:0x028f, code lost:
    
        if (r3 < r4) goto L136;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02b0  */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v22 */
    @Override // k89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(bh2 bh2Var, w89 w89Var) {
        View view;
        bh2 bh2Var2;
        View view2;
        View P0;
        h66 h66Var;
        int i;
        int d;
        h66 h66Var2;
        int i2;
        int i3;
        ?? r5;
        List list;
        int i4;
        int i5;
        int R0;
        int i6;
        View m;
        int d2;
        int i7;
        int i8;
        h66 h66Var3 = this;
        w89 w89Var2 = w89Var;
        int i9 = -1;
        if (!(h66Var3.B == null && h66Var3.y == -1) && w89Var2.b() == 0) {
            f0(bh2Var);
            return;
        }
        g66 g66Var = h66Var3.B;
        if (g66Var != null && (i8 = g66Var.a) >= 0) {
            h66Var3.y = i8;
        }
        h66Var3.F0();
        boolean z = false;
        h66Var3.p.a = false;
        h66Var3.e1();
        RecyclerView recyclerView = h66Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) h66Var3.a.d).contains(view)) {
            view = null;
        }
        d66 d66Var = h66Var3.C;
        if (d66Var.e && h66Var3.y == -1 && h66Var3.B == null) {
            if (view != null && (h66Var3.q.d(view) >= h66Var3.q.f() || h66Var3.q.a(view) <= h66Var3.q.j())) {
                d66Var.b(((l89) view.getLayoutParams()).a(), view);
            }
            bh2Var2 = bh2Var;
            h66Var2 = h66Var3;
        } else {
            d66Var.c();
            d66Var.d = h66Var3.v ^ h66Var3.w;
            if (!w89Var2.g && (i = h66Var3.y) != -1) {
                if (i < 0 || i >= w89Var2.b()) {
                    h66Var3.y = -1;
                    h66Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = h66Var3.y;
                    d66Var.b = i10;
                    g66 g66Var2 = h66Var3.B;
                    if (g66Var2 != null && g66Var2.a >= 0) {
                        boolean z2 = g66Var2.c;
                        d66Var.d = z2;
                        mr2 mr2Var = h66Var3.q;
                        if (z2) {
                            d66Var.c = mr2Var.f() - h66Var3.B.b;
                        } else {
                            d66Var.c = mr2Var.j() + h66Var3.B.b;
                        }
                    } else if (h66Var3.A == Integer.MIN_VALUE) {
                        View m2 = h66Var3.m(i10);
                        if (m2 == null) {
                            if (h66Var3.r() > 0) {
                                d66Var.d = (h66Var3.y < k89.G(h66Var3.q(0))) == h66Var3.z;
                            }
                            d66Var.a();
                        } else if (h66Var3.q.b(m2) > h66Var3.q.k()) {
                            d66Var.a();
                        } else {
                            int d3 = h66Var3.q.d(m2) - h66Var3.q.j();
                            mr2 mr2Var2 = h66Var3.q;
                            if (d3 < 0) {
                                d66Var.c = mr2Var2.j();
                                d66Var.d = false;
                            } else if (mr2Var2.f() - h66Var3.q.a(m2) < 0) {
                                d66Var.c = h66Var3.q.f();
                                d66Var.d = true;
                            } else {
                                boolean z3 = d66Var.d;
                                mr2 mr2Var3 = h66Var3.q;
                                if (z3) {
                                    int a = mr2Var3.a(m2);
                                    mr2 mr2Var4 = h66Var3.q;
                                    d = (Integer.MIN_VALUE == mr2Var4.a ? 0 : mr2Var4.k() - mr2Var4.a) + a;
                                } else {
                                    d = mr2Var3.d(m2);
                                }
                                d66Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = h66Var3.z;
                        d66Var.d = z4;
                        mr2 mr2Var5 = h66Var3.q;
                        if (z4) {
                            d66Var.c = mr2Var5.f() - h66Var3.A;
                        } else {
                            d66Var.c = mr2Var5.j() + h66Var3.A;
                        }
                    }
                    bh2Var2 = bh2Var;
                    h66Var = h66Var3;
                    d66Var.e = true;
                    h66Var2 = h66Var;
                }
            }
            if (h66Var3.r() != 0) {
                RecyclerView recyclerView2 = h66Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) h66Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    l89 l89Var = (l89) view2.getLayoutParams();
                    if (!l89Var.a.j() && l89Var.a() >= 0 && l89Var.a() < w89Var2.b()) {
                        d66Var.b(((l89) view2.getLayoutParams()).a(), view2);
                        bh2Var2 = bh2Var;
                        h66Var = h66Var3;
                        d66Var.e = true;
                        h66Var2 = h66Var;
                    }
                }
                if (h66Var3.s == h66Var3.w) {
                    boolean z5 = d66Var.d;
                    boolean z6 = h66Var3.v;
                    if (z5) {
                        P0 = z6 ? h66Var3.P0(bh2Var, w89Var2, 0, h66Var3.r(), w89Var2.b()) : P0(bh2Var, w89Var, r() - 1, -1, w89Var.b());
                        h66Var3 = this;
                        bh2Var2 = bh2Var;
                        w89Var2 = w89Var;
                    } else if (z6) {
                        h66 h66Var4 = this;
                        bh2Var2 = bh2Var;
                        w89Var2 = w89Var;
                        P0 = h66Var4.P0(bh2Var2, w89Var2, r() - 1, -1, w89Var.b());
                        h66Var3 = h66Var4;
                    } else {
                        h66 h66Var5 = this;
                        bh2Var2 = bh2Var;
                        w89Var2 = w89Var;
                        P0 = h66Var5.P0(bh2Var2, w89Var2, 0, r(), w89Var.b());
                        h66Var3 = h66Var5;
                    }
                    if (P0 != null) {
                        int a2 = ((l89) P0.getLayoutParams()).a();
                        boolean z7 = d66Var.d;
                        mr2 mr2Var6 = (mr2) d66Var.f;
                        if (z7) {
                            int a3 = mr2Var6.a(P0);
                            mr2 mr2Var7 = (mr2) d66Var.f;
                            d66Var.c = (Integer.MIN_VALUE == mr2Var7.a ? 0 : mr2Var7.k() - mr2Var7.a) + a3;
                        } else {
                            d66Var.c = mr2Var6.d(P0);
                        }
                        d66Var.b = a2;
                        h66Var = h66Var3;
                        if (!w89Var2.g) {
                            boolean x0 = h66Var3.x0();
                            h66Var = h66Var3;
                            if (x0) {
                                if (h66Var3.q.d(P0) < h66Var3.q.f()) {
                                    int a4 = h66Var3.q.a(P0);
                                    int j = h66Var3.q.j();
                                    h66Var = h66Var3;
                                }
                                boolean z8 = d66Var.d;
                                mr2 mr2Var8 = h66Var3.q;
                                d66Var.c = z8 ? mr2Var8.f() : mr2Var8.j();
                                h66Var = h66Var3;
                            }
                        }
                        d66Var.e = true;
                        h66Var2 = h66Var;
                    }
                    d66Var.a();
                    d66Var.b = !h66Var3.w ? w89Var2.b() - 1 : h66Var3.Q0();
                    h66Var = h66Var3;
                    d66Var.e = true;
                    h66Var2 = h66Var;
                }
            }
            bh2Var2 = bh2Var;
            d66Var.a();
            d66Var.b = !h66Var3.w ? w89Var2.b() - 1 : h66Var3.Q0();
            h66Var = h66Var3;
            d66Var.e = true;
            h66Var2 = h66Var;
        }
        f66 f66Var = h66Var2.p;
        f66Var.f = f66Var.j >= 0 ? 1 : -1;
        int[] iArr = h66Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        h66Var2.y0(w89Var2, iArr);
        int j2 = h66Var2.q.j() + Math.max(0, iArr[0]);
        int g = h66Var2.q.g() + Math.max(0, iArr[1]);
        if (w89Var2.g && (i6 = h66Var2.y) != -1 && h66Var2.A != Integer.MIN_VALUE && (m = h66Var2.m(i6)) != null) {
            boolean z9 = h66Var2.z;
            mr2 mr2Var9 = h66Var2.q;
            if (z9) {
                i7 = mr2Var9.f() - h66Var2.q.a(m);
                d2 = h66Var2.A;
            } else {
                d2 = mr2Var9.d(m) - h66Var2.q.j();
                i7 = h66Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = d66Var.d;
        boolean z11 = h66Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        h66Var2.Z0(bh2Var2, w89Var2, d66Var, i9);
        for (int r = h66Var2.r() - 1; r >= 0; r--) {
            View q = h66Var2.q(r);
            z89 X = RecyclerView.X(q);
            if (X != null && !X.r()) {
                if (!X.h() || X.j() || h66Var2.b.x.b) {
                    h66Var2.q(r);
                    h66Var2.a.A(r);
                    bh2Var2.j(q);
                    h66Var2.b.f.P(X);
                } else {
                    h66Var2.i0(r);
                    bh2Var2.i(X);
                }
            }
        }
        h66Var2.p.l = h66Var2.q.h() == 0 && h66Var2.q.e() == 0;
        h66Var2.p.getClass();
        h66Var2.p.i = 0;
        boolean z12 = d66Var.d;
        int i12 = d66Var.b;
        if (z12) {
            h66Var2.n1(i12, d66Var.c);
            f66 f66Var2 = h66Var2.p;
            f66Var2.h = j2;
            h66Var2.G0(bh2Var2, f66Var2, w89Var2, false);
            f66 f66Var3 = h66Var2.p;
            i3 = f66Var3.b;
            int i13 = f66Var3.d;
            int i14 = f66Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            h66Var2.m1(d66Var.b, d66Var.c);
            f66 f66Var4 = h66Var2.p;
            f66Var4.h = g;
            f66Var4.d += f66Var4.e;
            h66Var2.G0(bh2Var2, f66Var4, w89Var2, false);
            f66 f66Var5 = h66Var2.p;
            i2 = f66Var5.b;
            int i15 = f66Var5.c;
            if (i15 > 0) {
                h66Var2.n1(i13, i3);
                f66 f66Var6 = h66Var2.p;
                f66Var6.h = i15;
                h66Var2.G0(bh2Var2, f66Var6, w89Var2, false);
                i3 = h66Var2.p.b;
            }
        } else {
            h66Var2.m1(i12, d66Var.c);
            f66 f66Var7 = h66Var2.p;
            f66Var7.h = g;
            h66Var2.G0(bh2Var2, f66Var7, w89Var2, false);
            f66 f66Var8 = h66Var2.p;
            i2 = f66Var8.b;
            int i16 = f66Var8.d;
            int i17 = f66Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            h66Var2.n1(d66Var.b, d66Var.c);
            f66 f66Var9 = h66Var2.p;
            f66Var9.h = j2;
            f66Var9.d += f66Var9.e;
            h66Var2.G0(bh2Var2, f66Var9, w89Var2, false);
            f66 f66Var10 = h66Var2.p;
            i3 = f66Var10.b;
            int i18 = f66Var10.c;
            if (i18 > 0) {
                h66Var2.m1(i16, i2);
                f66 f66Var11 = h66Var2.p;
                f66Var11.h = i18;
                h66Var2.G0(bh2Var2, f66Var11, w89Var2, false);
                i2 = h66Var2.p.b;
            }
        }
        if (h66Var2.r() > 0) {
            if (h66Var2.v ^ h66Var2.w) {
                int R02 = h66Var2.R0(i2, bh2Var2, w89Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = h66Var2.S0(i4, bh2Var2, w89Var2, false);
            } else {
                int S0 = h66Var2.S0(i3, bh2Var2, w89Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = h66Var2.R0(i5, bh2Var2, w89Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (w89Var2.k && h66Var2.r() != 0 && !w89Var2.g && h66Var2.x0()) {
            List list2 = (List) bh2Var2.f;
            int size = list2.size();
            int G = k89.G(h66Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                z89 z89Var = (z89) list2.get(i19);
                boolean j3 = z89Var.j();
                View view3 = z89Var.a;
                if (!j3) {
                    boolean z13 = z89Var.c() < G ? true : z;
                    boolean z14 = h66Var2.v;
                    mr2 mr2Var10 = h66Var2.q;
                    if (z13 != z14) {
                        i20 += mr2Var10.b(view3);
                    } else {
                        i21 += mr2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            h66Var2.p.k = list2;
            if (i20 > 0) {
                h66Var2.n1(k89.G(h66Var2.U0()), i3);
                f66 f66Var12 = h66Var2.p;
                f66Var12.h = i20;
                r5 = 0;
                f66Var12.c = 0;
                f66Var12.a(null);
                h66Var2.G0(bh2Var2, h66Var2.p, w89Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                h66Var2.m1(k89.G(h66Var2.T0()), i2);
                f66 f66Var13 = h66Var2.p;
                f66Var13.h = i21;
                f66Var13.c = r5;
                list = null;
                f66Var13.a(null);
                h66Var2.G0(bh2Var2, h66Var2.p, w89Var2, r5);
            } else {
                list = null;
            }
            h66Var2.p.k = list;
        }
        if (w89Var2.g) {
            d66Var.c();
        } else {
            mr2 mr2Var11 = h66Var2.q;
            mr2Var11.a = mr2Var11.k();
        }
        h66Var2.s = h66Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = k89.G(view);
        int G2 = k89.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        mr2 mr2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, mr2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, mr2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, mr2Var.d(view2));
        } else {
            g1(G2, mr2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // k89
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.n(str);
    }

    @Override // k89
    public void b0(w89 w89Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(bh2 bh2Var, f66 f66Var) {
        z89 W;
        z89 W2;
        if (!f66Var.a || f66Var.l) {
            return;
        }
        int i = f66Var.g;
        int i2 = f66Var.i;
        if (f66Var.f != -1) {
            d1(bh2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (W2 = this.b.W(q)) != null && !W2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(bh2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (W = this.b.W(q2)) != null && !W.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                    c1(bh2Var, i4, i5);
                    return;
                }
            }
        }
    }

    public final void c1(bh2 bh2Var, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    h0(i, bh2Var);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, bh2Var);
                }
            }
        }
    }

    @Override // k89
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // k89
    public final g66 d0() {
        g66 g66Var = this.B;
        if (g66Var != null) {
            g66 g66Var2 = new g66();
            g66Var2.a = g66Var.a;
            g66Var2.b = g66Var.b;
            g66Var2.c = g66Var.c;
            return g66Var2;
        }
        g66 g66Var3 = new g66();
        if (r() <= 0) {
            g66Var3.a = -1;
            return g66Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        g66Var3.c = z;
        if (z) {
            View T0 = T0();
            g66Var3.b = this.q.f() - this.q.a(T0);
            g66Var3.a = ((l89) T0.getLayoutParams()).a();
            return g66Var3;
        }
        View U0 = U0();
        g66Var3.a = k89.G(U0);
        g66Var3.b = this.q.d(U0) - this.q.j();
        return g66Var3;
    }

    public void d1(bh2 bh2Var, int i, int i2) {
        z89 W;
        z89 W2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (W = this.b.W(q)) != null && !W.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(bh2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (W2 = this.b.W(q2)) != null && !W2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(bh2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // k89
    public boolean e() {
        return !this.u && this.o;
    }

    public final void e1() {
        if (this.o || !X0()) {
            this.v = this.t;
        } else {
            this.v = !this.t;
        }
    }

    public final int f1(int i, bh2 bh2Var, w89 w89Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, w89Var);
        f66 f66Var = this.p;
        int G0 = G0(bh2Var, f66Var, w89Var, false) + f66Var.g;
        if (G0 < 0) {
            return 0;
        }
        if (abs > G0) {
            i = i2 * G0;
        }
        this.q.p(-i);
        this.p.j = i;
        return i;
    }

    public void g1(int i, int i2) {
        h1(i, i2, this.v);
    }

    @Override // k89
    public int h(w89 w89Var) {
        return B0(w89Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        g66 g66Var = this.B;
        if (g66Var != null) {
            g66Var.a = -1;
        }
        k0();
    }

    @Override // k89
    public int i(w89 w89Var) {
        return C0(w89Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        sx7 sx7Var;
        if (i != 0 && i != 1) {
            ld6.l(dja.j(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                sx7Var = new sx7(this, (byte) 0);
            } else {
                if (i != 1) {
                    ld6.l("invalid orientation");
                    return;
                }
                sx7Var = new sx7(this, (byte) 1);
            }
            this.q = sx7Var;
            this.C.f = sx7Var;
            this.o = i;
            k0();
        }
    }

    @Override // k89
    public int j(w89 w89Var) {
        return A0(w89Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // k89
    public int k(w89 w89Var) {
        return B0(w89Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // k89
    public int l(w89 w89Var) {
        return C0(w89Var);
    }

    @Override // k89
    public int l0(int i, bh2 bh2Var, w89 w89Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, bh2Var, w89Var);
    }

    public final void l1(int i, int i2, boolean z, w89 w89Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(w89Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        f66 f66Var = this.p;
        int i3 = z2 ? max2 : max;
        f66Var.h = i3;
        if (!z2) {
            max = max2;
        }
        f66Var.i = max;
        if (z2) {
            f66Var.h = this.q.g() + i3;
            View T0 = T0();
            f66 f66Var2 = this.p;
            f66Var2.e = this.v ? -1 : 1;
            int G = k89.G(T0);
            f66 f66Var3 = this.p;
            f66Var2.d = G + f66Var3.e;
            f66Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            f66 f66Var4 = this.p;
            f66Var4.h = this.q.j() + f66Var4.h;
            f66 f66Var5 = this.p;
            f66Var5.e = this.v ? 1 : -1;
            int G2 = k89.G(U0);
            f66 f66Var6 = this.p;
            f66Var5.d = G2 + f66Var6.e;
            f66Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        f66 f66Var7 = this.p;
        f66Var7.c = i2;
        if (z) {
            f66Var7.c = i2 - j;
        }
        f66Var7.g = j;
    }

    @Override // k89
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        g66 g66Var = this.B;
        if (g66Var != null) {
            g66Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        f66 f66Var = this.p;
        f66Var.e = this.v ? -1 : 1;
        f66Var.d = i;
        f66Var.f = 1;
        f66Var.b = i2;
        f66Var.g = TLObject.FLAG_31;
    }

    @Override // k89
    public int n0(int i, bh2 bh2Var, w89 w89Var) {
        if (this.o) {
            return f1(i, bh2Var, w89Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        f66 f66Var = this.p;
        f66Var.d = i;
        f66Var.e = this.v ? 1 : -1;
        f66Var.f = -1;
        f66Var.b = i2;
        f66Var.g = TLObject.FLAG_31;
    }

    @Override // k89
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(w89 w89Var, int[] iArr) {
        int i;
        int V0 = V0(w89Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(w89 w89Var, f66 f66Var, ep epVar) {
        int i = f66Var.d;
        if (i < 0 || i >= w89Var.b()) {
            return;
        }
        epVar.b(i, Math.max(0, f66Var.g));
    }

    public h66() {
        this(1, false);
    }

    public void Z0(bh2 bh2Var, w89 w89Var, d66 d66Var, int i) {
    }
}
