// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class ug6 extends nn9 {
    public int A;
    public tg6 B;
    public final qg6 C;
    public final rg6 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public sg6 p;
    public rv2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public ug6(int i, boolean z) {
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
        qg6 qg6Var = new qg6();
        qg6Var.c();
        this.C = qg6Var;
        this.D = new rg6();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(zn9 zn9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        rv2 rv2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || zn9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((on9) J0.getLayoutParams()).a() - ((on9) I0.getLayoutParams()).a()) + 1;
        }
        return Math.min(rv2Var.k(), rv2Var.a(I0) - rv2Var.d(J0));
    }

    public final int B0(zn9 zn9Var) {
        if (r() != 0) {
            F0();
            rv2 rv2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && zn9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (zn9Var.b() - Math.max(((on9) J0.getLayoutParams()).a(), ((on9) I0.getLayoutParams()).a())) - 1) : Math.max(0, Math.min(((on9) J0.getLayoutParams()).a(), ((on9) I0.getLayoutParams()).a()));
                if (z) {
                    return Math.round((max * (Math.abs(rv2Var.a(I0) - rv2Var.d(J0)) / (Math.abs(((on9) J0.getLayoutParams()).a() - ((on9) I0.getLayoutParams()).a()) + 1))) + (rv2Var.j() - rv2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(zn9 zn9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        rv2 rv2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || zn9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return zn9Var.b();
        }
        return (int) (((rv2Var.a(I0) - rv2Var.d(J0)) / (Math.abs(((on9) J0.getLayoutParams()).a() - ((on9) I0.getLayoutParams()).a()) + 1)) * zn9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < nn9.G(q(0))) != this.v ? -1 : 1;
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
            sg6 sg6Var = new sg6();
            sg6Var.a = true;
            sg6Var.h = 0;
            sg6Var.i = 0;
            sg6Var.k = null;
            this.p = sg6Var;
        }
    }

    public final int G0(bl2 bl2Var, sg6 sg6Var, zn9 zn9Var, boolean z) {
        int i = sg6Var.c;
        int i2 = sg6Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                sg6Var.g = i2 + i;
            }
            b1(bl2Var, sg6Var);
        }
        int i3 = sg6Var.c + sg6Var.h;
        while (true) {
            if ((!sg6Var.l && i3 <= 0) || !sg6Var.b(zn9Var)) {
                break;
            }
            rg6 rg6Var = this.D;
            rg6Var.a = 0;
            rg6Var.b = false;
            rg6Var.c = false;
            rg6Var.d = false;
            Y0(bl2Var, zn9Var, sg6Var, rg6Var);
            if (!rg6Var.b) {
                int i4 = sg6Var.b;
                int i5 = rg6Var.a;
                sg6Var.b = (sg6Var.f * i5) + i4;
                if (!rg6Var.c || sg6Var.k != null || !zn9Var.g) {
                    sg6Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = sg6Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    sg6Var.g = i7;
                    int i8 = sg6Var.c;
                    if (i8 < 0) {
                        sg6Var.g = i7 + i8;
                    }
                    b1(bl2Var, sg6Var);
                }
                if (z && rg6Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - sg6Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((on9) O0.getLayoutParams()).a();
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
        return ((on9) O0.getLayoutParams()).a();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((on9) O0.getLayoutParams()).a();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((on9) O0.getLayoutParams()).a();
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
        int i3 = v18.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.a(i, i2, i4, i3) : this.d.a(i, i2, i4, i3);
    }

    public View P0(bl2 bl2Var, zn9 zn9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = nn9.G(q);
            if (G >= 0 && G < i3) {
                if (((on9) q.getLayoutParams()).a.j()) {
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

    @Override // nn9
    public View Q(View view, int i, bl2 bl2Var, zn9 zn9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, zn9Var);
            sg6 sg6Var = this.p;
            sg6Var.g = TLObject.FLAG_31;
            sg6Var.a = false;
            G0(bl2Var, sg6Var, zn9Var, true);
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

    public final int R0(int i, bl2 bl2Var, zn9 zn9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, bl2Var, zn9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, bl2 bl2Var, zn9 zn9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, bl2Var, zn9Var);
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

    public int V0(zn9 zn9Var) {
        if (zn9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = c2d.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(bl2 bl2Var, zn9 zn9Var, sg6 sg6Var, rg6 rg6Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = sg6Var.c(bl2Var);
        if (c == null) {
            rg6Var.b = true;
            return;
        }
        on9 on9Var = (on9) c.getLayoutParams();
        List list = sg6Var.k;
        boolean z = this.v;
        int i5 = sg6Var.f;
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
        rg6Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = sg6Var.f;
            i3 = sg6Var.b;
            int i7 = rg6Var.a;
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
            int i9 = sg6Var.f;
            int i10 = sg6Var.b;
            int i11 = rg6Var.a;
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
        nn9.N(c, i2, i3, i4, i);
        if (on9Var.a.j() || on9Var.a.m()) {
            rg6Var.c = true;
        }
        rg6Var.d = c.hasFocusable();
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
    @Override // nn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(bl2 bl2Var, zn9 zn9Var) {
        View view;
        bl2 bl2Var2;
        View view2;
        View P0;
        ug6 ug6Var;
        int i;
        int d;
        ug6 ug6Var2;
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
        ug6 ug6Var3 = this;
        zn9 zn9Var2 = zn9Var;
        int i9 = -1;
        if (!(ug6Var3.B == null && ug6Var3.y == -1) && zn9Var2.b() == 0) {
            f0(bl2Var);
            return;
        }
        tg6 tg6Var = ug6Var3.B;
        if (tg6Var != null && (i8 = tg6Var.a) >= 0) {
            ug6Var3.y = i8;
        }
        ug6Var3.F0();
        boolean z = false;
        ug6Var3.p.a = false;
        ug6Var3.e1();
        RecyclerView recyclerView = ug6Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) ug6Var3.a.d).contains(view)) {
            view = null;
        }
        qg6 qg6Var = ug6Var3.C;
        if (qg6Var.e && ug6Var3.y == -1 && ug6Var3.B == null) {
            if (view != null && (ug6Var3.q.d(view) >= ug6Var3.q.f() || ug6Var3.q.a(view) <= ug6Var3.q.j())) {
                qg6Var.b(((on9) view.getLayoutParams()).a(), view);
            }
            bl2Var2 = bl2Var;
            ug6Var2 = ug6Var3;
        } else {
            qg6Var.c();
            qg6Var.d = ug6Var3.v ^ ug6Var3.w;
            if (!zn9Var2.g && (i = ug6Var3.y) != -1) {
                if (i < 0 || i >= zn9Var2.b()) {
                    ug6Var3.y = -1;
                    ug6Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = ug6Var3.y;
                    qg6Var.b = i10;
                    tg6 tg6Var2 = ug6Var3.B;
                    if (tg6Var2 != null && tg6Var2.a >= 0) {
                        boolean z2 = tg6Var2.c;
                        qg6Var.d = z2;
                        rv2 rv2Var = ug6Var3.q;
                        if (z2) {
                            qg6Var.c = rv2Var.f() - ug6Var3.B.b;
                        } else {
                            qg6Var.c = rv2Var.j() + ug6Var3.B.b;
                        }
                    } else if (ug6Var3.A == Integer.MIN_VALUE) {
                        View m2 = ug6Var3.m(i10);
                        if (m2 == null) {
                            if (ug6Var3.r() > 0) {
                                qg6Var.d = (ug6Var3.y < nn9.G(ug6Var3.q(0))) == ug6Var3.z;
                            }
                            qg6Var.a();
                        } else if (ug6Var3.q.b(m2) > ug6Var3.q.k()) {
                            qg6Var.a();
                        } else {
                            int d3 = ug6Var3.q.d(m2) - ug6Var3.q.j();
                            rv2 rv2Var2 = ug6Var3.q;
                            if (d3 < 0) {
                                qg6Var.c = rv2Var2.j();
                                qg6Var.d = false;
                            } else if (rv2Var2.f() - ug6Var3.q.a(m2) < 0) {
                                qg6Var.c = ug6Var3.q.f();
                                qg6Var.d = true;
                            } else {
                                boolean z3 = qg6Var.d;
                                rv2 rv2Var3 = ug6Var3.q;
                                if (z3) {
                                    int a = rv2Var3.a(m2);
                                    rv2 rv2Var4 = ug6Var3.q;
                                    d = (Integer.MIN_VALUE == rv2Var4.a ? 0 : rv2Var4.k() - rv2Var4.a) + a;
                                } else {
                                    d = rv2Var3.d(m2);
                                }
                                qg6Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = ug6Var3.z;
                        qg6Var.d = z4;
                        rv2 rv2Var5 = ug6Var3.q;
                        if (z4) {
                            qg6Var.c = rv2Var5.f() - ug6Var3.A;
                        } else {
                            qg6Var.c = rv2Var5.j() + ug6Var3.A;
                        }
                    }
                    bl2Var2 = bl2Var;
                    ug6Var = ug6Var3;
                    qg6Var.e = true;
                    ug6Var2 = ug6Var;
                }
            }
            if (ug6Var3.r() != 0) {
                RecyclerView recyclerView2 = ug6Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) ug6Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    on9 on9Var = (on9) view2.getLayoutParams();
                    if (!on9Var.a.j() && on9Var.a() >= 0 && on9Var.a() < zn9Var2.b()) {
                        qg6Var.b(((on9) view2.getLayoutParams()).a(), view2);
                        bl2Var2 = bl2Var;
                        ug6Var = ug6Var3;
                        qg6Var.e = true;
                        ug6Var2 = ug6Var;
                    }
                }
                if (ug6Var3.s == ug6Var3.w) {
                    boolean z5 = qg6Var.d;
                    boolean z6 = ug6Var3.v;
                    if (z5) {
                        P0 = z6 ? ug6Var3.P0(bl2Var, zn9Var2, 0, ug6Var3.r(), zn9Var2.b()) : P0(bl2Var, zn9Var, r() - 1, -1, zn9Var.b());
                        ug6Var3 = this;
                        bl2Var2 = bl2Var;
                        zn9Var2 = zn9Var;
                    } else if (z6) {
                        ug6 ug6Var4 = this;
                        bl2Var2 = bl2Var;
                        zn9Var2 = zn9Var;
                        P0 = ug6Var4.P0(bl2Var2, zn9Var2, r() - 1, -1, zn9Var.b());
                        ug6Var3 = ug6Var4;
                    } else {
                        ug6 ug6Var5 = this;
                        bl2Var2 = bl2Var;
                        zn9Var2 = zn9Var;
                        P0 = ug6Var5.P0(bl2Var2, zn9Var2, 0, r(), zn9Var.b());
                        ug6Var3 = ug6Var5;
                    }
                    if (P0 != null) {
                        int a2 = ((on9) P0.getLayoutParams()).a();
                        boolean z7 = qg6Var.d;
                        rv2 rv2Var6 = qg6Var.a;
                        if (z7) {
                            int a3 = rv2Var6.a(P0);
                            rv2 rv2Var7 = qg6Var.a;
                            qg6Var.c = (Integer.MIN_VALUE == rv2Var7.a ? 0 : rv2Var7.k() - rv2Var7.a) + a3;
                        } else {
                            qg6Var.c = rv2Var6.d(P0);
                        }
                        qg6Var.b = a2;
                        ug6Var = ug6Var3;
                        if (!zn9Var2.g) {
                            boolean x0 = ug6Var3.x0();
                            ug6Var = ug6Var3;
                            if (x0) {
                                if (ug6Var3.q.d(P0) < ug6Var3.q.f()) {
                                    int a4 = ug6Var3.q.a(P0);
                                    int j = ug6Var3.q.j();
                                    ug6Var = ug6Var3;
                                }
                                boolean z8 = qg6Var.d;
                                rv2 rv2Var8 = ug6Var3.q;
                                qg6Var.c = z8 ? rv2Var8.f() : rv2Var8.j();
                                ug6Var = ug6Var3;
                            }
                        }
                        qg6Var.e = true;
                        ug6Var2 = ug6Var;
                    }
                    qg6Var.a();
                    qg6Var.b = !ug6Var3.w ? zn9Var2.b() - 1 : ug6Var3.Q0();
                    ug6Var = ug6Var3;
                    qg6Var.e = true;
                    ug6Var2 = ug6Var;
                }
            }
            bl2Var2 = bl2Var;
            qg6Var.a();
            qg6Var.b = !ug6Var3.w ? zn9Var2.b() - 1 : ug6Var3.Q0();
            ug6Var = ug6Var3;
            qg6Var.e = true;
            ug6Var2 = ug6Var;
        }
        sg6 sg6Var = ug6Var2.p;
        sg6Var.f = sg6Var.j >= 0 ? 1 : -1;
        int[] iArr = ug6Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        ug6Var2.y0(zn9Var2, iArr);
        int j2 = ug6Var2.q.j() + Math.max(0, iArr[0]);
        int g = ug6Var2.q.g() + Math.max(0, iArr[1]);
        if (zn9Var2.g && (i6 = ug6Var2.y) != -1 && ug6Var2.A != Integer.MIN_VALUE && (m = ug6Var2.m(i6)) != null) {
            boolean z9 = ug6Var2.z;
            rv2 rv2Var9 = ug6Var2.q;
            if (z9) {
                i7 = rv2Var9.f() - ug6Var2.q.a(m);
                d2 = ug6Var2.A;
            } else {
                d2 = rv2Var9.d(m) - ug6Var2.q.j();
                i7 = ug6Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = qg6Var.d;
        boolean z11 = ug6Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        ug6Var2.Z0(bl2Var2, zn9Var2, qg6Var, i9);
        for (int r = ug6Var2.r() - 1; r >= 0; r--) {
            View q = ug6Var2.q(r);
            co9 X = RecyclerView.X(q);
            if (X != null && !X.r()) {
                if (!X.h() || X.j() || ug6Var2.b.x.b) {
                    ug6Var2.q(r);
                    ug6Var2.a.w(r);
                    bl2Var2.j(q);
                    ug6Var2.b.f.H(X);
                } else {
                    ug6Var2.i0(r);
                    bl2Var2.i(X);
                }
            }
        }
        ug6Var2.p.l = ug6Var2.q.h() == 0 && ug6Var2.q.e() == 0;
        ug6Var2.p.getClass();
        ug6Var2.p.i = 0;
        boolean z12 = qg6Var.d;
        int i12 = qg6Var.b;
        if (z12) {
            ug6Var2.n1(i12, qg6Var.c);
            sg6 sg6Var2 = ug6Var2.p;
            sg6Var2.h = j2;
            ug6Var2.G0(bl2Var2, sg6Var2, zn9Var2, false);
            sg6 sg6Var3 = ug6Var2.p;
            i3 = sg6Var3.b;
            int i13 = sg6Var3.d;
            int i14 = sg6Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            ug6Var2.m1(qg6Var.b, qg6Var.c);
            sg6 sg6Var4 = ug6Var2.p;
            sg6Var4.h = g;
            sg6Var4.d += sg6Var4.e;
            ug6Var2.G0(bl2Var2, sg6Var4, zn9Var2, false);
            sg6 sg6Var5 = ug6Var2.p;
            i2 = sg6Var5.b;
            int i15 = sg6Var5.c;
            if (i15 > 0) {
                ug6Var2.n1(i13, i3);
                sg6 sg6Var6 = ug6Var2.p;
                sg6Var6.h = i15;
                ug6Var2.G0(bl2Var2, sg6Var6, zn9Var2, false);
                i3 = ug6Var2.p.b;
            }
        } else {
            ug6Var2.m1(i12, qg6Var.c);
            sg6 sg6Var7 = ug6Var2.p;
            sg6Var7.h = g;
            ug6Var2.G0(bl2Var2, sg6Var7, zn9Var2, false);
            sg6 sg6Var8 = ug6Var2.p;
            i2 = sg6Var8.b;
            int i16 = sg6Var8.d;
            int i17 = sg6Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            ug6Var2.n1(qg6Var.b, qg6Var.c);
            sg6 sg6Var9 = ug6Var2.p;
            sg6Var9.h = j2;
            sg6Var9.d += sg6Var9.e;
            ug6Var2.G0(bl2Var2, sg6Var9, zn9Var2, false);
            sg6 sg6Var10 = ug6Var2.p;
            i3 = sg6Var10.b;
            int i18 = sg6Var10.c;
            if (i18 > 0) {
                ug6Var2.m1(i16, i2);
                sg6 sg6Var11 = ug6Var2.p;
                sg6Var11.h = i18;
                ug6Var2.G0(bl2Var2, sg6Var11, zn9Var2, false);
                i2 = ug6Var2.p.b;
            }
        }
        if (ug6Var2.r() > 0) {
            if (ug6Var2.v ^ ug6Var2.w) {
                int R02 = ug6Var2.R0(i2, bl2Var2, zn9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = ug6Var2.S0(i4, bl2Var2, zn9Var2, false);
            } else {
                int S0 = ug6Var2.S0(i3, bl2Var2, zn9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = ug6Var2.R0(i5, bl2Var2, zn9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (zn9Var2.k && ug6Var2.r() != 0 && !zn9Var2.g && ug6Var2.x0()) {
            List list2 = (List) bl2Var2.f;
            int size = list2.size();
            int G = nn9.G(ug6Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                co9 co9Var = (co9) list2.get(i19);
                boolean j3 = co9Var.j();
                View view3 = co9Var.a;
                if (!j3) {
                    boolean z13 = co9Var.c() < G ? true : z;
                    boolean z14 = ug6Var2.v;
                    rv2 rv2Var10 = ug6Var2.q;
                    if (z13 != z14) {
                        i20 += rv2Var10.b(view3);
                    } else {
                        i21 += rv2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            ug6Var2.p.k = list2;
            if (i20 > 0) {
                ug6Var2.n1(nn9.G(ug6Var2.U0()), i3);
                sg6 sg6Var12 = ug6Var2.p;
                sg6Var12.h = i20;
                r5 = 0;
                sg6Var12.c = 0;
                sg6Var12.a(null);
                ug6Var2.G0(bl2Var2, ug6Var2.p, zn9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                ug6Var2.m1(nn9.G(ug6Var2.T0()), i2);
                sg6 sg6Var13 = ug6Var2.p;
                sg6Var13.h = i21;
                sg6Var13.c = r5;
                list = null;
                sg6Var13.a(null);
                ug6Var2.G0(bl2Var2, ug6Var2.p, zn9Var2, r5);
            } else {
                list = null;
            }
            ug6Var2.p.k = list;
        }
        if (zn9Var2.g) {
            qg6Var.c();
        } else {
            rv2 rv2Var11 = ug6Var2.q;
            rv2Var11.a = rv2Var11.k();
        }
        ug6Var2.s = ug6Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = nn9.G(view);
        int G2 = nn9.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        rv2 rv2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, rv2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, rv2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, rv2Var.d(view2));
        } else {
            g1(G2, rv2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // nn9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.n(str);
    }

    @Override // nn9
    public void b0(zn9 zn9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(bl2 bl2Var, sg6 sg6Var) {
        co9 W;
        co9 W2;
        if (!sg6Var.a || sg6Var.l) {
            return;
        }
        int i = sg6Var.g;
        int i2 = sg6Var.i;
        if (sg6Var.f != -1) {
            d1(bl2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (W2 = this.b.W(q)) != null && !W2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(bl2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (W = this.b.W(q2)) != null && !W.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                    c1(bl2Var, i4, i5);
                    return;
                }
            }
        }
    }

    public final void c1(bl2 bl2Var, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    h0(i, bl2Var);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, bl2Var);
                }
            }
        }
    }

    @Override // nn9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // nn9
    public final tg6 d0() {
        tg6 tg6Var = this.B;
        if (tg6Var != null) {
            tg6 tg6Var2 = new tg6();
            tg6Var2.a = tg6Var.a;
            tg6Var2.b = tg6Var.b;
            tg6Var2.c = tg6Var.c;
            return tg6Var2;
        }
        tg6 tg6Var3 = new tg6();
        if (r() <= 0) {
            tg6Var3.a = -1;
            return tg6Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        tg6Var3.c = z;
        if (z) {
            View T0 = T0();
            tg6Var3.b = this.q.f() - this.q.a(T0);
            tg6Var3.a = ((on9) T0.getLayoutParams()).a();
            return tg6Var3;
        }
        View U0 = U0();
        tg6Var3.a = nn9.G(U0);
        tg6Var3.b = this.q.d(U0) - this.q.j();
        return tg6Var3;
    }

    public void d1(bl2 bl2Var, int i, int i2) {
        co9 W;
        co9 W2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (W = this.b.W(q)) != null && !W.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(bl2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (W2 = this.b.W(q2)) != null && !W2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(bl2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // nn9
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

    public final int f1(int i, bl2 bl2Var, zn9 zn9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, zn9Var);
        sg6 sg6Var = this.p;
        int G0 = G0(bl2Var, sg6Var, zn9Var, false) + sg6Var.g;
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

    @Override // nn9
    public int h(zn9 zn9Var) {
        return B0(zn9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        tg6 tg6Var = this.B;
        if (tg6Var != null) {
            tg6Var.a = -1;
        }
        k0();
    }

    @Override // nn9
    public int i(zn9 zn9Var) {
        return C0(zn9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        h98 h98Var;
        if (i != 0 && i != 1) {
            nn6.k(le9.l(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                h98Var = new h98(this, (byte) 0);
            } else {
                if (i != 1) {
                    nn6.k("invalid orientation");
                    return;
                }
                h98Var = new h98(this, (byte) 1);
            }
            this.q = h98Var;
            this.C.a = h98Var;
            this.o = i;
            k0();
        }
    }

    @Override // nn9
    public int j(zn9 zn9Var) {
        return A0(zn9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // nn9
    public int k(zn9 zn9Var) {
        return B0(zn9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // nn9
    public int l(zn9 zn9Var) {
        return C0(zn9Var);
    }

    @Override // nn9
    public int l0(int i, bl2 bl2Var, zn9 zn9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, bl2Var, zn9Var);
    }

    public final void l1(int i, int i2, boolean z, zn9 zn9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(zn9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        sg6 sg6Var = this.p;
        int i3 = z2 ? max2 : max;
        sg6Var.h = i3;
        if (!z2) {
            max = max2;
        }
        sg6Var.i = max;
        if (z2) {
            sg6Var.h = this.q.g() + i3;
            View T0 = T0();
            sg6 sg6Var2 = this.p;
            sg6Var2.e = this.v ? -1 : 1;
            int G = nn9.G(T0);
            sg6 sg6Var3 = this.p;
            sg6Var2.d = G + sg6Var3.e;
            sg6Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            sg6 sg6Var4 = this.p;
            sg6Var4.h = this.q.j() + sg6Var4.h;
            sg6 sg6Var5 = this.p;
            sg6Var5.e = this.v ? 1 : -1;
            int G2 = nn9.G(U0);
            sg6 sg6Var6 = this.p;
            sg6Var5.d = G2 + sg6Var6.e;
            sg6Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        sg6 sg6Var7 = this.p;
        sg6Var7.c = i2;
        if (z) {
            sg6Var7.c = i2 - j;
        }
        sg6Var7.g = j;
    }

    @Override // nn9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        tg6 tg6Var = this.B;
        if (tg6Var != null) {
            tg6Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        sg6 sg6Var = this.p;
        sg6Var.e = this.v ? -1 : 1;
        sg6Var.d = i;
        sg6Var.f = 1;
        sg6Var.b = i2;
        sg6Var.g = TLObject.FLAG_31;
    }

    @Override // nn9
    public int n0(int i, bl2 bl2Var, zn9 zn9Var) {
        if (this.o) {
            return f1(i, bl2Var, zn9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        sg6 sg6Var = this.p;
        sg6Var.d = i;
        sg6Var.e = this.v ? 1 : -1;
        sg6Var.f = -1;
        sg6Var.b = i2;
        sg6Var.g = TLObject.FLAG_31;
    }

    @Override // nn9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(zn9 zn9Var, int[] iArr) {
        int i;
        int V0 = V0(zn9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(zn9 zn9Var, sg6 sg6Var, ro roVar) {
        int i = sg6Var.d;
        if (i < 0 || i >= zn9Var.b()) {
            return;
        }
        roVar.b(i, Math.max(0, sg6Var.g));
    }

    public ug6() {
        this(1, false);
    }

    public void Z0(bl2 bl2Var, zn9 zn9Var, qg6 qg6Var, int i) {
    }
}
