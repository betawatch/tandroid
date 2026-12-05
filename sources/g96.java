// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class g96 extends fe9 {
    public int A;
    public f96 B;
    public final c96 C;
    public final d96 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public e96 p;
    public rt2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public g96(int i, boolean z) {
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
        c96 c96Var = new c96();
        c96Var.c();
        this.C = c96Var;
        this.D = new d96();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(re9 re9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        rt2 rt2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || re9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((ge9) J0.getLayoutParams()).b() - ((ge9) I0.getLayoutParams()).b()) + 1;
        }
        return Math.min(rt2Var.k(), rt2Var.a(I0) - rt2Var.d(J0));
    }

    public final int B0(re9 re9Var) {
        if (r() != 0) {
            F0();
            rt2 rt2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && re9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (re9Var.b() - Math.max(((ge9) J0.getLayoutParams()).b(), ((ge9) I0.getLayoutParams()).b())) - 1) : Math.max(0, Math.min(((ge9) J0.getLayoutParams()).b(), ((ge9) I0.getLayoutParams()).b()));
                if (z) {
                    return Math.round((max * (Math.abs(rt2Var.a(I0) - rt2Var.d(J0)) / (Math.abs(((ge9) J0.getLayoutParams()).b() - ((ge9) I0.getLayoutParams()).b()) + 1))) + (rt2Var.j() - rt2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(re9 re9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        rt2 rt2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || re9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return re9Var.b();
        }
        return (int) (((rt2Var.a(I0) - rt2Var.d(J0)) / (Math.abs(((ge9) J0.getLayoutParams()).b() - ((ge9) I0.getLayoutParams()).b()) + 1)) * re9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < fe9.G(q(0))) != this.v ? -1 : 1;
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
            e96 e96Var = new e96();
            e96Var.a = true;
            e96Var.h = 0;
            e96Var.i = 0;
            e96Var.k = null;
            this.p = e96Var;
        }
    }

    public final int G0(dj2 dj2Var, e96 e96Var, re9 re9Var, boolean z) {
        int i = e96Var.c;
        int i2 = e96Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                e96Var.g = i2 + i;
            }
            b1(dj2Var, e96Var);
        }
        int i3 = e96Var.c + e96Var.h;
        while (true) {
            if ((!e96Var.l && i3 <= 0) || !e96Var.b(re9Var)) {
                break;
            }
            d96 d96Var = this.D;
            d96Var.a = 0;
            d96Var.b = false;
            d96Var.c = false;
            d96Var.d = false;
            Y0(dj2Var, re9Var, e96Var, d96Var);
            if (!d96Var.b) {
                int i4 = e96Var.b;
                int i5 = d96Var.a;
                e96Var.b = (e96Var.f * i5) + i4;
                if (!d96Var.c || e96Var.k != null || !re9Var.g) {
                    e96Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = e96Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    e96Var.g = i7;
                    int i8 = e96Var.c;
                    if (i8 < 0) {
                        e96Var.g = i7 + i8;
                    }
                    b1(dj2Var, e96Var);
                }
                if (z && d96Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - e96Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((ge9) O0.getLayoutParams()).b();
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
        return ((ge9) O0.getLayoutParams()).b();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((ge9) O0.getLayoutParams()).b();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((ge9) O0.getLayoutParams()).b();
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
        return !this.o ? this.c.a(i, i2, i3, i4) : this.d.a(i, i2, i3, i4);
    }

    public final View O0(int i, int i2, boolean z, boolean z2) {
        F0();
        int i3 = rt7.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.a(i, i2, i4, i3) : this.d.a(i, i2, i4, i3);
    }

    public View P0(dj2 dj2Var, re9 re9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = fe9.G(q);
            if (G >= 0 && G < i3) {
                if (((ge9) q.getLayoutParams()).a.j()) {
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

    @Override // fe9
    public View Q(View view, int i, dj2 dj2Var, re9 re9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, re9Var);
            e96 e96Var = this.p;
            e96Var.g = TLObject.FLAG_31;
            e96Var.a = false;
            G0(dj2Var, e96Var, re9Var, true);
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

    public final int R0(int i, dj2 dj2Var, re9 re9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, dj2Var, re9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, dj2 dj2Var, re9 re9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, dj2Var, re9Var);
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

    public int V0(re9 re9Var) {
        if (re9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = zoc.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(dj2 dj2Var, re9 re9Var, e96 e96Var, d96 d96Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = e96Var.c(dj2Var);
        if (c == null) {
            d96Var.b = true;
            return;
        }
        ge9 ge9Var = (ge9) c.getLayoutParams();
        List list = e96Var.k;
        boolean z = this.v;
        int i5 = e96Var.f;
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
        d96Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = e96Var.f;
            i3 = e96Var.b;
            int i7 = d96Var.a;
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
            int i9 = e96Var.f;
            int i10 = e96Var.b;
            int i11 = d96Var.a;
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
        fe9.N(c, i2, i3, i4, i);
        if (ge9Var.a.j() || ge9Var.a.m()) {
            d96Var.c = true;
        }
        d96Var.d = c.hasFocusable();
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
    @Override // fe9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(dj2 dj2Var, re9 re9Var) {
        View view;
        dj2 dj2Var2;
        View view2;
        View P0;
        g96 g96Var;
        int i;
        int d;
        g96 g96Var2;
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
        g96 g96Var3 = this;
        re9 re9Var2 = re9Var;
        int i9 = -1;
        if (!(g96Var3.B == null && g96Var3.y == -1) && re9Var2.b() == 0) {
            f0(dj2Var);
            return;
        }
        f96 f96Var = g96Var3.B;
        if (f96Var != null && (i8 = f96Var.a) >= 0) {
            g96Var3.y = i8;
        }
        g96Var3.F0();
        boolean z = false;
        g96Var3.p.a = false;
        g96Var3.e1();
        RecyclerView recyclerView = g96Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) g96Var3.a.d).contains(view)) {
            view = null;
        }
        c96 c96Var = g96Var3.C;
        if (c96Var.e && g96Var3.y == -1 && g96Var3.B == null) {
            if (view != null && (g96Var3.q.d(view) >= g96Var3.q.f() || g96Var3.q.a(view) <= g96Var3.q.j())) {
                c96Var.b(((ge9) view.getLayoutParams()).b(), view);
            }
            dj2Var2 = dj2Var;
            g96Var2 = g96Var3;
        } else {
            c96Var.c();
            c96Var.d = g96Var3.v ^ g96Var3.w;
            if (!re9Var2.g && (i = g96Var3.y) != -1) {
                if (i < 0 || i >= re9Var2.b()) {
                    g96Var3.y = -1;
                    g96Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = g96Var3.y;
                    c96Var.b = i10;
                    f96 f96Var2 = g96Var3.B;
                    if (f96Var2 != null && f96Var2.a >= 0) {
                        boolean z2 = f96Var2.c;
                        c96Var.d = z2;
                        rt2 rt2Var = g96Var3.q;
                        if (z2) {
                            c96Var.c = rt2Var.f() - g96Var3.B.b;
                        } else {
                            c96Var.c = rt2Var.j() + g96Var3.B.b;
                        }
                    } else if (g96Var3.A == Integer.MIN_VALUE) {
                        View m2 = g96Var3.m(i10);
                        if (m2 == null) {
                            if (g96Var3.r() > 0) {
                                c96Var.d = (g96Var3.y < fe9.G(g96Var3.q(0))) == g96Var3.z;
                            }
                            c96Var.a();
                        } else if (g96Var3.q.b(m2) > g96Var3.q.k()) {
                            c96Var.a();
                        } else {
                            int d3 = g96Var3.q.d(m2) - g96Var3.q.j();
                            rt2 rt2Var2 = g96Var3.q;
                            if (d3 < 0) {
                                c96Var.c = rt2Var2.j();
                                c96Var.d = false;
                            } else if (rt2Var2.f() - g96Var3.q.a(m2) < 0) {
                                c96Var.c = g96Var3.q.f();
                                c96Var.d = true;
                            } else {
                                boolean z3 = c96Var.d;
                                rt2 rt2Var3 = g96Var3.q;
                                if (z3) {
                                    int a = rt2Var3.a(m2);
                                    rt2 rt2Var4 = g96Var3.q;
                                    d = (Integer.MIN_VALUE == rt2Var4.a ? 0 : rt2Var4.k() - rt2Var4.a) + a;
                                } else {
                                    d = rt2Var3.d(m2);
                                }
                                c96Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = g96Var3.z;
                        c96Var.d = z4;
                        rt2 rt2Var5 = g96Var3.q;
                        if (z4) {
                            c96Var.c = rt2Var5.f() - g96Var3.A;
                        } else {
                            c96Var.c = rt2Var5.j() + g96Var3.A;
                        }
                    }
                    dj2Var2 = dj2Var;
                    g96Var = g96Var3;
                    c96Var.e = true;
                    g96Var2 = g96Var;
                }
            }
            if (g96Var3.r() != 0) {
                RecyclerView recyclerView2 = g96Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) g96Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    ge9 ge9Var = (ge9) view2.getLayoutParams();
                    if (!ge9Var.a.j() && ge9Var.b() >= 0 && ge9Var.b() < re9Var2.b()) {
                        c96Var.b(((ge9) view2.getLayoutParams()).b(), view2);
                        dj2Var2 = dj2Var;
                        g96Var = g96Var3;
                        c96Var.e = true;
                        g96Var2 = g96Var;
                    }
                }
                if (g96Var3.s == g96Var3.w) {
                    boolean z5 = c96Var.d;
                    boolean z6 = g96Var3.v;
                    if (z5) {
                        P0 = z6 ? g96Var3.P0(dj2Var, re9Var2, 0, g96Var3.r(), re9Var2.b()) : P0(dj2Var, re9Var, r() - 1, -1, re9Var.b());
                        g96Var3 = this;
                        dj2Var2 = dj2Var;
                        re9Var2 = re9Var;
                    } else if (z6) {
                        g96 g96Var4 = this;
                        dj2Var2 = dj2Var;
                        re9Var2 = re9Var;
                        P0 = g96Var4.P0(dj2Var2, re9Var2, r() - 1, -1, re9Var.b());
                        g96Var3 = g96Var4;
                    } else {
                        g96 g96Var5 = this;
                        dj2Var2 = dj2Var;
                        re9Var2 = re9Var;
                        P0 = g96Var5.P0(dj2Var2, re9Var2, 0, r(), re9Var.b());
                        g96Var3 = g96Var5;
                    }
                    if (P0 != null) {
                        int b = ((ge9) P0.getLayoutParams()).b();
                        boolean z7 = c96Var.d;
                        rt2 rt2Var6 = c96Var.a;
                        if (z7) {
                            int a2 = rt2Var6.a(P0);
                            rt2 rt2Var7 = c96Var.a;
                            c96Var.c = (Integer.MIN_VALUE == rt2Var7.a ? 0 : rt2Var7.k() - rt2Var7.a) + a2;
                        } else {
                            c96Var.c = rt2Var6.d(P0);
                        }
                        c96Var.b = b;
                        g96Var = g96Var3;
                        if (!re9Var2.g) {
                            boolean x0 = g96Var3.x0();
                            g96Var = g96Var3;
                            if (x0) {
                                if (g96Var3.q.d(P0) < g96Var3.q.f()) {
                                    int a3 = g96Var3.q.a(P0);
                                    int j = g96Var3.q.j();
                                    g96Var = g96Var3;
                                }
                                boolean z8 = c96Var.d;
                                rt2 rt2Var8 = g96Var3.q;
                                c96Var.c = z8 ? rt2Var8.f() : rt2Var8.j();
                                g96Var = g96Var3;
                            }
                        }
                        c96Var.e = true;
                        g96Var2 = g96Var;
                    }
                    c96Var.a();
                    c96Var.b = !g96Var3.w ? re9Var2.b() - 1 : g96Var3.Q0();
                    g96Var = g96Var3;
                    c96Var.e = true;
                    g96Var2 = g96Var;
                }
            }
            dj2Var2 = dj2Var;
            c96Var.a();
            c96Var.b = !g96Var3.w ? re9Var2.b() - 1 : g96Var3.Q0();
            g96Var = g96Var3;
            c96Var.e = true;
            g96Var2 = g96Var;
        }
        e96 e96Var = g96Var2.p;
        e96Var.f = e96Var.j >= 0 ? 1 : -1;
        int[] iArr = g96Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        g96Var2.y0(re9Var2, iArr);
        int j2 = g96Var2.q.j() + Math.max(0, iArr[0]);
        int g = g96Var2.q.g() + Math.max(0, iArr[1]);
        if (re9Var2.g && (i6 = g96Var2.y) != -1 && g96Var2.A != Integer.MIN_VALUE && (m = g96Var2.m(i6)) != null) {
            boolean z9 = g96Var2.z;
            rt2 rt2Var9 = g96Var2.q;
            if (z9) {
                i7 = rt2Var9.f() - g96Var2.q.a(m);
                d2 = g96Var2.A;
            } else {
                d2 = rt2Var9.d(m) - g96Var2.q.j();
                i7 = g96Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = c96Var.d;
        boolean z11 = g96Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        g96Var2.Z0(dj2Var2, re9Var2, c96Var, i9);
        for (int r = g96Var2.r() - 1; r >= 0; r--) {
            View q = g96Var2.q(r);
            ue9 V = RecyclerView.V(q);
            if (V != null && !V.r()) {
                if (!V.h() || V.j() || g96Var2.b.x.b) {
                    g96Var2.q(r);
                    g96Var2.a.B(r);
                    dj2Var2.j(q);
                    g96Var2.b.f.v(V);
                } else {
                    g96Var2.i0(r);
                    dj2Var2.i(V);
                }
            }
        }
        g96Var2.p.l = g96Var2.q.h() == 0 && g96Var2.q.e() == 0;
        g96Var2.p.getClass();
        g96Var2.p.i = 0;
        boolean z12 = c96Var.d;
        int i12 = c96Var.b;
        if (z12) {
            g96Var2.n1(i12, c96Var.c);
            e96 e96Var2 = g96Var2.p;
            e96Var2.h = j2;
            g96Var2.G0(dj2Var2, e96Var2, re9Var2, false);
            e96 e96Var3 = g96Var2.p;
            i3 = e96Var3.b;
            int i13 = e96Var3.d;
            int i14 = e96Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            g96Var2.m1(c96Var.b, c96Var.c);
            e96 e96Var4 = g96Var2.p;
            e96Var4.h = g;
            e96Var4.d += e96Var4.e;
            g96Var2.G0(dj2Var2, e96Var4, re9Var2, false);
            e96 e96Var5 = g96Var2.p;
            i2 = e96Var5.b;
            int i15 = e96Var5.c;
            if (i15 > 0) {
                g96Var2.n1(i13, i3);
                e96 e96Var6 = g96Var2.p;
                e96Var6.h = i15;
                g96Var2.G0(dj2Var2, e96Var6, re9Var2, false);
                i3 = g96Var2.p.b;
            }
        } else {
            g96Var2.m1(i12, c96Var.c);
            e96 e96Var7 = g96Var2.p;
            e96Var7.h = g;
            g96Var2.G0(dj2Var2, e96Var7, re9Var2, false);
            e96 e96Var8 = g96Var2.p;
            i2 = e96Var8.b;
            int i16 = e96Var8.d;
            int i17 = e96Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            g96Var2.n1(c96Var.b, c96Var.c);
            e96 e96Var9 = g96Var2.p;
            e96Var9.h = j2;
            e96Var9.d += e96Var9.e;
            g96Var2.G0(dj2Var2, e96Var9, re9Var2, false);
            e96 e96Var10 = g96Var2.p;
            i3 = e96Var10.b;
            int i18 = e96Var10.c;
            if (i18 > 0) {
                g96Var2.m1(i16, i2);
                e96 e96Var11 = g96Var2.p;
                e96Var11.h = i18;
                g96Var2.G0(dj2Var2, e96Var11, re9Var2, false);
                i2 = g96Var2.p.b;
            }
        }
        if (g96Var2.r() > 0) {
            if (g96Var2.v ^ g96Var2.w) {
                int R02 = g96Var2.R0(i2, dj2Var2, re9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = g96Var2.S0(i4, dj2Var2, re9Var2, false);
            } else {
                int S0 = g96Var2.S0(i3, dj2Var2, re9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = g96Var2.R0(i5, dj2Var2, re9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (re9Var2.k && g96Var2.r() != 0 && !re9Var2.g && g96Var2.x0()) {
            List list2 = (List) dj2Var2.f;
            int size = list2.size();
            int G = fe9.G(g96Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                ue9 ue9Var = (ue9) list2.get(i19);
                boolean j3 = ue9Var.j();
                View view3 = ue9Var.a;
                if (!j3) {
                    boolean z13 = ue9Var.c() < G ? true : z;
                    boolean z14 = g96Var2.v;
                    rt2 rt2Var10 = g96Var2.q;
                    if (z13 != z14) {
                        i20 += rt2Var10.b(view3);
                    } else {
                        i21 += rt2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            g96Var2.p.k = list2;
            if (i20 > 0) {
                g96Var2.n1(fe9.G(g96Var2.U0()), i3);
                e96 e96Var12 = g96Var2.p;
                e96Var12.h = i20;
                r5 = 0;
                e96Var12.c = 0;
                e96Var12.a(null);
                g96Var2.G0(dj2Var2, g96Var2.p, re9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                g96Var2.m1(fe9.G(g96Var2.T0()), i2);
                e96 e96Var13 = g96Var2.p;
                e96Var13.h = i21;
                e96Var13.c = r5;
                list = null;
                e96Var13.a(null);
                g96Var2.G0(dj2Var2, g96Var2.p, re9Var2, r5);
            } else {
                list = null;
            }
            g96Var2.p.k = list;
        }
        if (re9Var2.g) {
            c96Var.c();
        } else {
            rt2 rt2Var11 = g96Var2.q;
            rt2Var11.a = rt2Var11.k();
        }
        g96Var2.s = g96Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = fe9.G(view);
        int G2 = fe9.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        rt2 rt2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, rt2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, rt2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, rt2Var.d(view2));
        } else {
            g1(G2, rt2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // fe9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.l(str);
    }

    @Override // fe9
    public void b0(re9 re9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(dj2 dj2Var, e96 e96Var) {
        ue9 U;
        ue9 U2;
        if (!e96Var.a || e96Var.l) {
            return;
        }
        int i = e96Var.g;
        int i2 = e96Var.i;
        if (e96Var.f != -1) {
            d1(dj2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (U2 = this.b.U(q)) != null && !U2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(dj2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (U = this.b.U(q2)) != null && !U.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                    c1(dj2Var, i4, i5);
                    return;
                }
            }
        }
    }

    public final void c1(dj2 dj2Var, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    h0(i, dj2Var);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, dj2Var);
                }
            }
        }
    }

    @Override // fe9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // fe9
    public final f96 d0() {
        f96 f96Var = this.B;
        if (f96Var != null) {
            f96 f96Var2 = new f96();
            f96Var2.a = f96Var.a;
            f96Var2.b = f96Var.b;
            f96Var2.c = f96Var.c;
            return f96Var2;
        }
        f96 f96Var3 = new f96();
        if (r() <= 0) {
            f96Var3.a = -1;
            return f96Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        f96Var3.c = z;
        if (z) {
            View T0 = T0();
            f96Var3.b = this.q.f() - this.q.a(T0);
            f96Var3.a = ((ge9) T0.getLayoutParams()).b();
            return f96Var3;
        }
        View U0 = U0();
        f96Var3.a = fe9.G(U0);
        f96Var3.b = this.q.d(U0) - this.q.j();
        return f96Var3;
    }

    public void d1(dj2 dj2Var, int i, int i2) {
        ue9 U;
        ue9 U2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (U = this.b.U(q)) != null && !U.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(dj2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (U2 = this.b.U(q2)) != null && !U2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(dj2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // fe9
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

    public final int f1(int i, dj2 dj2Var, re9 re9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, re9Var);
        e96 e96Var = this.p;
        int G0 = G0(dj2Var, e96Var, re9Var, false) + e96Var.g;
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

    @Override // fe9
    public int h(re9 re9Var) {
        return B0(re9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        f96 f96Var = this.B;
        if (f96Var != null) {
            f96Var.a = -1;
        }
        k0();
    }

    @Override // fe9
    public int i(re9 re9Var) {
        return C0(re9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        m08 m08Var;
        if (i != 0 && i != 1) {
            zf6.i(io9.j(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                m08Var = new m08(this, (byte) 0);
            } else {
                if (i != 1) {
                    zf6.i("invalid orientation");
                    return;
                }
                m08Var = new m08(this, (byte) 1);
            }
            this.q = m08Var;
            this.C.a = m08Var;
            this.o = i;
            k0();
        }
    }

    @Override // fe9
    public int j(re9 re9Var) {
        return A0(re9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // fe9
    public int k(re9 re9Var) {
        return B0(re9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // fe9
    public int l(re9 re9Var) {
        return C0(re9Var);
    }

    @Override // fe9
    public int l0(int i, dj2 dj2Var, re9 re9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, dj2Var, re9Var);
    }

    public final void l1(int i, int i2, boolean z, re9 re9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(re9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        e96 e96Var = this.p;
        int i3 = z2 ? max2 : max;
        e96Var.h = i3;
        if (!z2) {
            max = max2;
        }
        e96Var.i = max;
        if (z2) {
            e96Var.h = this.q.g() + i3;
            View T0 = T0();
            e96 e96Var2 = this.p;
            e96Var2.e = this.v ? -1 : 1;
            int G = fe9.G(T0);
            e96 e96Var3 = this.p;
            e96Var2.d = G + e96Var3.e;
            e96Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            e96 e96Var4 = this.p;
            e96Var4.h = this.q.j() + e96Var4.h;
            e96 e96Var5 = this.p;
            e96Var5.e = this.v ? 1 : -1;
            int G2 = fe9.G(U0);
            e96 e96Var6 = this.p;
            e96Var5.d = G2 + e96Var6.e;
            e96Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        e96 e96Var7 = this.p;
        e96Var7.c = i2;
        if (z) {
            e96Var7.c = i2 - j;
        }
        e96Var7.g = j;
    }

    @Override // fe9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        f96 f96Var = this.B;
        if (f96Var != null) {
            f96Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        e96 e96Var = this.p;
        e96Var.e = this.v ? -1 : 1;
        e96Var.d = i;
        e96Var.f = 1;
        e96Var.b = i2;
        e96Var.g = TLObject.FLAG_31;
    }

    @Override // fe9
    public int n0(int i, dj2 dj2Var, re9 re9Var) {
        if (this.o) {
            return f1(i, dj2Var, re9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        e96 e96Var = this.p;
        e96Var.d = i;
        e96Var.e = this.v ? 1 : -1;
        e96Var.f = -1;
        e96Var.b = i2;
        e96Var.g = TLObject.FLAG_31;
    }

    @Override // fe9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(re9 re9Var, int[] iArr) {
        int i;
        int V0 = V0(re9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(re9 re9Var, e96 e96Var, co coVar) {
        int i = e96Var.d;
        if (i < 0 || i >= re9Var.b()) {
            return;
        }
        coVar.b(i, Math.max(0, e96Var.g));
    }

    public g96() {
        this(1, false);
    }

    public void Z0(dj2 dj2Var, re9 re9Var, c96 c96Var, int i) {
    }
}
