// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class ob6 extends qg9 {
    public int A;
    public nb6 B;
    public final kb6 C;
    public final lb6 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public mb6 p;
    public lu2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public ob6(int i, boolean z) {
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
        kb6 kb6Var = new kb6();
        kb6Var.c();
        this.C = kb6Var;
        this.D = new lb6();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(ch9 ch9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        lu2 lu2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || ch9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((rg9) J0.getLayoutParams()).b() - ((rg9) I0.getLayoutParams()).b()) + 1;
        }
        return Math.min(lu2Var.k(), lu2Var.a(I0) - lu2Var.d(J0));
    }

    public final int B0(ch9 ch9Var) {
        if (r() != 0) {
            F0();
            lu2 lu2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && ch9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (ch9Var.b() - Math.max(((rg9) J0.getLayoutParams()).b(), ((rg9) I0.getLayoutParams()).b())) - 1) : Math.max(0, Math.min(((rg9) J0.getLayoutParams()).b(), ((rg9) I0.getLayoutParams()).b()));
                if (z) {
                    return Math.round((max * (Math.abs(lu2Var.a(I0) - lu2Var.d(J0)) / (Math.abs(((rg9) J0.getLayoutParams()).b() - ((rg9) I0.getLayoutParams()).b()) + 1))) + (lu2Var.j() - lu2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(ch9 ch9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        lu2 lu2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || ch9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return ch9Var.b();
        }
        return (int) (((lu2Var.a(I0) - lu2Var.d(J0)) / (Math.abs(((rg9) J0.getLayoutParams()).b() - ((rg9) I0.getLayoutParams()).b()) + 1)) * ch9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < qg9.G(q(0))) != this.v ? -1 : 1;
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
            mb6 mb6Var = new mb6();
            mb6Var.a = true;
            mb6Var.h = 0;
            mb6Var.i = 0;
            mb6Var.k = null;
            this.p = mb6Var;
        }
    }

    public final int G0(yj2 yj2Var, mb6 mb6Var, ch9 ch9Var, boolean z) {
        int i = mb6Var.c;
        int i2 = mb6Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                mb6Var.g = i2 + i;
            }
            b1(yj2Var, mb6Var);
        }
        int i3 = mb6Var.c + mb6Var.h;
        while (true) {
            if ((!mb6Var.l && i3 <= 0) || !mb6Var.b(ch9Var)) {
                break;
            }
            lb6 lb6Var = this.D;
            lb6Var.a = 0;
            lb6Var.b = false;
            lb6Var.c = false;
            lb6Var.d = false;
            Y0(yj2Var, ch9Var, mb6Var, lb6Var);
            if (!lb6Var.b) {
                int i4 = mb6Var.b;
                int i5 = lb6Var.a;
                mb6Var.b = (mb6Var.f * i5) + i4;
                if (!lb6Var.c || mb6Var.k != null || !ch9Var.g) {
                    mb6Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = mb6Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    mb6Var.g = i7;
                    int i8 = mb6Var.c;
                    if (i8 < 0) {
                        mb6Var.g = i7 + i8;
                    }
                    b1(yj2Var, mb6Var);
                }
                if (z && lb6Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - mb6Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((rg9) O0.getLayoutParams()).b();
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
        return ((rg9) O0.getLayoutParams()).b();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((rg9) O0.getLayoutParams()).b();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((rg9) O0.getLayoutParams()).b();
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
        return !this.o ? this.c.d(i, i2, i3, i4) : this.d.d(i, i2, i3, i4);
    }

    public final View O0(int i, int i2, boolean z, boolean z2) {
        F0();
        int i3 = sv7.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.d(i, i2, i4, i3) : this.d.d(i, i2, i4, i3);
    }

    public View P0(yj2 yj2Var, ch9 ch9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = qg9.G(q);
            if (G >= 0 && G < i3) {
                if (((rg9) q.getLayoutParams()).a.j()) {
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

    @Override // qg9
    public View Q(View view, int i, yj2 yj2Var, ch9 ch9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, ch9Var);
            mb6 mb6Var = this.p;
            mb6Var.g = TLObject.FLAG_31;
            mb6Var.a = false;
            G0(yj2Var, mb6Var, ch9Var, true);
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

    public final int R0(int i, yj2 yj2Var, ch9 ch9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, yj2Var, ch9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, yj2 yj2Var, ch9 ch9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, yj2Var, ch9Var);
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

    public int V0(ch9 ch9Var) {
        if (ch9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = trc.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(yj2 yj2Var, ch9 ch9Var, mb6 mb6Var, lb6 lb6Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = mb6Var.c(yj2Var);
        if (c == null) {
            lb6Var.b = true;
            return;
        }
        rg9 rg9Var = (rg9) c.getLayoutParams();
        List list = mb6Var.k;
        boolean z = this.v;
        int i5 = mb6Var.f;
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
        lb6Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = mb6Var.f;
            i3 = mb6Var.b;
            int i7 = lb6Var.a;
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
            int i9 = mb6Var.f;
            int i10 = mb6Var.b;
            int i11 = lb6Var.a;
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
        qg9.N(c, i2, i3, i4, i);
        if (rg9Var.a.j() || rg9Var.a.m()) {
            lb6Var.c = true;
        }
        lb6Var.d = c.hasFocusable();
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
    @Override // qg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(yj2 yj2Var, ch9 ch9Var) {
        View view;
        yj2 yj2Var2;
        View view2;
        View P0;
        ob6 ob6Var;
        int i;
        int d;
        ob6 ob6Var2;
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
        ob6 ob6Var3 = this;
        ch9 ch9Var2 = ch9Var;
        int i9 = -1;
        if (!(ob6Var3.B == null && ob6Var3.y == -1) && ch9Var2.b() == 0) {
            f0(yj2Var);
            return;
        }
        nb6 nb6Var = ob6Var3.B;
        if (nb6Var != null && (i8 = nb6Var.a) >= 0) {
            ob6Var3.y = i8;
        }
        ob6Var3.F0();
        boolean z = false;
        ob6Var3.p.a = false;
        ob6Var3.e1();
        RecyclerView recyclerView = ob6Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) ob6Var3.a.d).contains(view)) {
            view = null;
        }
        kb6 kb6Var = ob6Var3.C;
        if (kb6Var.e && ob6Var3.y == -1 && ob6Var3.B == null) {
            if (view != null && (ob6Var3.q.d(view) >= ob6Var3.q.f() || ob6Var3.q.a(view) <= ob6Var3.q.j())) {
                kb6Var.b(((rg9) view.getLayoutParams()).b(), view);
            }
            yj2Var2 = yj2Var;
            ob6Var2 = ob6Var3;
        } else {
            kb6Var.c();
            kb6Var.d = ob6Var3.v ^ ob6Var3.w;
            if (!ch9Var2.g && (i = ob6Var3.y) != -1) {
                if (i < 0 || i >= ch9Var2.b()) {
                    ob6Var3.y = -1;
                    ob6Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = ob6Var3.y;
                    kb6Var.b = i10;
                    nb6 nb6Var2 = ob6Var3.B;
                    if (nb6Var2 != null && nb6Var2.a >= 0) {
                        boolean z2 = nb6Var2.c;
                        kb6Var.d = z2;
                        lu2 lu2Var = ob6Var3.q;
                        if (z2) {
                            kb6Var.c = lu2Var.f() - ob6Var3.B.b;
                        } else {
                            kb6Var.c = lu2Var.j() + ob6Var3.B.b;
                        }
                    } else if (ob6Var3.A == Integer.MIN_VALUE) {
                        View m2 = ob6Var3.m(i10);
                        if (m2 == null) {
                            if (ob6Var3.r() > 0) {
                                kb6Var.d = (ob6Var3.y < qg9.G(ob6Var3.q(0))) == ob6Var3.z;
                            }
                            kb6Var.a();
                        } else if (ob6Var3.q.b(m2) > ob6Var3.q.k()) {
                            kb6Var.a();
                        } else {
                            int d3 = ob6Var3.q.d(m2) - ob6Var3.q.j();
                            lu2 lu2Var2 = ob6Var3.q;
                            if (d3 < 0) {
                                kb6Var.c = lu2Var2.j();
                                kb6Var.d = false;
                            } else if (lu2Var2.f() - ob6Var3.q.a(m2) < 0) {
                                kb6Var.c = ob6Var3.q.f();
                                kb6Var.d = true;
                            } else {
                                boolean z3 = kb6Var.d;
                                lu2 lu2Var3 = ob6Var3.q;
                                if (z3) {
                                    int a = lu2Var3.a(m2);
                                    lu2 lu2Var4 = ob6Var3.q;
                                    d = (Integer.MIN_VALUE == lu2Var4.a ? 0 : lu2Var4.k() - lu2Var4.a) + a;
                                } else {
                                    d = lu2Var3.d(m2);
                                }
                                kb6Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = ob6Var3.z;
                        kb6Var.d = z4;
                        lu2 lu2Var5 = ob6Var3.q;
                        if (z4) {
                            kb6Var.c = lu2Var5.f() - ob6Var3.A;
                        } else {
                            kb6Var.c = lu2Var5.j() + ob6Var3.A;
                        }
                    }
                    yj2Var2 = yj2Var;
                    ob6Var = ob6Var3;
                    kb6Var.e = true;
                    ob6Var2 = ob6Var;
                }
            }
            if (ob6Var3.r() != 0) {
                RecyclerView recyclerView2 = ob6Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) ob6Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    rg9 rg9Var = (rg9) view2.getLayoutParams();
                    if (!rg9Var.a.j() && rg9Var.b() >= 0 && rg9Var.b() < ch9Var2.b()) {
                        kb6Var.b(((rg9) view2.getLayoutParams()).b(), view2);
                        yj2Var2 = yj2Var;
                        ob6Var = ob6Var3;
                        kb6Var.e = true;
                        ob6Var2 = ob6Var;
                    }
                }
                if (ob6Var3.s == ob6Var3.w) {
                    boolean z5 = kb6Var.d;
                    boolean z6 = ob6Var3.v;
                    if (z5) {
                        P0 = z6 ? ob6Var3.P0(yj2Var, ch9Var2, 0, ob6Var3.r(), ch9Var2.b()) : P0(yj2Var, ch9Var, r() - 1, -1, ch9Var.b());
                        ob6Var3 = this;
                        yj2Var2 = yj2Var;
                        ch9Var2 = ch9Var;
                    } else if (z6) {
                        ob6 ob6Var4 = this;
                        yj2Var2 = yj2Var;
                        ch9Var2 = ch9Var;
                        P0 = ob6Var4.P0(yj2Var2, ch9Var2, r() - 1, -1, ch9Var.b());
                        ob6Var3 = ob6Var4;
                    } else {
                        ob6 ob6Var5 = this;
                        yj2Var2 = yj2Var;
                        ch9Var2 = ch9Var;
                        P0 = ob6Var5.P0(yj2Var2, ch9Var2, 0, r(), ch9Var.b());
                        ob6Var3 = ob6Var5;
                    }
                    if (P0 != null) {
                        int b = ((rg9) P0.getLayoutParams()).b();
                        boolean z7 = kb6Var.d;
                        lu2 lu2Var6 = kb6Var.a;
                        if (z7) {
                            int a2 = lu2Var6.a(P0);
                            lu2 lu2Var7 = kb6Var.a;
                            kb6Var.c = (Integer.MIN_VALUE == lu2Var7.a ? 0 : lu2Var7.k() - lu2Var7.a) + a2;
                        } else {
                            kb6Var.c = lu2Var6.d(P0);
                        }
                        kb6Var.b = b;
                        ob6Var = ob6Var3;
                        if (!ch9Var2.g) {
                            boolean x0 = ob6Var3.x0();
                            ob6Var = ob6Var3;
                            if (x0) {
                                if (ob6Var3.q.d(P0) < ob6Var3.q.f()) {
                                    int a3 = ob6Var3.q.a(P0);
                                    int j = ob6Var3.q.j();
                                    ob6Var = ob6Var3;
                                }
                                boolean z8 = kb6Var.d;
                                lu2 lu2Var8 = ob6Var3.q;
                                kb6Var.c = z8 ? lu2Var8.f() : lu2Var8.j();
                                ob6Var = ob6Var3;
                            }
                        }
                        kb6Var.e = true;
                        ob6Var2 = ob6Var;
                    }
                    kb6Var.a();
                    kb6Var.b = !ob6Var3.w ? ch9Var2.b() - 1 : ob6Var3.Q0();
                    ob6Var = ob6Var3;
                    kb6Var.e = true;
                    ob6Var2 = ob6Var;
                }
            }
            yj2Var2 = yj2Var;
            kb6Var.a();
            kb6Var.b = !ob6Var3.w ? ch9Var2.b() - 1 : ob6Var3.Q0();
            ob6Var = ob6Var3;
            kb6Var.e = true;
            ob6Var2 = ob6Var;
        }
        mb6 mb6Var = ob6Var2.p;
        mb6Var.f = mb6Var.j >= 0 ? 1 : -1;
        int[] iArr = ob6Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        ob6Var2.y0(ch9Var2, iArr);
        int j2 = ob6Var2.q.j() + Math.max(0, iArr[0]);
        int g = ob6Var2.q.g() + Math.max(0, iArr[1]);
        if (ch9Var2.g && (i6 = ob6Var2.y) != -1 && ob6Var2.A != Integer.MIN_VALUE && (m = ob6Var2.m(i6)) != null) {
            boolean z9 = ob6Var2.z;
            lu2 lu2Var9 = ob6Var2.q;
            if (z9) {
                i7 = lu2Var9.f() - ob6Var2.q.a(m);
                d2 = ob6Var2.A;
            } else {
                d2 = lu2Var9.d(m) - ob6Var2.q.j();
                i7 = ob6Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = kb6Var.d;
        boolean z11 = ob6Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        ob6Var2.Z0(yj2Var2, ch9Var2, kb6Var, i9);
        for (int r = ob6Var2.r() - 1; r >= 0; r--) {
            View q = ob6Var2.q(r);
            fh9 W = RecyclerView.W(q);
            if (W != null && !W.r()) {
                if (!W.h() || W.j() || ob6Var2.b.x.b) {
                    ob6Var2.q(r);
                    ob6Var2.a.z(r);
                    yj2Var2.j(q);
                    ob6Var2.b.f.t(W);
                } else {
                    ob6Var2.i0(r);
                    yj2Var2.i(W);
                }
            }
        }
        ob6Var2.p.l = ob6Var2.q.h() == 0 && ob6Var2.q.e() == 0;
        ob6Var2.p.getClass();
        ob6Var2.p.i = 0;
        boolean z12 = kb6Var.d;
        int i12 = kb6Var.b;
        if (z12) {
            ob6Var2.n1(i12, kb6Var.c);
            mb6 mb6Var2 = ob6Var2.p;
            mb6Var2.h = j2;
            ob6Var2.G0(yj2Var2, mb6Var2, ch9Var2, false);
            mb6 mb6Var3 = ob6Var2.p;
            i3 = mb6Var3.b;
            int i13 = mb6Var3.d;
            int i14 = mb6Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            ob6Var2.m1(kb6Var.b, kb6Var.c);
            mb6 mb6Var4 = ob6Var2.p;
            mb6Var4.h = g;
            mb6Var4.d += mb6Var4.e;
            ob6Var2.G0(yj2Var2, mb6Var4, ch9Var2, false);
            mb6 mb6Var5 = ob6Var2.p;
            i2 = mb6Var5.b;
            int i15 = mb6Var5.c;
            if (i15 > 0) {
                ob6Var2.n1(i13, i3);
                mb6 mb6Var6 = ob6Var2.p;
                mb6Var6.h = i15;
                ob6Var2.G0(yj2Var2, mb6Var6, ch9Var2, false);
                i3 = ob6Var2.p.b;
            }
        } else {
            ob6Var2.m1(i12, kb6Var.c);
            mb6 mb6Var7 = ob6Var2.p;
            mb6Var7.h = g;
            ob6Var2.G0(yj2Var2, mb6Var7, ch9Var2, false);
            mb6 mb6Var8 = ob6Var2.p;
            i2 = mb6Var8.b;
            int i16 = mb6Var8.d;
            int i17 = mb6Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            ob6Var2.n1(kb6Var.b, kb6Var.c);
            mb6 mb6Var9 = ob6Var2.p;
            mb6Var9.h = j2;
            mb6Var9.d += mb6Var9.e;
            ob6Var2.G0(yj2Var2, mb6Var9, ch9Var2, false);
            mb6 mb6Var10 = ob6Var2.p;
            i3 = mb6Var10.b;
            int i18 = mb6Var10.c;
            if (i18 > 0) {
                ob6Var2.m1(i16, i2);
                mb6 mb6Var11 = ob6Var2.p;
                mb6Var11.h = i18;
                ob6Var2.G0(yj2Var2, mb6Var11, ch9Var2, false);
                i2 = ob6Var2.p.b;
            }
        }
        if (ob6Var2.r() > 0) {
            if (ob6Var2.v ^ ob6Var2.w) {
                int R02 = ob6Var2.R0(i2, yj2Var2, ch9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = ob6Var2.S0(i4, yj2Var2, ch9Var2, false);
            } else {
                int S0 = ob6Var2.S0(i3, yj2Var2, ch9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = ob6Var2.R0(i5, yj2Var2, ch9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (ch9Var2.k && ob6Var2.r() != 0 && !ch9Var2.g && ob6Var2.x0()) {
            List list2 = (List) yj2Var2.f;
            int size = list2.size();
            int G = qg9.G(ob6Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                fh9 fh9Var = (fh9) list2.get(i19);
                boolean j3 = fh9Var.j();
                View view3 = fh9Var.a;
                if (!j3) {
                    boolean z13 = fh9Var.c() < G ? true : z;
                    boolean z14 = ob6Var2.v;
                    lu2 lu2Var10 = ob6Var2.q;
                    if (z13 != z14) {
                        i20 += lu2Var10.b(view3);
                    } else {
                        i21 += lu2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            ob6Var2.p.k = list2;
            if (i20 > 0) {
                ob6Var2.n1(qg9.G(ob6Var2.U0()), i3);
                mb6 mb6Var12 = ob6Var2.p;
                mb6Var12.h = i20;
                r5 = 0;
                mb6Var12.c = 0;
                mb6Var12.a(null);
                ob6Var2.G0(yj2Var2, ob6Var2.p, ch9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                ob6Var2.m1(qg9.G(ob6Var2.T0()), i2);
                mb6 mb6Var13 = ob6Var2.p;
                mb6Var13.h = i21;
                mb6Var13.c = r5;
                list = null;
                mb6Var13.a(null);
                ob6Var2.G0(yj2Var2, ob6Var2.p, ch9Var2, r5);
            } else {
                list = null;
            }
            ob6Var2.p.k = list;
        }
        if (ch9Var2.g) {
            kb6Var.c();
        } else {
            lu2 lu2Var11 = ob6Var2.q;
            lu2Var11.a = lu2Var11.k();
        }
        ob6Var2.s = ob6Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = qg9.G(view);
        int G2 = qg9.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        lu2 lu2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, lu2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, lu2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, lu2Var.d(view2));
        } else {
            g1(G2, lu2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // qg9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.m(str);
    }

    @Override // qg9
    public void b0(ch9 ch9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(yj2 yj2Var, mb6 mb6Var) {
        fh9 V;
        fh9 V2;
        if (!mb6Var.a || mb6Var.l) {
            return;
        }
        int i = mb6Var.g;
        int i2 = mb6Var.i;
        if (mb6Var.f != -1) {
            d1(yj2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (V2 = this.b.V(q)) != null && !V2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(yj2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (V = this.b.V(q2)) != null && !V.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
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

    @Override // qg9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // qg9
    public final nb6 d0() {
        nb6 nb6Var = this.B;
        if (nb6Var != null) {
            nb6 nb6Var2 = new nb6();
            nb6Var2.a = nb6Var.a;
            nb6Var2.b = nb6Var.b;
            nb6Var2.c = nb6Var.c;
            return nb6Var2;
        }
        nb6 nb6Var3 = new nb6();
        if (r() <= 0) {
            nb6Var3.a = -1;
            return nb6Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        nb6Var3.c = z;
        if (z) {
            View T0 = T0();
            nb6Var3.b = this.q.f() - this.q.a(T0);
            nb6Var3.a = ((rg9) T0.getLayoutParams()).b();
            return nb6Var3;
        }
        View U0 = U0();
        nb6Var3.a = qg9.G(U0);
        nb6Var3.b = this.q.d(U0) - this.q.j();
        return nb6Var3;
    }

    public void d1(yj2 yj2Var, int i, int i2) {
        fh9 V;
        fh9 V2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (V = this.b.V(q)) != null && !V.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(yj2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (V2 = this.b.V(q2)) != null && !V2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(yj2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // qg9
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

    public final int f1(int i, yj2 yj2Var, ch9 ch9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, ch9Var);
        mb6 mb6Var = this.p;
        int G0 = G0(yj2Var, mb6Var, ch9Var, false) + mb6Var.g;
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

    @Override // qg9
    public int h(ch9 ch9Var) {
        return B0(ch9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        nb6 nb6Var = this.B;
        if (nb6Var != null) {
            nb6Var.a = -1;
        }
        k0();
    }

    @Override // qg9
    public int i(ch9 ch9Var) {
        return C0(ch9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        u28 u28Var;
        if (i != 0 && i != 1) {
            hi6.j(qs9.j(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                u28Var = new u28(this, (byte) 0);
            } else {
                if (i != 1) {
                    hi6.j("invalid orientation");
                    return;
                }
                u28Var = new u28(this, (byte) 1);
            }
            this.q = u28Var;
            this.C.a = u28Var;
            this.o = i;
            k0();
        }
    }

    @Override // qg9
    public int j(ch9 ch9Var) {
        return A0(ch9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // qg9
    public int k(ch9 ch9Var) {
        return B0(ch9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // qg9
    public int l(ch9 ch9Var) {
        return C0(ch9Var);
    }

    @Override // qg9
    public int l0(int i, yj2 yj2Var, ch9 ch9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, yj2Var, ch9Var);
    }

    public final void l1(int i, int i2, boolean z, ch9 ch9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(ch9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        mb6 mb6Var = this.p;
        int i3 = z2 ? max2 : max;
        mb6Var.h = i3;
        if (!z2) {
            max = max2;
        }
        mb6Var.i = max;
        if (z2) {
            mb6Var.h = this.q.g() + i3;
            View T0 = T0();
            mb6 mb6Var2 = this.p;
            mb6Var2.e = this.v ? -1 : 1;
            int G = qg9.G(T0);
            mb6 mb6Var3 = this.p;
            mb6Var2.d = G + mb6Var3.e;
            mb6Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            mb6 mb6Var4 = this.p;
            mb6Var4.h = this.q.j() + mb6Var4.h;
            mb6 mb6Var5 = this.p;
            mb6Var5.e = this.v ? 1 : -1;
            int G2 = qg9.G(U0);
            mb6 mb6Var6 = this.p;
            mb6Var5.d = G2 + mb6Var6.e;
            mb6Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        mb6 mb6Var7 = this.p;
        mb6Var7.c = i2;
        if (z) {
            mb6Var7.c = i2 - j;
        }
        mb6Var7.g = j;
    }

    @Override // qg9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        nb6 nb6Var = this.B;
        if (nb6Var != null) {
            nb6Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        mb6 mb6Var = this.p;
        mb6Var.e = this.v ? -1 : 1;
        mb6Var.d = i;
        mb6Var.f = 1;
        mb6Var.b = i2;
        mb6Var.g = TLObject.FLAG_31;
    }

    @Override // qg9
    public int n0(int i, yj2 yj2Var, ch9 ch9Var) {
        if (this.o) {
            return f1(i, yj2Var, ch9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        mb6 mb6Var = this.p;
        mb6Var.d = i;
        mb6Var.e = this.v ? 1 : -1;
        mb6Var.f = -1;
        mb6Var.b = i2;
        mb6Var.g = TLObject.FLAG_31;
    }

    @Override // qg9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(ch9 ch9Var, int[] iArr) {
        int i;
        int V0 = V0(ch9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(ch9 ch9Var, mb6 mb6Var, qo qoVar) {
        int i = mb6Var.d;
        if (i < 0 || i >= ch9Var.b()) {
            return;
        }
        qoVar.b(i, Math.max(0, mb6Var.g));
    }

    public ob6() {
        this(1, false);
    }

    public void Z0(yj2 yj2Var, ch9 ch9Var, kb6 kb6Var, int i) {
    }
}
