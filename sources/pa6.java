// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class pa6 extends kf9 {
    public int A;
    public oa6 B;
    public final la6 C;
    public final ma6 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public na6 p;
    public zt2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public pa6(int i, boolean z) {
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
        la6 la6Var = new la6();
        la6Var.c();
        this.C = la6Var;
        this.D = new ma6();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(wf9 wf9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        zt2 zt2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || wf9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((lf9) J0.getLayoutParams()).b() - ((lf9) I0.getLayoutParams()).b()) + 1;
        }
        return Math.min(zt2Var.k(), zt2Var.a(I0) - zt2Var.d(J0));
    }

    public final int B0(wf9 wf9Var) {
        if (r() != 0) {
            F0();
            zt2 zt2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && wf9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (wf9Var.b() - Math.max(((lf9) J0.getLayoutParams()).b(), ((lf9) I0.getLayoutParams()).b())) - 1) : Math.max(0, Math.min(((lf9) J0.getLayoutParams()).b(), ((lf9) I0.getLayoutParams()).b()));
                if (z) {
                    return Math.round((max * (Math.abs(zt2Var.a(I0) - zt2Var.d(J0)) / (Math.abs(((lf9) J0.getLayoutParams()).b() - ((lf9) I0.getLayoutParams()).b()) + 1))) + (zt2Var.j() - zt2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(wf9 wf9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        zt2 zt2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || wf9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return wf9Var.b();
        }
        return (int) (((zt2Var.a(I0) - zt2Var.d(J0)) / (Math.abs(((lf9) J0.getLayoutParams()).b() - ((lf9) I0.getLayoutParams()).b()) + 1)) * wf9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < kf9.G(q(0))) != this.v ? -1 : 1;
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
            na6 na6Var = new na6();
            na6Var.a = true;
            na6Var.h = 0;
            na6Var.i = 0;
            na6Var.k = null;
            this.p = na6Var;
        }
    }

    public final int G0(mj2 mj2Var, na6 na6Var, wf9 wf9Var, boolean z) {
        int i = na6Var.c;
        int i2 = na6Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                na6Var.g = i2 + i;
            }
            b1(mj2Var, na6Var);
        }
        int i3 = na6Var.c + na6Var.h;
        while (true) {
            if ((!na6Var.l && i3 <= 0) || !na6Var.b(wf9Var)) {
                break;
            }
            ma6 ma6Var = this.D;
            ma6Var.a = 0;
            ma6Var.b = false;
            ma6Var.c = false;
            ma6Var.d = false;
            Y0(mj2Var, wf9Var, na6Var, ma6Var);
            if (!ma6Var.b) {
                int i4 = na6Var.b;
                int i5 = ma6Var.a;
                na6Var.b = (na6Var.f * i5) + i4;
                if (!ma6Var.c || na6Var.k != null || !wf9Var.g) {
                    na6Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = na6Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    na6Var.g = i7;
                    int i8 = na6Var.c;
                    if (i8 < 0) {
                        na6Var.g = i7 + i8;
                    }
                    b1(mj2Var, na6Var);
                }
                if (z && ma6Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - na6Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((lf9) O0.getLayoutParams()).b();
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
        return ((lf9) O0.getLayoutParams()).b();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((lf9) O0.getLayoutParams()).b();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((lf9) O0.getLayoutParams()).b();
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
        int i3 = ru7.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.a(i, i2, i4, i3) : this.d.a(i, i2, i4, i3);
    }

    public View P0(mj2 mj2Var, wf9 wf9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = kf9.G(q);
            if (G >= 0 && G < i3) {
                if (((lf9) q.getLayoutParams()).a.j()) {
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

    @Override // kf9
    public View Q(View view, int i, mj2 mj2Var, wf9 wf9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, wf9Var);
            na6 na6Var = this.p;
            na6Var.g = TLObject.FLAG_31;
            na6Var.a = false;
            G0(mj2Var, na6Var, wf9Var, true);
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

    public final int R0(int i, mj2 mj2Var, wf9 wf9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, mj2Var, wf9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, mj2 mj2Var, wf9 wf9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, mj2Var, wf9Var);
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

    public int V0(wf9 wf9Var) {
        if (wf9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = qpc.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(mj2 mj2Var, wf9 wf9Var, na6 na6Var, ma6 ma6Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = na6Var.c(mj2Var);
        if (c == null) {
            ma6Var.b = true;
            return;
        }
        lf9 lf9Var = (lf9) c.getLayoutParams();
        List list = na6Var.k;
        boolean z = this.v;
        int i5 = na6Var.f;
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
        ma6Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = na6Var.f;
            i3 = na6Var.b;
            int i7 = ma6Var.a;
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
            int i9 = na6Var.f;
            int i10 = na6Var.b;
            int i11 = ma6Var.a;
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
        kf9.N(c, i2, i3, i4, i);
        if (lf9Var.a.j() || lf9Var.a.m()) {
            ma6Var.c = true;
        }
        ma6Var.d = c.hasFocusable();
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
    @Override // kf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(mj2 mj2Var, wf9 wf9Var) {
        View view;
        mj2 mj2Var2;
        View view2;
        View P0;
        pa6 pa6Var;
        int i;
        int d;
        pa6 pa6Var2;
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
        pa6 pa6Var3 = this;
        wf9 wf9Var2 = wf9Var;
        int i9 = -1;
        if (!(pa6Var3.B == null && pa6Var3.y == -1) && wf9Var2.b() == 0) {
            f0(mj2Var);
            return;
        }
        oa6 oa6Var = pa6Var3.B;
        if (oa6Var != null && (i8 = oa6Var.a) >= 0) {
            pa6Var3.y = i8;
        }
        pa6Var3.F0();
        boolean z = false;
        pa6Var3.p.a = false;
        pa6Var3.e1();
        RecyclerView recyclerView = pa6Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) pa6Var3.a.d).contains(view)) {
            view = null;
        }
        la6 la6Var = pa6Var3.C;
        if (la6Var.e && pa6Var3.y == -1 && pa6Var3.B == null) {
            if (view != null && (pa6Var3.q.d(view) >= pa6Var3.q.f() || pa6Var3.q.a(view) <= pa6Var3.q.j())) {
                la6Var.b(((lf9) view.getLayoutParams()).b(), view);
            }
            mj2Var2 = mj2Var;
            pa6Var2 = pa6Var3;
        } else {
            la6Var.c();
            la6Var.d = pa6Var3.v ^ pa6Var3.w;
            if (!wf9Var2.g && (i = pa6Var3.y) != -1) {
                if (i < 0 || i >= wf9Var2.b()) {
                    pa6Var3.y = -1;
                    pa6Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = pa6Var3.y;
                    la6Var.b = i10;
                    oa6 oa6Var2 = pa6Var3.B;
                    if (oa6Var2 != null && oa6Var2.a >= 0) {
                        boolean z2 = oa6Var2.c;
                        la6Var.d = z2;
                        zt2 zt2Var = pa6Var3.q;
                        if (z2) {
                            la6Var.c = zt2Var.f() - pa6Var3.B.b;
                        } else {
                            la6Var.c = zt2Var.j() + pa6Var3.B.b;
                        }
                    } else if (pa6Var3.A == Integer.MIN_VALUE) {
                        View m2 = pa6Var3.m(i10);
                        if (m2 == null) {
                            if (pa6Var3.r() > 0) {
                                la6Var.d = (pa6Var3.y < kf9.G(pa6Var3.q(0))) == pa6Var3.z;
                            }
                            la6Var.a();
                        } else if (pa6Var3.q.b(m2) > pa6Var3.q.k()) {
                            la6Var.a();
                        } else {
                            int d3 = pa6Var3.q.d(m2) - pa6Var3.q.j();
                            zt2 zt2Var2 = pa6Var3.q;
                            if (d3 < 0) {
                                la6Var.c = zt2Var2.j();
                                la6Var.d = false;
                            } else if (zt2Var2.f() - pa6Var3.q.a(m2) < 0) {
                                la6Var.c = pa6Var3.q.f();
                                la6Var.d = true;
                            } else {
                                boolean z3 = la6Var.d;
                                zt2 zt2Var3 = pa6Var3.q;
                                if (z3) {
                                    int a = zt2Var3.a(m2);
                                    zt2 zt2Var4 = pa6Var3.q;
                                    d = (Integer.MIN_VALUE == zt2Var4.a ? 0 : zt2Var4.k() - zt2Var4.a) + a;
                                } else {
                                    d = zt2Var3.d(m2);
                                }
                                la6Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = pa6Var3.z;
                        la6Var.d = z4;
                        zt2 zt2Var5 = pa6Var3.q;
                        if (z4) {
                            la6Var.c = zt2Var5.f() - pa6Var3.A;
                        } else {
                            la6Var.c = zt2Var5.j() + pa6Var3.A;
                        }
                    }
                    mj2Var2 = mj2Var;
                    pa6Var = pa6Var3;
                    la6Var.e = true;
                    pa6Var2 = pa6Var;
                }
            }
            if (pa6Var3.r() != 0) {
                RecyclerView recyclerView2 = pa6Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) pa6Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    lf9 lf9Var = (lf9) view2.getLayoutParams();
                    if (!lf9Var.a.j() && lf9Var.b() >= 0 && lf9Var.b() < wf9Var2.b()) {
                        la6Var.b(((lf9) view2.getLayoutParams()).b(), view2);
                        mj2Var2 = mj2Var;
                        pa6Var = pa6Var3;
                        la6Var.e = true;
                        pa6Var2 = pa6Var;
                    }
                }
                if (pa6Var3.s == pa6Var3.w) {
                    boolean z5 = la6Var.d;
                    boolean z6 = pa6Var3.v;
                    if (z5) {
                        P0 = z6 ? pa6Var3.P0(mj2Var, wf9Var2, 0, pa6Var3.r(), wf9Var2.b()) : P0(mj2Var, wf9Var, r() - 1, -1, wf9Var.b());
                        pa6Var3 = this;
                        mj2Var2 = mj2Var;
                        wf9Var2 = wf9Var;
                    } else if (z6) {
                        pa6 pa6Var4 = this;
                        mj2Var2 = mj2Var;
                        wf9Var2 = wf9Var;
                        P0 = pa6Var4.P0(mj2Var2, wf9Var2, r() - 1, -1, wf9Var.b());
                        pa6Var3 = pa6Var4;
                    } else {
                        pa6 pa6Var5 = this;
                        mj2Var2 = mj2Var;
                        wf9Var2 = wf9Var;
                        P0 = pa6Var5.P0(mj2Var2, wf9Var2, 0, r(), wf9Var.b());
                        pa6Var3 = pa6Var5;
                    }
                    if (P0 != null) {
                        int b = ((lf9) P0.getLayoutParams()).b();
                        boolean z7 = la6Var.d;
                        zt2 zt2Var6 = la6Var.a;
                        if (z7) {
                            int a2 = zt2Var6.a(P0);
                            zt2 zt2Var7 = la6Var.a;
                            la6Var.c = (Integer.MIN_VALUE == zt2Var7.a ? 0 : zt2Var7.k() - zt2Var7.a) + a2;
                        } else {
                            la6Var.c = zt2Var6.d(P0);
                        }
                        la6Var.b = b;
                        pa6Var = pa6Var3;
                        if (!wf9Var2.g) {
                            boolean x0 = pa6Var3.x0();
                            pa6Var = pa6Var3;
                            if (x0) {
                                if (pa6Var3.q.d(P0) < pa6Var3.q.f()) {
                                    int a3 = pa6Var3.q.a(P0);
                                    int j = pa6Var3.q.j();
                                    pa6Var = pa6Var3;
                                }
                                boolean z8 = la6Var.d;
                                zt2 zt2Var8 = pa6Var3.q;
                                la6Var.c = z8 ? zt2Var8.f() : zt2Var8.j();
                                pa6Var = pa6Var3;
                            }
                        }
                        la6Var.e = true;
                        pa6Var2 = pa6Var;
                    }
                    la6Var.a();
                    la6Var.b = !pa6Var3.w ? wf9Var2.b() - 1 : pa6Var3.Q0();
                    pa6Var = pa6Var3;
                    la6Var.e = true;
                    pa6Var2 = pa6Var;
                }
            }
            mj2Var2 = mj2Var;
            la6Var.a();
            la6Var.b = !pa6Var3.w ? wf9Var2.b() - 1 : pa6Var3.Q0();
            pa6Var = pa6Var3;
            la6Var.e = true;
            pa6Var2 = pa6Var;
        }
        na6 na6Var = pa6Var2.p;
        na6Var.f = na6Var.j >= 0 ? 1 : -1;
        int[] iArr = pa6Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        pa6Var2.y0(wf9Var2, iArr);
        int j2 = pa6Var2.q.j() + Math.max(0, iArr[0]);
        int g = pa6Var2.q.g() + Math.max(0, iArr[1]);
        if (wf9Var2.g && (i6 = pa6Var2.y) != -1 && pa6Var2.A != Integer.MIN_VALUE && (m = pa6Var2.m(i6)) != null) {
            boolean z9 = pa6Var2.z;
            zt2 zt2Var9 = pa6Var2.q;
            if (z9) {
                i7 = zt2Var9.f() - pa6Var2.q.a(m);
                d2 = pa6Var2.A;
            } else {
                d2 = zt2Var9.d(m) - pa6Var2.q.j();
                i7 = pa6Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = la6Var.d;
        boolean z11 = pa6Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        pa6Var2.Z0(mj2Var2, wf9Var2, la6Var, i9);
        for (int r = pa6Var2.r() - 1; r >= 0; r--) {
            View q = pa6Var2.q(r);
            zf9 V = RecyclerView.V(q);
            if (V != null && !V.r()) {
                if (!V.h() || V.j() || pa6Var2.b.x.b) {
                    pa6Var2.q(r);
                    pa6Var2.a.B(r);
                    mj2Var2.j(q);
                    pa6Var2.b.f.u(V);
                } else {
                    pa6Var2.i0(r);
                    mj2Var2.i(V);
                }
            }
        }
        pa6Var2.p.l = pa6Var2.q.h() == 0 && pa6Var2.q.e() == 0;
        pa6Var2.p.getClass();
        pa6Var2.p.i = 0;
        boolean z12 = la6Var.d;
        int i12 = la6Var.b;
        if (z12) {
            pa6Var2.n1(i12, la6Var.c);
            na6 na6Var2 = pa6Var2.p;
            na6Var2.h = j2;
            pa6Var2.G0(mj2Var2, na6Var2, wf9Var2, false);
            na6 na6Var3 = pa6Var2.p;
            i3 = na6Var3.b;
            int i13 = na6Var3.d;
            int i14 = na6Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            pa6Var2.m1(la6Var.b, la6Var.c);
            na6 na6Var4 = pa6Var2.p;
            na6Var4.h = g;
            na6Var4.d += na6Var4.e;
            pa6Var2.G0(mj2Var2, na6Var4, wf9Var2, false);
            na6 na6Var5 = pa6Var2.p;
            i2 = na6Var5.b;
            int i15 = na6Var5.c;
            if (i15 > 0) {
                pa6Var2.n1(i13, i3);
                na6 na6Var6 = pa6Var2.p;
                na6Var6.h = i15;
                pa6Var2.G0(mj2Var2, na6Var6, wf9Var2, false);
                i3 = pa6Var2.p.b;
            }
        } else {
            pa6Var2.m1(i12, la6Var.c);
            na6 na6Var7 = pa6Var2.p;
            na6Var7.h = g;
            pa6Var2.G0(mj2Var2, na6Var7, wf9Var2, false);
            na6 na6Var8 = pa6Var2.p;
            i2 = na6Var8.b;
            int i16 = na6Var8.d;
            int i17 = na6Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            pa6Var2.n1(la6Var.b, la6Var.c);
            na6 na6Var9 = pa6Var2.p;
            na6Var9.h = j2;
            na6Var9.d += na6Var9.e;
            pa6Var2.G0(mj2Var2, na6Var9, wf9Var2, false);
            na6 na6Var10 = pa6Var2.p;
            i3 = na6Var10.b;
            int i18 = na6Var10.c;
            if (i18 > 0) {
                pa6Var2.m1(i16, i2);
                na6 na6Var11 = pa6Var2.p;
                na6Var11.h = i18;
                pa6Var2.G0(mj2Var2, na6Var11, wf9Var2, false);
                i2 = pa6Var2.p.b;
            }
        }
        if (pa6Var2.r() > 0) {
            if (pa6Var2.v ^ pa6Var2.w) {
                int R02 = pa6Var2.R0(i2, mj2Var2, wf9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = pa6Var2.S0(i4, mj2Var2, wf9Var2, false);
            } else {
                int S0 = pa6Var2.S0(i3, mj2Var2, wf9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = pa6Var2.R0(i5, mj2Var2, wf9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (wf9Var2.k && pa6Var2.r() != 0 && !wf9Var2.g && pa6Var2.x0()) {
            List list2 = (List) mj2Var2.f;
            int size = list2.size();
            int G = kf9.G(pa6Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                zf9 zf9Var = (zf9) list2.get(i19);
                boolean j3 = zf9Var.j();
                View view3 = zf9Var.a;
                if (!j3) {
                    boolean z13 = zf9Var.c() < G ? true : z;
                    boolean z14 = pa6Var2.v;
                    zt2 zt2Var10 = pa6Var2.q;
                    if (z13 != z14) {
                        i20 += zt2Var10.b(view3);
                    } else {
                        i21 += zt2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            pa6Var2.p.k = list2;
            if (i20 > 0) {
                pa6Var2.n1(kf9.G(pa6Var2.U0()), i3);
                na6 na6Var12 = pa6Var2.p;
                na6Var12.h = i20;
                r5 = 0;
                na6Var12.c = 0;
                na6Var12.a(null);
                pa6Var2.G0(mj2Var2, pa6Var2.p, wf9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                pa6Var2.m1(kf9.G(pa6Var2.T0()), i2);
                na6 na6Var13 = pa6Var2.p;
                na6Var13.h = i21;
                na6Var13.c = r5;
                list = null;
                na6Var13.a(null);
                pa6Var2.G0(mj2Var2, pa6Var2.p, wf9Var2, r5);
            } else {
                list = null;
            }
            pa6Var2.p.k = list;
        }
        if (wf9Var2.g) {
            la6Var.c();
        } else {
            zt2 zt2Var11 = pa6Var2.q;
            zt2Var11.a = zt2Var11.k();
        }
        pa6Var2.s = pa6Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = kf9.G(view);
        int G2 = kf9.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        zt2 zt2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, zt2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, zt2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, zt2Var.d(view2));
        } else {
            g1(G2, zt2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // kf9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.l(str);
    }

    @Override // kf9
    public void b0(wf9 wf9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(mj2 mj2Var, na6 na6Var) {
        zf9 U;
        zf9 U2;
        if (!na6Var.a || na6Var.l) {
            return;
        }
        int i = na6Var.g;
        int i2 = na6Var.i;
        if (na6Var.f != -1) {
            d1(mj2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (U2 = this.b.U(q)) != null && !U2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(mj2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (U = this.b.U(q2)) != null && !U.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                    c1(mj2Var, i4, i5);
                    return;
                }
            }
        }
    }

    public final void c1(mj2 mj2Var, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    h0(i, mj2Var);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, mj2Var);
                }
            }
        }
    }

    @Override // kf9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // kf9
    public final oa6 d0() {
        oa6 oa6Var = this.B;
        if (oa6Var != null) {
            oa6 oa6Var2 = new oa6();
            oa6Var2.a = oa6Var.a;
            oa6Var2.b = oa6Var.b;
            oa6Var2.c = oa6Var.c;
            return oa6Var2;
        }
        oa6 oa6Var3 = new oa6();
        if (r() <= 0) {
            oa6Var3.a = -1;
            return oa6Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        oa6Var3.c = z;
        if (z) {
            View T0 = T0();
            oa6Var3.b = this.q.f() - this.q.a(T0);
            oa6Var3.a = ((lf9) T0.getLayoutParams()).b();
            return oa6Var3;
        }
        View U0 = U0();
        oa6Var3.a = kf9.G(U0);
        oa6Var3.b = this.q.d(U0) - this.q.j();
        return oa6Var3;
    }

    public void d1(mj2 mj2Var, int i, int i2) {
        zf9 U;
        zf9 U2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (U = this.b.U(q)) != null && !U.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(mj2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (U2 = this.b.U(q2)) != null && !U2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(mj2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // kf9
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

    public final int f1(int i, mj2 mj2Var, wf9 wf9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, wf9Var);
        na6 na6Var = this.p;
        int G0 = G0(mj2Var, na6Var, wf9Var, false) + na6Var.g;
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

    @Override // kf9
    public int h(wf9 wf9Var) {
        return B0(wf9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        oa6 oa6Var = this.B;
        if (oa6Var != null) {
            oa6Var.a = -1;
        }
        k0();
    }

    @Override // kf9
    public int i(wf9 wf9Var) {
        return C0(wf9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        n18 n18Var;
        if (i != 0 && i != 1) {
            ih6.i(gp9.k(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                n18Var = new n18(this, (byte) 0);
            } else {
                if (i != 1) {
                    ih6.i("invalid orientation");
                    return;
                }
                n18Var = new n18(this, (byte) 1);
            }
            this.q = n18Var;
            this.C.a = n18Var;
            this.o = i;
            k0();
        }
    }

    @Override // kf9
    public int j(wf9 wf9Var) {
        return A0(wf9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // kf9
    public int k(wf9 wf9Var) {
        return B0(wf9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // kf9
    public int l(wf9 wf9Var) {
        return C0(wf9Var);
    }

    @Override // kf9
    public int l0(int i, mj2 mj2Var, wf9 wf9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, mj2Var, wf9Var);
    }

    public final void l1(int i, int i2, boolean z, wf9 wf9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(wf9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        na6 na6Var = this.p;
        int i3 = z2 ? max2 : max;
        na6Var.h = i3;
        if (!z2) {
            max = max2;
        }
        na6Var.i = max;
        if (z2) {
            na6Var.h = this.q.g() + i3;
            View T0 = T0();
            na6 na6Var2 = this.p;
            na6Var2.e = this.v ? -1 : 1;
            int G = kf9.G(T0);
            na6 na6Var3 = this.p;
            na6Var2.d = G + na6Var3.e;
            na6Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            na6 na6Var4 = this.p;
            na6Var4.h = this.q.j() + na6Var4.h;
            na6 na6Var5 = this.p;
            na6Var5.e = this.v ? 1 : -1;
            int G2 = kf9.G(U0);
            na6 na6Var6 = this.p;
            na6Var5.d = G2 + na6Var6.e;
            na6Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        na6 na6Var7 = this.p;
        na6Var7.c = i2;
        if (z) {
            na6Var7.c = i2 - j;
        }
        na6Var7.g = j;
    }

    @Override // kf9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        oa6 oa6Var = this.B;
        if (oa6Var != null) {
            oa6Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        na6 na6Var = this.p;
        na6Var.e = this.v ? -1 : 1;
        na6Var.d = i;
        na6Var.f = 1;
        na6Var.b = i2;
        na6Var.g = TLObject.FLAG_31;
    }

    @Override // kf9
    public int n0(int i, mj2 mj2Var, wf9 wf9Var) {
        if (this.o) {
            return f1(i, mj2Var, wf9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        na6 na6Var = this.p;
        na6Var.d = i;
        na6Var.e = this.v ? 1 : -1;
        na6Var.f = -1;
        na6Var.b = i2;
        na6Var.g = TLObject.FLAG_31;
    }

    @Override // kf9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(wf9 wf9Var, int[] iArr) {
        int i;
        int V0 = V0(wf9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(wf9 wf9Var, na6 na6Var, po poVar) {
        int i = na6Var.d;
        if (i < 0 || i >= wf9Var.b()) {
            return;
        }
        poVar.b(i, Math.max(0, na6Var.g));
    }

    public pa6() {
        this(1, false);
    }

    public void Z0(mj2 mj2Var, wf9 wf9Var, la6 la6Var, int i) {
    }
}
