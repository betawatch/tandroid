// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class a86 extends kc9 {
    public int A;
    public z76 B;
    public final w76 C;
    public final x76 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public y76 p;
    public ys2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public a86(int i, boolean z) {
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
        w76 w76Var = new w76();
        w76Var.c();
        this.C = w76Var;
        this.D = new x76();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(wc9 wc9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        ys2 ys2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || wc9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((lc9) J0.getLayoutParams()).b() - ((lc9) I0.getLayoutParams()).b()) + 1;
        }
        return Math.min(ys2Var.k(), ys2Var.a(I0) - ys2Var.d(J0));
    }

    public final int B0(wc9 wc9Var) {
        if (r() != 0) {
            F0();
            ys2 ys2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && wc9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (wc9Var.b() - Math.max(((lc9) J0.getLayoutParams()).b(), ((lc9) I0.getLayoutParams()).b())) - 1) : Math.max(0, Math.min(((lc9) J0.getLayoutParams()).b(), ((lc9) I0.getLayoutParams()).b()));
                if (z) {
                    return Math.round((max * (Math.abs(ys2Var.a(I0) - ys2Var.d(J0)) / (Math.abs(((lc9) J0.getLayoutParams()).b() - ((lc9) I0.getLayoutParams()).b()) + 1))) + (ys2Var.j() - ys2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(wc9 wc9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        ys2 ys2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || wc9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return wc9Var.b();
        }
        return (int) (((ys2Var.a(I0) - ys2Var.d(J0)) / (Math.abs(((lc9) J0.getLayoutParams()).b() - ((lc9) I0.getLayoutParams()).b()) + 1)) * wc9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < kc9.G(q(0))) != this.v ? -1 : 1;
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
            y76 y76Var = new y76();
            y76Var.a = true;
            y76Var.h = 0;
            y76Var.i = 0;
            y76Var.k = null;
            this.p = y76Var;
        }
    }

    public final int G0(qi2 qi2Var, y76 y76Var, wc9 wc9Var, boolean z) {
        int i = y76Var.c;
        int i2 = y76Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                y76Var.g = i2 + i;
            }
            b1(qi2Var, y76Var);
        }
        int i3 = y76Var.c + y76Var.h;
        while (true) {
            if ((!y76Var.l && i3 <= 0) || !y76Var.b(wc9Var)) {
                break;
            }
            x76 x76Var = this.D;
            x76Var.a = 0;
            x76Var.b = false;
            x76Var.c = false;
            x76Var.d = false;
            Y0(qi2Var, wc9Var, y76Var, x76Var);
            if (!x76Var.b) {
                int i4 = y76Var.b;
                int i5 = x76Var.a;
                y76Var.b = (y76Var.f * i5) + i4;
                if (!x76Var.c || y76Var.k != null || !wc9Var.g) {
                    y76Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = y76Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    y76Var.g = i7;
                    int i8 = y76Var.c;
                    if (i8 < 0) {
                        y76Var.g = i7 + i8;
                    }
                    b1(qi2Var, y76Var);
                }
                if (z && x76Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - y76Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((lc9) O0.getLayoutParams()).b();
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
        return ((lc9) O0.getLayoutParams()).b();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((lc9) O0.getLayoutParams()).b();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((lc9) O0.getLayoutParams()).b();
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
        return !this.o ? this.c.f(i, i2, i3, i4) : this.d.f(i, i2, i3, i4);
    }

    public final View O0(int i, int i2, boolean z, boolean z2) {
        F0();
        int i3 = or7.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.f(i, i2, i4, i3) : this.d.f(i, i2, i4, i3);
    }

    public View P0(qi2 qi2Var, wc9 wc9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = kc9.G(q);
            if (G >= 0 && G < i3) {
                if (((lc9) q.getLayoutParams()).a.j()) {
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

    @Override // kc9
    public View Q(View view, int i, qi2 qi2Var, wc9 wc9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, wc9Var);
            y76 y76Var = this.p;
            y76Var.g = TLObject.FLAG_31;
            y76Var.a = false;
            G0(qi2Var, y76Var, wc9Var, true);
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

    public final int R0(int i, qi2 qi2Var, wc9 wc9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, qi2Var, wc9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, qi2 qi2Var, wc9 wc9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, qi2Var, wc9Var);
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

    public int V0(wc9 wc9Var) {
        if (wc9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = pmc.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(qi2 qi2Var, wc9 wc9Var, y76 y76Var, x76 x76Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = y76Var.c(qi2Var);
        if (c == null) {
            x76Var.b = true;
            return;
        }
        lc9 lc9Var = (lc9) c.getLayoutParams();
        List list = y76Var.k;
        boolean z = this.v;
        int i5 = y76Var.f;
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
        x76Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = y76Var.f;
            i3 = y76Var.b;
            int i7 = x76Var.a;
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
            int i9 = y76Var.f;
            int i10 = y76Var.b;
            int i11 = x76Var.a;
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
        kc9.N(c, i2, i3, i4, i);
        if (lc9Var.a.j() || lc9Var.a.m()) {
            x76Var.c = true;
        }
        x76Var.d = c.hasFocusable();
    }

    /* JADX WARN: Code restructure failed: missing block: B:234:0x028b, code lost:
    
        if (r3 < r4) goto L136;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02ac  */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v22 */
    @Override // kc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(qi2 qi2Var, wc9 wc9Var) {
        View view;
        qi2 qi2Var2;
        View view2;
        View P0;
        a86 a86Var;
        int i;
        int d;
        a86 a86Var2;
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
        a86 a86Var3 = this;
        wc9 wc9Var2 = wc9Var;
        int i9 = -1;
        if (!(a86Var3.B == null && a86Var3.y == -1) && wc9Var2.b() == 0) {
            f0(qi2Var);
            return;
        }
        z76 z76Var = a86Var3.B;
        if (z76Var != null && (i8 = z76Var.a) >= 0) {
            a86Var3.y = i8;
        }
        a86Var3.F0();
        boolean z = false;
        a86Var3.p.a = false;
        a86Var3.e1();
        RecyclerView recyclerView = a86Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) a86Var3.a.d).contains(view)) {
            view = null;
        }
        w76 w76Var = a86Var3.C;
        if (w76Var.e && a86Var3.y == -1 && a86Var3.B == null) {
            if (view != null && (a86Var3.q.d(view) >= a86Var3.q.f() || a86Var3.q.a(view) <= a86Var3.q.j())) {
                w76Var.b(((lc9) view.getLayoutParams()).b(), view);
            }
            qi2Var2 = qi2Var;
            a86Var2 = a86Var3;
        } else {
            w76Var.c();
            w76Var.d = a86Var3.v ^ a86Var3.w;
            if (!wc9Var2.g && (i = a86Var3.y) != -1) {
                if (i < 0 || i >= wc9Var2.b()) {
                    a86Var3.y = -1;
                    a86Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = a86Var3.y;
                    w76Var.b = i10;
                    z76 z76Var2 = a86Var3.B;
                    if (z76Var2 != null && z76Var2.a >= 0) {
                        boolean z2 = z76Var2.c;
                        w76Var.d = z2;
                        ys2 ys2Var = a86Var3.q;
                        if (z2) {
                            w76Var.c = ys2Var.f() - a86Var3.B.b;
                        } else {
                            w76Var.c = ys2Var.j() + a86Var3.B.b;
                        }
                    } else if (a86Var3.A == Integer.MIN_VALUE) {
                        View m2 = a86Var3.m(i10);
                        if (m2 == null) {
                            if (a86Var3.r() > 0) {
                                w76Var.d = (a86Var3.y < kc9.G(a86Var3.q(0))) == a86Var3.z;
                            }
                            w76Var.a();
                        } else if (a86Var3.q.b(m2) > a86Var3.q.k()) {
                            w76Var.a();
                        } else {
                            int d3 = a86Var3.q.d(m2) - a86Var3.q.j();
                            ys2 ys2Var2 = a86Var3.q;
                            if (d3 < 0) {
                                w76Var.c = ys2Var2.j();
                                w76Var.d = false;
                            } else if (ys2Var2.f() - a86Var3.q.a(m2) < 0) {
                                w76Var.c = a86Var3.q.f();
                                w76Var.d = true;
                            } else {
                                boolean z3 = w76Var.d;
                                ys2 ys2Var3 = a86Var3.q;
                                if (z3) {
                                    int a = ys2Var3.a(m2);
                                    ys2 ys2Var4 = a86Var3.q;
                                    d = (Integer.MIN_VALUE == ys2Var4.a ? 0 : ys2Var4.k() - ys2Var4.a) + a;
                                } else {
                                    d = ys2Var3.d(m2);
                                }
                                w76Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = a86Var3.z;
                        w76Var.d = z4;
                        ys2 ys2Var5 = a86Var3.q;
                        if (z4) {
                            w76Var.c = ys2Var5.f() - a86Var3.A;
                        } else {
                            w76Var.c = ys2Var5.j() + a86Var3.A;
                        }
                    }
                    qi2Var2 = qi2Var;
                    a86Var = a86Var3;
                    w76Var.e = true;
                    a86Var2 = a86Var;
                }
            }
            if (a86Var3.r() != 0) {
                RecyclerView recyclerView2 = a86Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) a86Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    lc9 lc9Var = (lc9) view2.getLayoutParams();
                    if (!lc9Var.a.j() && lc9Var.b() >= 0 && lc9Var.b() < wc9Var2.b()) {
                        w76Var.b(((lc9) view2.getLayoutParams()).b(), view2);
                        qi2Var2 = qi2Var;
                        a86Var = a86Var3;
                        w76Var.e = true;
                        a86Var2 = a86Var;
                    }
                }
                if (a86Var3.s == a86Var3.w) {
                    boolean z5 = w76Var.d;
                    boolean z6 = a86Var3.v;
                    if (z5) {
                        P0 = z6 ? a86Var3.P0(qi2Var, wc9Var2, 0, a86Var3.r(), wc9Var2.b()) : P0(qi2Var, wc9Var, r() - 1, -1, wc9Var.b());
                        a86Var3 = this;
                        qi2Var2 = qi2Var;
                        wc9Var2 = wc9Var;
                    } else if (z6) {
                        a86 a86Var4 = this;
                        qi2Var2 = qi2Var;
                        wc9Var2 = wc9Var;
                        P0 = a86Var4.P0(qi2Var2, wc9Var2, r() - 1, -1, wc9Var.b());
                        a86Var3 = a86Var4;
                    } else {
                        a86 a86Var5 = this;
                        qi2Var2 = qi2Var;
                        wc9Var2 = wc9Var;
                        P0 = a86Var5.P0(qi2Var2, wc9Var2, 0, r(), wc9Var.b());
                        a86Var3 = a86Var5;
                    }
                    if (P0 != null) {
                        int b = ((lc9) P0.getLayoutParams()).b();
                        boolean z7 = w76Var.d;
                        ys2 ys2Var6 = w76Var.a;
                        if (z7) {
                            int a2 = ys2Var6.a(P0);
                            ys2 ys2Var7 = w76Var.a;
                            w76Var.c = (Integer.MIN_VALUE == ys2Var7.a ? 0 : ys2Var7.k() - ys2Var7.a) + a2;
                        } else {
                            w76Var.c = ys2Var6.d(P0);
                        }
                        w76Var.b = b;
                        a86Var = a86Var3;
                        if (!wc9Var2.g) {
                            boolean x0 = a86Var3.x0();
                            a86Var = a86Var3;
                            if (x0) {
                                if (a86Var3.q.d(P0) < a86Var3.q.f()) {
                                    int a3 = a86Var3.q.a(P0);
                                    int j = a86Var3.q.j();
                                    a86Var = a86Var3;
                                }
                                boolean z8 = w76Var.d;
                                ys2 ys2Var8 = a86Var3.q;
                                w76Var.c = z8 ? ys2Var8.f() : ys2Var8.j();
                                a86Var = a86Var3;
                            }
                        }
                        w76Var.e = true;
                        a86Var2 = a86Var;
                    }
                    w76Var.a();
                    w76Var.b = !a86Var3.w ? wc9Var2.b() - 1 : a86Var3.Q0();
                    a86Var = a86Var3;
                    w76Var.e = true;
                    a86Var2 = a86Var;
                }
            }
            qi2Var2 = qi2Var;
            w76Var.a();
            w76Var.b = !a86Var3.w ? wc9Var2.b() - 1 : a86Var3.Q0();
            a86Var = a86Var3;
            w76Var.e = true;
            a86Var2 = a86Var;
        }
        y76 y76Var = a86Var2.p;
        y76Var.f = y76Var.j >= 0 ? 1 : -1;
        int[] iArr = a86Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        a86Var2.y0(wc9Var2, iArr);
        int j2 = a86Var2.q.j() + Math.max(0, iArr[0]);
        int g = a86Var2.q.g() + Math.max(0, iArr[1]);
        if (wc9Var2.g && (i6 = a86Var2.y) != -1 && a86Var2.A != Integer.MIN_VALUE && (m = a86Var2.m(i6)) != null) {
            boolean z9 = a86Var2.z;
            ys2 ys2Var9 = a86Var2.q;
            if (z9) {
                i7 = ys2Var9.f() - a86Var2.q.a(m);
                d2 = a86Var2.A;
            } else {
                d2 = ys2Var9.d(m) - a86Var2.q.j();
                i7 = a86Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = w76Var.d;
        boolean z11 = a86Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        a86Var2.Z0(qi2Var2, wc9Var2, w76Var, i9);
        for (int r = a86Var2.r() - 1; r >= 0; r--) {
            View q = a86Var2.q(r);
            zc9 V = RecyclerView.V(q);
            if (V != null && !V.r()) {
                if (!V.h() || V.j() || a86Var2.b.x.b) {
                    a86Var2.q(r);
                    a86Var2.a.B(r);
                    qi2Var2.j(q);
                    a86Var2.b.f.o(V);
                } else {
                    a86Var2.i0(r);
                    qi2Var2.i(V);
                }
            }
        }
        a86Var2.p.l = a86Var2.q.h() == 0 && a86Var2.q.e() == 0;
        a86Var2.p.getClass();
        a86Var2.p.i = 0;
        boolean z12 = w76Var.d;
        int i12 = w76Var.b;
        if (z12) {
            a86Var2.n1(i12, w76Var.c);
            y76 y76Var2 = a86Var2.p;
            y76Var2.h = j2;
            a86Var2.G0(qi2Var2, y76Var2, wc9Var2, false);
            y76 y76Var3 = a86Var2.p;
            i3 = y76Var3.b;
            int i13 = y76Var3.d;
            int i14 = y76Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            a86Var2.m1(w76Var.b, w76Var.c);
            y76 y76Var4 = a86Var2.p;
            y76Var4.h = g;
            y76Var4.d += y76Var4.e;
            a86Var2.G0(qi2Var2, y76Var4, wc9Var2, false);
            y76 y76Var5 = a86Var2.p;
            i2 = y76Var5.b;
            int i15 = y76Var5.c;
            if (i15 > 0) {
                a86Var2.n1(i13, i3);
                y76 y76Var6 = a86Var2.p;
                y76Var6.h = i15;
                a86Var2.G0(qi2Var2, y76Var6, wc9Var2, false);
                i3 = a86Var2.p.b;
            }
        } else {
            a86Var2.m1(i12, w76Var.c);
            y76 y76Var7 = a86Var2.p;
            y76Var7.h = g;
            a86Var2.G0(qi2Var2, y76Var7, wc9Var2, false);
            y76 y76Var8 = a86Var2.p;
            i2 = y76Var8.b;
            int i16 = y76Var8.d;
            int i17 = y76Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            a86Var2.n1(w76Var.b, w76Var.c);
            y76 y76Var9 = a86Var2.p;
            y76Var9.h = j2;
            y76Var9.d += y76Var9.e;
            a86Var2.G0(qi2Var2, y76Var9, wc9Var2, false);
            y76 y76Var10 = a86Var2.p;
            i3 = y76Var10.b;
            int i18 = y76Var10.c;
            if (i18 > 0) {
                a86Var2.m1(i16, i2);
                y76 y76Var11 = a86Var2.p;
                y76Var11.h = i18;
                a86Var2.G0(qi2Var2, y76Var11, wc9Var2, false);
                i2 = a86Var2.p.b;
            }
        }
        if (a86Var2.r() > 0) {
            if (a86Var2.v ^ a86Var2.w) {
                int R02 = a86Var2.R0(i2, qi2Var2, wc9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = a86Var2.S0(i4, qi2Var2, wc9Var2, false);
            } else {
                int S0 = a86Var2.S0(i3, qi2Var2, wc9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = a86Var2.R0(i5, qi2Var2, wc9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (wc9Var2.k && a86Var2.r() != 0 && !wc9Var2.g && a86Var2.x0()) {
            List list2 = (List) qi2Var2.f;
            int size = list2.size();
            int G = kc9.G(a86Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                zc9 zc9Var = (zc9) list2.get(i19);
                boolean j3 = zc9Var.j();
                View view3 = zc9Var.a;
                if (!j3) {
                    boolean z13 = zc9Var.c() < G ? true : z;
                    boolean z14 = a86Var2.v;
                    ys2 ys2Var10 = a86Var2.q;
                    if (z13 != z14) {
                        i20 += ys2Var10.b(view3);
                    } else {
                        i21 += ys2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            a86Var2.p.k = list2;
            if (i20 > 0) {
                a86Var2.n1(kc9.G(a86Var2.U0()), i3);
                y76 y76Var12 = a86Var2.p;
                y76Var12.h = i20;
                r5 = 0;
                y76Var12.c = 0;
                y76Var12.a(null);
                a86Var2.G0(qi2Var2, a86Var2.p, wc9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                a86Var2.m1(kc9.G(a86Var2.T0()), i2);
                y76 y76Var13 = a86Var2.p;
                y76Var13.h = i21;
                y76Var13.c = r5;
                list = null;
                y76Var13.a(null);
                a86Var2.G0(qi2Var2, a86Var2.p, wc9Var2, r5);
            } else {
                list = null;
            }
            a86Var2.p.k = list;
        }
        if (wc9Var2.g) {
            w76Var.c();
        } else {
            ys2 ys2Var11 = a86Var2.q;
            ys2Var11.a = ys2Var11.k();
        }
        a86Var2.s = a86Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = kc9.G(view);
        int G2 = kc9.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        ys2 ys2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, ys2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, ys2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, ys2Var.d(view2));
        } else {
            g1(G2, ys2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // kc9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.l(str);
    }

    @Override // kc9
    public void b0(wc9 wc9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(qi2 qi2Var, y76 y76Var) {
        zc9 U;
        zc9 U2;
        if (!y76Var.a || y76Var.l) {
            return;
        }
        int i = y76Var.g;
        int i2 = y76Var.i;
        if (y76Var.f != -1) {
            d1(qi2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (U2 = this.b.U(q)) != null && !U2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(qi2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (U = this.b.U(q2)) != null && !U.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                    c1(qi2Var, i4, i5);
                    return;
                }
            }
        }
    }

    public final void c1(qi2 qi2Var, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    h0(i, qi2Var);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, qi2Var);
                }
            }
        }
    }

    @Override // kc9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // kc9
    public final z76 d0() {
        z76 z76Var = this.B;
        if (z76Var != null) {
            z76 z76Var2 = new z76();
            z76Var2.a = z76Var.a;
            z76Var2.b = z76Var.b;
            z76Var2.c = z76Var.c;
            return z76Var2;
        }
        z76 z76Var3 = new z76();
        if (r() <= 0) {
            z76Var3.a = -1;
            return z76Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        z76Var3.c = z;
        if (z) {
            View T0 = T0();
            z76Var3.b = this.q.f() - this.q.a(T0);
            z76Var3.a = ((lc9) T0.getLayoutParams()).b();
            return z76Var3;
        }
        View U0 = U0();
        z76Var3.a = kc9.G(U0);
        z76Var3.b = this.q.d(U0) - this.q.j();
        return z76Var3;
    }

    public void d1(qi2 qi2Var, int i, int i2) {
        zc9 U;
        zc9 U2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (U = this.b.U(q)) != null && !U.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(qi2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (U2 = this.b.U(q2)) != null && !U2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(qi2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // kc9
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

    public final int f1(int i, qi2 qi2Var, wc9 wc9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, wc9Var);
        y76 y76Var = this.p;
        int G0 = G0(qi2Var, y76Var, wc9Var, false) + y76Var.g;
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

    @Override // kc9
    public int h(wc9 wc9Var) {
        return B0(wc9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        z76 z76Var = this.B;
        if (z76Var != null) {
            z76Var.a = -1;
        }
        k0();
    }

    @Override // kc9
    public int i(wc9 wc9Var) {
        return C0(wc9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        oy7 oy7Var;
        if (i != 0 && i != 1) {
            te6.i(nm9.j(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                oy7Var = new oy7(this, (byte) 0);
            } else {
                if (i != 1) {
                    te6.i("invalid orientation");
                    return;
                }
                oy7Var = new oy7(this, (byte) 1);
            }
            this.q = oy7Var;
            this.C.a = oy7Var;
            this.o = i;
            k0();
        }
    }

    @Override // kc9
    public int j(wc9 wc9Var) {
        return A0(wc9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // kc9
    public int k(wc9 wc9Var) {
        return B0(wc9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // kc9
    public int l(wc9 wc9Var) {
        return C0(wc9Var);
    }

    @Override // kc9
    public int l0(int i, qi2 qi2Var, wc9 wc9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, qi2Var, wc9Var);
    }

    public final void l1(int i, int i2, boolean z, wc9 wc9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(wc9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        y76 y76Var = this.p;
        int i3 = z2 ? max2 : max;
        y76Var.h = i3;
        if (!z2) {
            max = max2;
        }
        y76Var.i = max;
        if (z2) {
            y76Var.h = this.q.g() + i3;
            View T0 = T0();
            y76 y76Var2 = this.p;
            y76Var2.e = this.v ? -1 : 1;
            int G = kc9.G(T0);
            y76 y76Var3 = this.p;
            y76Var2.d = G + y76Var3.e;
            y76Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            y76 y76Var4 = this.p;
            y76Var4.h = this.q.j() + y76Var4.h;
            y76 y76Var5 = this.p;
            y76Var5.e = this.v ? 1 : -1;
            int G2 = kc9.G(U0);
            y76 y76Var6 = this.p;
            y76Var5.d = G2 + y76Var6.e;
            y76Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        y76 y76Var7 = this.p;
        y76Var7.c = i2;
        if (z) {
            y76Var7.c = i2 - j;
        }
        y76Var7.g = j;
    }

    @Override // kc9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        z76 z76Var = this.B;
        if (z76Var != null) {
            z76Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        y76 y76Var = this.p;
        y76Var.e = this.v ? -1 : 1;
        y76Var.d = i;
        y76Var.f = 1;
        y76Var.b = i2;
        y76Var.g = TLObject.FLAG_31;
    }

    @Override // kc9
    public int n0(int i, qi2 qi2Var, wc9 wc9Var) {
        if (this.o) {
            return f1(i, qi2Var, wc9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        y76 y76Var = this.p;
        y76Var.d = i;
        y76Var.e = this.v ? 1 : -1;
        y76Var.f = -1;
        y76Var.b = i2;
        y76Var.g = TLObject.FLAG_31;
    }

    @Override // kc9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(wc9 wc9Var, int[] iArr) {
        int i;
        int V0 = V0(wc9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(wc9 wc9Var, y76 y76Var, on onVar) {
        int i = y76Var.d;
        if (i < 0 || i >= wc9Var.b()) {
            return;
        }
        onVar.b(i, Math.max(0, y76Var.g));
    }

    public a86() {
        this(1, false);
    }

    public void Z0(qi2 qi2Var, wc9 wc9Var, w76 w76Var, int i) {
    }
}
