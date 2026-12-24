// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class cc6 extends ni9 {
    public int A;
    public bc6 B;
    public final yb6 C;
    public final zb6 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public ac6 p;
    public ju2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public cc6(int i, boolean z) {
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
        yb6 yb6Var = new yb6();
        yb6Var.c();
        this.C = yb6Var;
        this.D = new zb6();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(zi9 zi9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        ju2 ju2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || zi9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((oi9) J0.getLayoutParams()).a() - ((oi9) I0.getLayoutParams()).a()) + 1;
        }
        return Math.min(ju2Var.k(), ju2Var.a(I0) - ju2Var.d(J0));
    }

    public final int B0(zi9 zi9Var) {
        if (r() != 0) {
            F0();
            ju2 ju2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && zi9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (zi9Var.b() - Math.max(((oi9) J0.getLayoutParams()).a(), ((oi9) I0.getLayoutParams()).a())) - 1) : Math.max(0, Math.min(((oi9) J0.getLayoutParams()).a(), ((oi9) I0.getLayoutParams()).a()));
                if (z) {
                    return Math.round((max * (Math.abs(ju2Var.a(I0) - ju2Var.d(J0)) / (Math.abs(((oi9) J0.getLayoutParams()).a() - ((oi9) I0.getLayoutParams()).a()) + 1))) + (ju2Var.j() - ju2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(zi9 zi9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        ju2 ju2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || zi9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return zi9Var.b();
        }
        return (int) (((ju2Var.a(I0) - ju2Var.d(J0)) / (Math.abs(((oi9) J0.getLayoutParams()).a() - ((oi9) I0.getLayoutParams()).a()) + 1)) * zi9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < ni9.G(q(0))) != this.v ? -1 : 1;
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
            ac6 ac6Var = new ac6();
            ac6Var.a = true;
            ac6Var.h = 0;
            ac6Var.i = 0;
            ac6Var.k = null;
            this.p = ac6Var;
        }
    }

    public final int G0(yj2 yj2Var, ac6 ac6Var, zi9 zi9Var, boolean z) {
        int i = ac6Var.c;
        int i2 = ac6Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                ac6Var.g = i2 + i;
            }
            b1(yj2Var, ac6Var);
        }
        int i3 = ac6Var.c + ac6Var.h;
        while (true) {
            if ((!ac6Var.l && i3 <= 0) || !ac6Var.b(zi9Var)) {
                break;
            }
            zb6 zb6Var = this.D;
            zb6Var.a = 0;
            zb6Var.b = false;
            zb6Var.c = false;
            zb6Var.d = false;
            Y0(yj2Var, zi9Var, ac6Var, zb6Var);
            if (!zb6Var.b) {
                int i4 = ac6Var.b;
                int i5 = zb6Var.a;
                ac6Var.b = (ac6Var.f * i5) + i4;
                if (!zb6Var.c || ac6Var.k != null || !zi9Var.g) {
                    ac6Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = ac6Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    ac6Var.g = i7;
                    int i8 = ac6Var.c;
                    if (i8 < 0) {
                        ac6Var.g = i7 + i8;
                    }
                    b1(yj2Var, ac6Var);
                }
                if (z && zb6Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - ac6Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((oi9) O0.getLayoutParams()).a();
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
        return ((oi9) O0.getLayoutParams()).a();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((oi9) O0.getLayoutParams()).a();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((oi9) O0.getLayoutParams()).a();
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
        int i3 = xw7.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.a(i, i2, i4, i3) : this.d.a(i, i2, i4, i3);
    }

    public View P0(yj2 yj2Var, zi9 zi9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = ni9.G(q);
            if (G >= 0 && G < i3) {
                if (((oi9) q.getLayoutParams()).a.j()) {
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

    @Override // ni9
    public View Q(View view, int i, yj2 yj2Var, zi9 zi9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, zi9Var);
            ac6 ac6Var = this.p;
            ac6Var.g = TLObject.FLAG_31;
            ac6Var.a = false;
            G0(yj2Var, ac6Var, zi9Var, true);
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

    public final int R0(int i, yj2 yj2Var, zi9 zi9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, yj2Var, zi9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, yj2 yj2Var, zi9 zi9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, yj2Var, zi9Var);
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

    public int V0(zi9 zi9Var) {
        if (zi9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = cvc.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(yj2 yj2Var, zi9 zi9Var, ac6 ac6Var, zb6 zb6Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = ac6Var.c(yj2Var);
        if (c == null) {
            zb6Var.b = true;
            return;
        }
        oi9 oi9Var = (oi9) c.getLayoutParams();
        List list = ac6Var.k;
        boolean z = this.v;
        int i5 = ac6Var.f;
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
        zb6Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = ac6Var.f;
            i3 = ac6Var.b;
            int i7 = zb6Var.a;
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
            int i9 = ac6Var.f;
            int i10 = ac6Var.b;
            int i11 = zb6Var.a;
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
        ni9.N(c, i2, i3, i4, i);
        if (oi9Var.a.j() || oi9Var.a.m()) {
            zb6Var.c = true;
        }
        zb6Var.d = c.hasFocusable();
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
    @Override // ni9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(yj2 yj2Var, zi9 zi9Var) {
        View view;
        yj2 yj2Var2;
        View view2;
        View P0;
        cc6 cc6Var;
        int i;
        int d;
        cc6 cc6Var2;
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
        cc6 cc6Var3 = this;
        zi9 zi9Var2 = zi9Var;
        int i9 = -1;
        if (!(cc6Var3.B == null && cc6Var3.y == -1) && zi9Var2.b() == 0) {
            f0(yj2Var);
            return;
        }
        bc6 bc6Var = cc6Var3.B;
        if (bc6Var != null && (i8 = bc6Var.a) >= 0) {
            cc6Var3.y = i8;
        }
        cc6Var3.F0();
        boolean z = false;
        cc6Var3.p.a = false;
        cc6Var3.e1();
        RecyclerView recyclerView = cc6Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) cc6Var3.a.d).contains(view)) {
            view = null;
        }
        yb6 yb6Var = cc6Var3.C;
        if (yb6Var.e && cc6Var3.y == -1 && cc6Var3.B == null) {
            if (view != null && (cc6Var3.q.d(view) >= cc6Var3.q.f() || cc6Var3.q.a(view) <= cc6Var3.q.j())) {
                yb6Var.b(((oi9) view.getLayoutParams()).a(), view);
            }
            yj2Var2 = yj2Var;
            cc6Var2 = cc6Var3;
        } else {
            yb6Var.c();
            yb6Var.d = cc6Var3.v ^ cc6Var3.w;
            if (!zi9Var2.g && (i = cc6Var3.y) != -1) {
                if (i < 0 || i >= zi9Var2.b()) {
                    cc6Var3.y = -1;
                    cc6Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = cc6Var3.y;
                    yb6Var.b = i10;
                    bc6 bc6Var2 = cc6Var3.B;
                    if (bc6Var2 != null && bc6Var2.a >= 0) {
                        boolean z2 = bc6Var2.c;
                        yb6Var.d = z2;
                        ju2 ju2Var = cc6Var3.q;
                        if (z2) {
                            yb6Var.c = ju2Var.f() - cc6Var3.B.b;
                        } else {
                            yb6Var.c = ju2Var.j() + cc6Var3.B.b;
                        }
                    } else if (cc6Var3.A == Integer.MIN_VALUE) {
                        View m2 = cc6Var3.m(i10);
                        if (m2 == null) {
                            if (cc6Var3.r() > 0) {
                                yb6Var.d = (cc6Var3.y < ni9.G(cc6Var3.q(0))) == cc6Var3.z;
                            }
                            yb6Var.a();
                        } else if (cc6Var3.q.b(m2) > cc6Var3.q.k()) {
                            yb6Var.a();
                        } else {
                            int d3 = cc6Var3.q.d(m2) - cc6Var3.q.j();
                            ju2 ju2Var2 = cc6Var3.q;
                            if (d3 < 0) {
                                yb6Var.c = ju2Var2.j();
                                yb6Var.d = false;
                            } else if (ju2Var2.f() - cc6Var3.q.a(m2) < 0) {
                                yb6Var.c = cc6Var3.q.f();
                                yb6Var.d = true;
                            } else {
                                boolean z3 = yb6Var.d;
                                ju2 ju2Var3 = cc6Var3.q;
                                if (z3) {
                                    int a = ju2Var3.a(m2);
                                    ju2 ju2Var4 = cc6Var3.q;
                                    d = (Integer.MIN_VALUE == ju2Var4.a ? 0 : ju2Var4.k() - ju2Var4.a) + a;
                                } else {
                                    d = ju2Var3.d(m2);
                                }
                                yb6Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = cc6Var3.z;
                        yb6Var.d = z4;
                        ju2 ju2Var5 = cc6Var3.q;
                        if (z4) {
                            yb6Var.c = ju2Var5.f() - cc6Var3.A;
                        } else {
                            yb6Var.c = ju2Var5.j() + cc6Var3.A;
                        }
                    }
                    yj2Var2 = yj2Var;
                    cc6Var = cc6Var3;
                    yb6Var.e = true;
                    cc6Var2 = cc6Var;
                }
            }
            if (cc6Var3.r() != 0) {
                RecyclerView recyclerView2 = cc6Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) cc6Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    oi9 oi9Var = (oi9) view2.getLayoutParams();
                    if (!oi9Var.a.j() && oi9Var.a() >= 0 && oi9Var.a() < zi9Var2.b()) {
                        yb6Var.b(((oi9) view2.getLayoutParams()).a(), view2);
                        yj2Var2 = yj2Var;
                        cc6Var = cc6Var3;
                        yb6Var.e = true;
                        cc6Var2 = cc6Var;
                    }
                }
                if (cc6Var3.s == cc6Var3.w) {
                    boolean z5 = yb6Var.d;
                    boolean z6 = cc6Var3.v;
                    if (z5) {
                        P0 = z6 ? cc6Var3.P0(yj2Var, zi9Var2, 0, cc6Var3.r(), zi9Var2.b()) : P0(yj2Var, zi9Var, r() - 1, -1, zi9Var.b());
                        cc6Var3 = this;
                        yj2Var2 = yj2Var;
                        zi9Var2 = zi9Var;
                    } else if (z6) {
                        cc6 cc6Var4 = this;
                        yj2Var2 = yj2Var;
                        zi9Var2 = zi9Var;
                        P0 = cc6Var4.P0(yj2Var2, zi9Var2, r() - 1, -1, zi9Var.b());
                        cc6Var3 = cc6Var4;
                    } else {
                        cc6 cc6Var5 = this;
                        yj2Var2 = yj2Var;
                        zi9Var2 = zi9Var;
                        P0 = cc6Var5.P0(yj2Var2, zi9Var2, 0, r(), zi9Var.b());
                        cc6Var3 = cc6Var5;
                    }
                    if (P0 != null) {
                        int a2 = ((oi9) P0.getLayoutParams()).a();
                        boolean z7 = yb6Var.d;
                        ju2 ju2Var6 = yb6Var.a;
                        if (z7) {
                            int a3 = ju2Var6.a(P0);
                            ju2 ju2Var7 = yb6Var.a;
                            yb6Var.c = (Integer.MIN_VALUE == ju2Var7.a ? 0 : ju2Var7.k() - ju2Var7.a) + a3;
                        } else {
                            yb6Var.c = ju2Var6.d(P0);
                        }
                        yb6Var.b = a2;
                        cc6Var = cc6Var3;
                        if (!zi9Var2.g) {
                            boolean x0 = cc6Var3.x0();
                            cc6Var = cc6Var3;
                            if (x0) {
                                if (cc6Var3.q.d(P0) < cc6Var3.q.f()) {
                                    int a4 = cc6Var3.q.a(P0);
                                    int j = cc6Var3.q.j();
                                    cc6Var = cc6Var3;
                                }
                                boolean z8 = yb6Var.d;
                                ju2 ju2Var8 = cc6Var3.q;
                                yb6Var.c = z8 ? ju2Var8.f() : ju2Var8.j();
                                cc6Var = cc6Var3;
                            }
                        }
                        yb6Var.e = true;
                        cc6Var2 = cc6Var;
                    }
                    yb6Var.a();
                    yb6Var.b = !cc6Var3.w ? zi9Var2.b() - 1 : cc6Var3.Q0();
                    cc6Var = cc6Var3;
                    yb6Var.e = true;
                    cc6Var2 = cc6Var;
                }
            }
            yj2Var2 = yj2Var;
            yb6Var.a();
            yb6Var.b = !cc6Var3.w ? zi9Var2.b() - 1 : cc6Var3.Q0();
            cc6Var = cc6Var3;
            yb6Var.e = true;
            cc6Var2 = cc6Var;
        }
        ac6 ac6Var = cc6Var2.p;
        ac6Var.f = ac6Var.j >= 0 ? 1 : -1;
        int[] iArr = cc6Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        cc6Var2.y0(zi9Var2, iArr);
        int j2 = cc6Var2.q.j() + Math.max(0, iArr[0]);
        int g = cc6Var2.q.g() + Math.max(0, iArr[1]);
        if (zi9Var2.g && (i6 = cc6Var2.y) != -1 && cc6Var2.A != Integer.MIN_VALUE && (m = cc6Var2.m(i6)) != null) {
            boolean z9 = cc6Var2.z;
            ju2 ju2Var9 = cc6Var2.q;
            if (z9) {
                i7 = ju2Var9.f() - cc6Var2.q.a(m);
                d2 = cc6Var2.A;
            } else {
                d2 = ju2Var9.d(m) - cc6Var2.q.j();
                i7 = cc6Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = yb6Var.d;
        boolean z11 = cc6Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        cc6Var2.Z0(yj2Var2, zi9Var2, yb6Var, i9);
        for (int r = cc6Var2.r() - 1; r >= 0; r--) {
            View q = cc6Var2.q(r);
            cj9 X = RecyclerView.X(q);
            if (X != null && !X.r()) {
                if (!X.h() || X.j() || cc6Var2.b.x.b) {
                    cc6Var2.q(r);
                    cc6Var2.a.z(r);
                    yj2Var2.j(q);
                    cc6Var2.b.f.v(X);
                } else {
                    cc6Var2.i0(r);
                    yj2Var2.i(X);
                }
            }
        }
        cc6Var2.p.l = cc6Var2.q.h() == 0 && cc6Var2.q.e() == 0;
        cc6Var2.p.getClass();
        cc6Var2.p.i = 0;
        boolean z12 = yb6Var.d;
        int i12 = yb6Var.b;
        if (z12) {
            cc6Var2.n1(i12, yb6Var.c);
            ac6 ac6Var2 = cc6Var2.p;
            ac6Var2.h = j2;
            cc6Var2.G0(yj2Var2, ac6Var2, zi9Var2, false);
            ac6 ac6Var3 = cc6Var2.p;
            i3 = ac6Var3.b;
            int i13 = ac6Var3.d;
            int i14 = ac6Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            cc6Var2.m1(yb6Var.b, yb6Var.c);
            ac6 ac6Var4 = cc6Var2.p;
            ac6Var4.h = g;
            ac6Var4.d += ac6Var4.e;
            cc6Var2.G0(yj2Var2, ac6Var4, zi9Var2, false);
            ac6 ac6Var5 = cc6Var2.p;
            i2 = ac6Var5.b;
            int i15 = ac6Var5.c;
            if (i15 > 0) {
                cc6Var2.n1(i13, i3);
                ac6 ac6Var6 = cc6Var2.p;
                ac6Var6.h = i15;
                cc6Var2.G0(yj2Var2, ac6Var6, zi9Var2, false);
                i3 = cc6Var2.p.b;
            }
        } else {
            cc6Var2.m1(i12, yb6Var.c);
            ac6 ac6Var7 = cc6Var2.p;
            ac6Var7.h = g;
            cc6Var2.G0(yj2Var2, ac6Var7, zi9Var2, false);
            ac6 ac6Var8 = cc6Var2.p;
            i2 = ac6Var8.b;
            int i16 = ac6Var8.d;
            int i17 = ac6Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            cc6Var2.n1(yb6Var.b, yb6Var.c);
            ac6 ac6Var9 = cc6Var2.p;
            ac6Var9.h = j2;
            ac6Var9.d += ac6Var9.e;
            cc6Var2.G0(yj2Var2, ac6Var9, zi9Var2, false);
            ac6 ac6Var10 = cc6Var2.p;
            i3 = ac6Var10.b;
            int i18 = ac6Var10.c;
            if (i18 > 0) {
                cc6Var2.m1(i16, i2);
                ac6 ac6Var11 = cc6Var2.p;
                ac6Var11.h = i18;
                cc6Var2.G0(yj2Var2, ac6Var11, zi9Var2, false);
                i2 = cc6Var2.p.b;
            }
        }
        if (cc6Var2.r() > 0) {
            if (cc6Var2.v ^ cc6Var2.w) {
                int R02 = cc6Var2.R0(i2, yj2Var2, zi9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = cc6Var2.S0(i4, yj2Var2, zi9Var2, false);
            } else {
                int S0 = cc6Var2.S0(i3, yj2Var2, zi9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = cc6Var2.R0(i5, yj2Var2, zi9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (zi9Var2.k && cc6Var2.r() != 0 && !zi9Var2.g && cc6Var2.x0()) {
            List list2 = (List) yj2Var2.f;
            int size = list2.size();
            int G = ni9.G(cc6Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                cj9 cj9Var = (cj9) list2.get(i19);
                boolean j3 = cj9Var.j();
                View view3 = cj9Var.a;
                if (!j3) {
                    boolean z13 = cj9Var.c() < G ? true : z;
                    boolean z14 = cc6Var2.v;
                    ju2 ju2Var10 = cc6Var2.q;
                    if (z13 != z14) {
                        i20 += ju2Var10.b(view3);
                    } else {
                        i21 += ju2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            cc6Var2.p.k = list2;
            if (i20 > 0) {
                cc6Var2.n1(ni9.G(cc6Var2.U0()), i3);
                ac6 ac6Var12 = cc6Var2.p;
                ac6Var12.h = i20;
                r5 = 0;
                ac6Var12.c = 0;
                ac6Var12.a(null);
                cc6Var2.G0(yj2Var2, cc6Var2.p, zi9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                cc6Var2.m1(ni9.G(cc6Var2.T0()), i2);
                ac6 ac6Var13 = cc6Var2.p;
                ac6Var13.h = i21;
                ac6Var13.c = r5;
                list = null;
                ac6Var13.a(null);
                cc6Var2.G0(yj2Var2, cc6Var2.p, zi9Var2, r5);
            } else {
                list = null;
            }
            cc6Var2.p.k = list;
        }
        if (zi9Var2.g) {
            yb6Var.c();
        } else {
            ju2 ju2Var11 = cc6Var2.q;
            ju2Var11.a = ju2Var11.k();
        }
        cc6Var2.s = cc6Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = ni9.G(view);
        int G2 = ni9.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        ju2 ju2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, ju2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, ju2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, ju2Var.d(view2));
        } else {
            g1(G2, ju2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // ni9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.n(str);
    }

    @Override // ni9
    public void b0(zi9 zi9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(yj2 yj2Var, ac6 ac6Var) {
        cj9 W;
        cj9 W2;
        if (!ac6Var.a || ac6Var.l) {
            return;
        }
        int i = ac6Var.g;
        int i2 = ac6Var.i;
        if (ac6Var.f != -1) {
            d1(yj2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (W2 = this.b.W(q)) != null && !W2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(yj2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (W = this.b.W(q2)) != null && !W.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                    c1(yj2Var, i4, i5);
                    return;
                }
            }
        }
    }

    public final void c1(yj2 yj2Var, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    h0(i, yj2Var);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, yj2Var);
                }
            }
        }
    }

    @Override // ni9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // ni9
    public final bc6 d0() {
        bc6 bc6Var = this.B;
        if (bc6Var != null) {
            bc6 bc6Var2 = new bc6();
            bc6Var2.a = bc6Var.a;
            bc6Var2.b = bc6Var.b;
            bc6Var2.c = bc6Var.c;
            return bc6Var2;
        }
        bc6 bc6Var3 = new bc6();
        if (r() <= 0) {
            bc6Var3.a = -1;
            return bc6Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        bc6Var3.c = z;
        if (z) {
            View T0 = T0();
            bc6Var3.b = this.q.f() - this.q.a(T0);
            bc6Var3.a = ((oi9) T0.getLayoutParams()).a();
            return bc6Var3;
        }
        View U0 = U0();
        bc6Var3.a = ni9.G(U0);
        bc6Var3.b = this.q.d(U0) - this.q.j();
        return bc6Var3;
    }

    public void d1(yj2 yj2Var, int i, int i2) {
        cj9 W;
        cj9 W2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (W = this.b.W(q)) != null && !W.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(yj2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (W2 = this.b.W(q2)) != null && !W2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(yj2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // ni9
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

    public final int f1(int i, yj2 yj2Var, zi9 zi9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, zi9Var);
        ac6 ac6Var = this.p;
        int G0 = G0(yj2Var, ac6Var, zi9Var, false) + ac6Var.g;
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

    @Override // ni9
    public int h(zi9 zi9Var) {
        return B0(zi9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        bc6 bc6Var = this.B;
        if (bc6Var != null) {
            bc6Var.a = -1;
        }
        k0();
    }

    @Override // ni9
    public int i(zi9 zi9Var) {
        return C0(zi9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        j48 j48Var;
        if (i != 0 && i != 1) {
            vi6.i(nu9.k(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                j48Var = new j48(this, (byte) 0);
            } else {
                if (i != 1) {
                    vi6.i("invalid orientation");
                    return;
                }
                j48Var = new j48(this, (byte) 1);
            }
            this.q = j48Var;
            this.C.a = j48Var;
            this.o = i;
            k0();
        }
    }

    @Override // ni9
    public int j(zi9 zi9Var) {
        return A0(zi9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // ni9
    public int k(zi9 zi9Var) {
        return B0(zi9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // ni9
    public int l(zi9 zi9Var) {
        return C0(zi9Var);
    }

    @Override // ni9
    public int l0(int i, yj2 yj2Var, zi9 zi9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, yj2Var, zi9Var);
    }

    public final void l1(int i, int i2, boolean z, zi9 zi9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(zi9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        ac6 ac6Var = this.p;
        int i3 = z2 ? max2 : max;
        ac6Var.h = i3;
        if (!z2) {
            max = max2;
        }
        ac6Var.i = max;
        if (z2) {
            ac6Var.h = this.q.g() + i3;
            View T0 = T0();
            ac6 ac6Var2 = this.p;
            ac6Var2.e = this.v ? -1 : 1;
            int G = ni9.G(T0);
            ac6 ac6Var3 = this.p;
            ac6Var2.d = G + ac6Var3.e;
            ac6Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            ac6 ac6Var4 = this.p;
            ac6Var4.h = this.q.j() + ac6Var4.h;
            ac6 ac6Var5 = this.p;
            ac6Var5.e = this.v ? 1 : -1;
            int G2 = ni9.G(U0);
            ac6 ac6Var6 = this.p;
            ac6Var5.d = G2 + ac6Var6.e;
            ac6Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        ac6 ac6Var7 = this.p;
        ac6Var7.c = i2;
        if (z) {
            ac6Var7.c = i2 - j;
        }
        ac6Var7.g = j;
    }

    @Override // ni9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        bc6 bc6Var = this.B;
        if (bc6Var != null) {
            bc6Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        ac6 ac6Var = this.p;
        ac6Var.e = this.v ? -1 : 1;
        ac6Var.d = i;
        ac6Var.f = 1;
        ac6Var.b = i2;
        ac6Var.g = TLObject.FLAG_31;
    }

    @Override // ni9
    public int n0(int i, yj2 yj2Var, zi9 zi9Var) {
        if (this.o) {
            return f1(i, yj2Var, zi9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        ac6 ac6Var = this.p;
        ac6Var.d = i;
        ac6Var.e = this.v ? 1 : -1;
        ac6Var.f = -1;
        ac6Var.b = i2;
        ac6Var.g = TLObject.FLAG_31;
    }

    @Override // ni9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(zi9 zi9Var, int[] iArr) {
        int i;
        int V0 = V0(zi9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(zi9 zi9Var, ac6 ac6Var, qo qoVar) {
        int i = ac6Var.d;
        if (i < 0 || i >= zi9Var.b()) {
            return;
        }
        qoVar.b(i, Math.max(0, ac6Var.g));
    }

    public cc6() {
        this(1, false);
    }

    public void Z0(yj2 yj2Var, zi9 zi9Var, yb6 yb6Var, int i) {
    }
}
