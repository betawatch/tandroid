// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class nb6 extends pg9 {
    public int A;
    public mb6 B;
    public final jb6 C;
    public final kb6 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public lb6 p;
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

    public nb6(int i, boolean z) {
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
        jb6 jb6Var = new jb6();
        jb6Var.c();
        this.C = jb6Var;
        this.D = new kb6();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(bh9 bh9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        lu2 lu2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || bh9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((qg9) J0.getLayoutParams()).b() - ((qg9) I0.getLayoutParams()).b()) + 1;
        }
        return Math.min(lu2Var.k(), lu2Var.a(I0) - lu2Var.d(J0));
    }

    public final int B0(bh9 bh9Var) {
        if (r() != 0) {
            F0();
            lu2 lu2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && bh9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (bh9Var.b() - Math.max(((qg9) J0.getLayoutParams()).b(), ((qg9) I0.getLayoutParams()).b())) - 1) : Math.max(0, Math.min(((qg9) J0.getLayoutParams()).b(), ((qg9) I0.getLayoutParams()).b()));
                if (z) {
                    return Math.round((max * (Math.abs(lu2Var.a(I0) - lu2Var.d(J0)) / (Math.abs(((qg9) J0.getLayoutParams()).b() - ((qg9) I0.getLayoutParams()).b()) + 1))) + (lu2Var.j() - lu2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(bh9 bh9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        lu2 lu2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || bh9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return bh9Var.b();
        }
        return (int) (((lu2Var.a(I0) - lu2Var.d(J0)) / (Math.abs(((qg9) J0.getLayoutParams()).b() - ((qg9) I0.getLayoutParams()).b()) + 1)) * bh9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < pg9.G(q(0))) != this.v ? -1 : 1;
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
            lb6 lb6Var = new lb6();
            lb6Var.a = true;
            lb6Var.h = 0;
            lb6Var.i = 0;
            lb6Var.k = null;
            this.p = lb6Var;
        }
    }

    public final int G0(yj2 yj2Var, lb6 lb6Var, bh9 bh9Var, boolean z) {
        int i = lb6Var.c;
        int i2 = lb6Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                lb6Var.g = i2 + i;
            }
            b1(yj2Var, lb6Var);
        }
        int i3 = lb6Var.c + lb6Var.h;
        while (true) {
            if ((!lb6Var.l && i3 <= 0) || !lb6Var.b(bh9Var)) {
                break;
            }
            kb6 kb6Var = this.D;
            kb6Var.a = 0;
            kb6Var.b = false;
            kb6Var.c = false;
            kb6Var.d = false;
            Y0(yj2Var, bh9Var, lb6Var, kb6Var);
            if (!kb6Var.b) {
                int i4 = lb6Var.b;
                int i5 = kb6Var.a;
                lb6Var.b = (lb6Var.f * i5) + i4;
                if (!kb6Var.c || lb6Var.k != null || !bh9Var.g) {
                    lb6Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = lb6Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    lb6Var.g = i7;
                    int i8 = lb6Var.c;
                    if (i8 < 0) {
                        lb6Var.g = i7 + i8;
                    }
                    b1(yj2Var, lb6Var);
                }
                if (z && kb6Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - lb6Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((qg9) O0.getLayoutParams()).b();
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
        return ((qg9) O0.getLayoutParams()).b();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((qg9) O0.getLayoutParams()).b();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((qg9) O0.getLayoutParams()).b();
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
        int i3 = rv7.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.a(i, i2, i4, i3) : this.d.a(i, i2, i4, i3);
    }

    public View P0(yj2 yj2Var, bh9 bh9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = pg9.G(q);
            if (G >= 0 && G < i3) {
                if (((qg9) q.getLayoutParams()).a.j()) {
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

    @Override // pg9
    public View Q(View view, int i, yj2 yj2Var, bh9 bh9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, bh9Var);
            lb6 lb6Var = this.p;
            lb6Var.g = TLObject.FLAG_31;
            lb6Var.a = false;
            G0(yj2Var, lb6Var, bh9Var, true);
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

    public final int R0(int i, yj2 yj2Var, bh9 bh9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, yj2Var, bh9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, yj2 yj2Var, bh9 bh9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, yj2Var, bh9Var);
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

    public int V0(bh9 bh9Var) {
        if (bh9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = rrc.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(yj2 yj2Var, bh9 bh9Var, lb6 lb6Var, kb6 kb6Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = lb6Var.c(yj2Var);
        if (c == null) {
            kb6Var.b = true;
            return;
        }
        qg9 qg9Var = (qg9) c.getLayoutParams();
        List list = lb6Var.k;
        boolean z = this.v;
        int i5 = lb6Var.f;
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
        kb6Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = lb6Var.f;
            i3 = lb6Var.b;
            int i7 = kb6Var.a;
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
            int i9 = lb6Var.f;
            int i10 = lb6Var.b;
            int i11 = kb6Var.a;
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
        pg9.N(c, i2, i3, i4, i);
        if (qg9Var.a.j() || qg9Var.a.m()) {
            kb6Var.c = true;
        }
        kb6Var.d = c.hasFocusable();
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
    @Override // pg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(yj2 yj2Var, bh9 bh9Var) {
        View view;
        yj2 yj2Var2;
        View view2;
        View P0;
        nb6 nb6Var;
        int i;
        int d;
        nb6 nb6Var2;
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
        nb6 nb6Var3 = this;
        bh9 bh9Var2 = bh9Var;
        int i9 = -1;
        if (!(nb6Var3.B == null && nb6Var3.y == -1) && bh9Var2.b() == 0) {
            f0(yj2Var);
            return;
        }
        mb6 mb6Var = nb6Var3.B;
        if (mb6Var != null && (i8 = mb6Var.a) >= 0) {
            nb6Var3.y = i8;
        }
        nb6Var3.F0();
        boolean z = false;
        nb6Var3.p.a = false;
        nb6Var3.e1();
        RecyclerView recyclerView = nb6Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) nb6Var3.a.d).contains(view)) {
            view = null;
        }
        jb6 jb6Var = nb6Var3.C;
        if (jb6Var.e && nb6Var3.y == -1 && nb6Var3.B == null) {
            if (view != null && (nb6Var3.q.d(view) >= nb6Var3.q.f() || nb6Var3.q.a(view) <= nb6Var3.q.j())) {
                jb6Var.b(((qg9) view.getLayoutParams()).b(), view);
            }
            yj2Var2 = yj2Var;
            nb6Var2 = nb6Var3;
        } else {
            jb6Var.c();
            jb6Var.d = nb6Var3.v ^ nb6Var3.w;
            if (!bh9Var2.g && (i = nb6Var3.y) != -1) {
                if (i < 0 || i >= bh9Var2.b()) {
                    nb6Var3.y = -1;
                    nb6Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = nb6Var3.y;
                    jb6Var.b = i10;
                    mb6 mb6Var2 = nb6Var3.B;
                    if (mb6Var2 != null && mb6Var2.a >= 0) {
                        boolean z2 = mb6Var2.c;
                        jb6Var.d = z2;
                        lu2 lu2Var = nb6Var3.q;
                        if (z2) {
                            jb6Var.c = lu2Var.f() - nb6Var3.B.b;
                        } else {
                            jb6Var.c = lu2Var.j() + nb6Var3.B.b;
                        }
                    } else if (nb6Var3.A == Integer.MIN_VALUE) {
                        View m2 = nb6Var3.m(i10);
                        if (m2 == null) {
                            if (nb6Var3.r() > 0) {
                                jb6Var.d = (nb6Var3.y < pg9.G(nb6Var3.q(0))) == nb6Var3.z;
                            }
                            jb6Var.a();
                        } else if (nb6Var3.q.b(m2) > nb6Var3.q.k()) {
                            jb6Var.a();
                        } else {
                            int d3 = nb6Var3.q.d(m2) - nb6Var3.q.j();
                            lu2 lu2Var2 = nb6Var3.q;
                            if (d3 < 0) {
                                jb6Var.c = lu2Var2.j();
                                jb6Var.d = false;
                            } else if (lu2Var2.f() - nb6Var3.q.a(m2) < 0) {
                                jb6Var.c = nb6Var3.q.f();
                                jb6Var.d = true;
                            } else {
                                boolean z3 = jb6Var.d;
                                lu2 lu2Var3 = nb6Var3.q;
                                if (z3) {
                                    int a = lu2Var3.a(m2);
                                    lu2 lu2Var4 = nb6Var3.q;
                                    d = (Integer.MIN_VALUE == lu2Var4.a ? 0 : lu2Var4.k() - lu2Var4.a) + a;
                                } else {
                                    d = lu2Var3.d(m2);
                                }
                                jb6Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = nb6Var3.z;
                        jb6Var.d = z4;
                        lu2 lu2Var5 = nb6Var3.q;
                        if (z4) {
                            jb6Var.c = lu2Var5.f() - nb6Var3.A;
                        } else {
                            jb6Var.c = lu2Var5.j() + nb6Var3.A;
                        }
                    }
                    yj2Var2 = yj2Var;
                    nb6Var = nb6Var3;
                    jb6Var.e = true;
                    nb6Var2 = nb6Var;
                }
            }
            if (nb6Var3.r() != 0) {
                RecyclerView recyclerView2 = nb6Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) nb6Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    qg9 qg9Var = (qg9) view2.getLayoutParams();
                    if (!qg9Var.a.j() && qg9Var.b() >= 0 && qg9Var.b() < bh9Var2.b()) {
                        jb6Var.b(((qg9) view2.getLayoutParams()).b(), view2);
                        yj2Var2 = yj2Var;
                        nb6Var = nb6Var3;
                        jb6Var.e = true;
                        nb6Var2 = nb6Var;
                    }
                }
                if (nb6Var3.s == nb6Var3.w) {
                    boolean z5 = jb6Var.d;
                    boolean z6 = nb6Var3.v;
                    if (z5) {
                        P0 = z6 ? nb6Var3.P0(yj2Var, bh9Var2, 0, nb6Var3.r(), bh9Var2.b()) : P0(yj2Var, bh9Var, r() - 1, -1, bh9Var.b());
                        nb6Var3 = this;
                        yj2Var2 = yj2Var;
                        bh9Var2 = bh9Var;
                    } else if (z6) {
                        nb6 nb6Var4 = this;
                        yj2Var2 = yj2Var;
                        bh9Var2 = bh9Var;
                        P0 = nb6Var4.P0(yj2Var2, bh9Var2, r() - 1, -1, bh9Var.b());
                        nb6Var3 = nb6Var4;
                    } else {
                        nb6 nb6Var5 = this;
                        yj2Var2 = yj2Var;
                        bh9Var2 = bh9Var;
                        P0 = nb6Var5.P0(yj2Var2, bh9Var2, 0, r(), bh9Var.b());
                        nb6Var3 = nb6Var5;
                    }
                    if (P0 != null) {
                        int b = ((qg9) P0.getLayoutParams()).b();
                        boolean z7 = jb6Var.d;
                        lu2 lu2Var6 = jb6Var.a;
                        if (z7) {
                            int a2 = lu2Var6.a(P0);
                            lu2 lu2Var7 = jb6Var.a;
                            jb6Var.c = (Integer.MIN_VALUE == lu2Var7.a ? 0 : lu2Var7.k() - lu2Var7.a) + a2;
                        } else {
                            jb6Var.c = lu2Var6.d(P0);
                        }
                        jb6Var.b = b;
                        nb6Var = nb6Var3;
                        if (!bh9Var2.g) {
                            boolean x0 = nb6Var3.x0();
                            nb6Var = nb6Var3;
                            if (x0) {
                                if (nb6Var3.q.d(P0) < nb6Var3.q.f()) {
                                    int a3 = nb6Var3.q.a(P0);
                                    int j = nb6Var3.q.j();
                                    nb6Var = nb6Var3;
                                }
                                boolean z8 = jb6Var.d;
                                lu2 lu2Var8 = nb6Var3.q;
                                jb6Var.c = z8 ? lu2Var8.f() : lu2Var8.j();
                                nb6Var = nb6Var3;
                            }
                        }
                        jb6Var.e = true;
                        nb6Var2 = nb6Var;
                    }
                    jb6Var.a();
                    jb6Var.b = !nb6Var3.w ? bh9Var2.b() - 1 : nb6Var3.Q0();
                    nb6Var = nb6Var3;
                    jb6Var.e = true;
                    nb6Var2 = nb6Var;
                }
            }
            yj2Var2 = yj2Var;
            jb6Var.a();
            jb6Var.b = !nb6Var3.w ? bh9Var2.b() - 1 : nb6Var3.Q0();
            nb6Var = nb6Var3;
            jb6Var.e = true;
            nb6Var2 = nb6Var;
        }
        lb6 lb6Var = nb6Var2.p;
        lb6Var.f = lb6Var.j >= 0 ? 1 : -1;
        int[] iArr = nb6Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        nb6Var2.y0(bh9Var2, iArr);
        int j2 = nb6Var2.q.j() + Math.max(0, iArr[0]);
        int g = nb6Var2.q.g() + Math.max(0, iArr[1]);
        if (bh9Var2.g && (i6 = nb6Var2.y) != -1 && nb6Var2.A != Integer.MIN_VALUE && (m = nb6Var2.m(i6)) != null) {
            boolean z9 = nb6Var2.z;
            lu2 lu2Var9 = nb6Var2.q;
            if (z9) {
                i7 = lu2Var9.f() - nb6Var2.q.a(m);
                d2 = nb6Var2.A;
            } else {
                d2 = lu2Var9.d(m) - nb6Var2.q.j();
                i7 = nb6Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = jb6Var.d;
        boolean z11 = nb6Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        nb6Var2.Z0(yj2Var2, bh9Var2, jb6Var, i9);
        for (int r = nb6Var2.r() - 1; r >= 0; r--) {
            View q = nb6Var2.q(r);
            eh9 W = RecyclerView.W(q);
            if (W != null && !W.r()) {
                if (!W.h() || W.j() || nb6Var2.b.x.b) {
                    nb6Var2.q(r);
                    nb6Var2.a.z(r);
                    yj2Var2.j(q);
                    nb6Var2.b.f.t(W);
                } else {
                    nb6Var2.i0(r);
                    yj2Var2.i(W);
                }
            }
        }
        nb6Var2.p.l = nb6Var2.q.h() == 0 && nb6Var2.q.e() == 0;
        nb6Var2.p.getClass();
        nb6Var2.p.i = 0;
        boolean z12 = jb6Var.d;
        int i12 = jb6Var.b;
        if (z12) {
            nb6Var2.n1(i12, jb6Var.c);
            lb6 lb6Var2 = nb6Var2.p;
            lb6Var2.h = j2;
            nb6Var2.G0(yj2Var2, lb6Var2, bh9Var2, false);
            lb6 lb6Var3 = nb6Var2.p;
            i3 = lb6Var3.b;
            int i13 = lb6Var3.d;
            int i14 = lb6Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            nb6Var2.m1(jb6Var.b, jb6Var.c);
            lb6 lb6Var4 = nb6Var2.p;
            lb6Var4.h = g;
            lb6Var4.d += lb6Var4.e;
            nb6Var2.G0(yj2Var2, lb6Var4, bh9Var2, false);
            lb6 lb6Var5 = nb6Var2.p;
            i2 = lb6Var5.b;
            int i15 = lb6Var5.c;
            if (i15 > 0) {
                nb6Var2.n1(i13, i3);
                lb6 lb6Var6 = nb6Var2.p;
                lb6Var6.h = i15;
                nb6Var2.G0(yj2Var2, lb6Var6, bh9Var2, false);
                i3 = nb6Var2.p.b;
            }
        } else {
            nb6Var2.m1(i12, jb6Var.c);
            lb6 lb6Var7 = nb6Var2.p;
            lb6Var7.h = g;
            nb6Var2.G0(yj2Var2, lb6Var7, bh9Var2, false);
            lb6 lb6Var8 = nb6Var2.p;
            i2 = lb6Var8.b;
            int i16 = lb6Var8.d;
            int i17 = lb6Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            nb6Var2.n1(jb6Var.b, jb6Var.c);
            lb6 lb6Var9 = nb6Var2.p;
            lb6Var9.h = j2;
            lb6Var9.d += lb6Var9.e;
            nb6Var2.G0(yj2Var2, lb6Var9, bh9Var2, false);
            lb6 lb6Var10 = nb6Var2.p;
            i3 = lb6Var10.b;
            int i18 = lb6Var10.c;
            if (i18 > 0) {
                nb6Var2.m1(i16, i2);
                lb6 lb6Var11 = nb6Var2.p;
                lb6Var11.h = i18;
                nb6Var2.G0(yj2Var2, lb6Var11, bh9Var2, false);
                i2 = nb6Var2.p.b;
            }
        }
        if (nb6Var2.r() > 0) {
            if (nb6Var2.v ^ nb6Var2.w) {
                int R02 = nb6Var2.R0(i2, yj2Var2, bh9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = nb6Var2.S0(i4, yj2Var2, bh9Var2, false);
            } else {
                int S0 = nb6Var2.S0(i3, yj2Var2, bh9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = nb6Var2.R0(i5, yj2Var2, bh9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (bh9Var2.k && nb6Var2.r() != 0 && !bh9Var2.g && nb6Var2.x0()) {
            List list2 = (List) yj2Var2.f;
            int size = list2.size();
            int G = pg9.G(nb6Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                eh9 eh9Var = (eh9) list2.get(i19);
                boolean j3 = eh9Var.j();
                View view3 = eh9Var.a;
                if (!j3) {
                    boolean z13 = eh9Var.c() < G ? true : z;
                    boolean z14 = nb6Var2.v;
                    lu2 lu2Var10 = nb6Var2.q;
                    if (z13 != z14) {
                        i20 += lu2Var10.b(view3);
                    } else {
                        i21 += lu2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            nb6Var2.p.k = list2;
            if (i20 > 0) {
                nb6Var2.n1(pg9.G(nb6Var2.U0()), i3);
                lb6 lb6Var12 = nb6Var2.p;
                lb6Var12.h = i20;
                r5 = 0;
                lb6Var12.c = 0;
                lb6Var12.a(null);
                nb6Var2.G0(yj2Var2, nb6Var2.p, bh9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                nb6Var2.m1(pg9.G(nb6Var2.T0()), i2);
                lb6 lb6Var13 = nb6Var2.p;
                lb6Var13.h = i21;
                lb6Var13.c = r5;
                list = null;
                lb6Var13.a(null);
                nb6Var2.G0(yj2Var2, nb6Var2.p, bh9Var2, r5);
            } else {
                list = null;
            }
            nb6Var2.p.k = list;
        }
        if (bh9Var2.g) {
            jb6Var.c();
        } else {
            lu2 lu2Var11 = nb6Var2.q;
            lu2Var11.a = lu2Var11.k();
        }
        nb6Var2.s = nb6Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = pg9.G(view);
        int G2 = pg9.G(view2);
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

    @Override // pg9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.m(str);
    }

    @Override // pg9
    public void b0(bh9 bh9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(yj2 yj2Var, lb6 lb6Var) {
        eh9 V;
        eh9 V2;
        if (!lb6Var.a || lb6Var.l) {
            return;
        }
        int i = lb6Var.g;
        int i2 = lb6Var.i;
        if (lb6Var.f != -1) {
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

    @Override // pg9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // pg9
    public final mb6 d0() {
        mb6 mb6Var = this.B;
        if (mb6Var != null) {
            mb6 mb6Var2 = new mb6();
            mb6Var2.a = mb6Var.a;
            mb6Var2.b = mb6Var.b;
            mb6Var2.c = mb6Var.c;
            return mb6Var2;
        }
        mb6 mb6Var3 = new mb6();
        if (r() <= 0) {
            mb6Var3.a = -1;
            return mb6Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        mb6Var3.c = z;
        if (z) {
            View T0 = T0();
            mb6Var3.b = this.q.f() - this.q.a(T0);
            mb6Var3.a = ((qg9) T0.getLayoutParams()).b();
            return mb6Var3;
        }
        View U0 = U0();
        mb6Var3.a = pg9.G(U0);
        mb6Var3.b = this.q.d(U0) - this.q.j();
        return mb6Var3;
    }

    public void d1(yj2 yj2Var, int i, int i2) {
        eh9 V;
        eh9 V2;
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

    @Override // pg9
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

    public final int f1(int i, yj2 yj2Var, bh9 bh9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, bh9Var);
        lb6 lb6Var = this.p;
        int G0 = G0(yj2Var, lb6Var, bh9Var, false) + lb6Var.g;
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

    @Override // pg9
    public int h(bh9 bh9Var) {
        return B0(bh9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        mb6 mb6Var = this.B;
        if (mb6Var != null) {
            mb6Var.a = -1;
        }
        k0();
    }

    @Override // pg9
    public int i(bh9 bh9Var) {
        return C0(bh9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        t28 t28Var;
        if (i != 0 && i != 1) {
            gi6.j(ps9.j(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                t28Var = new t28(this, (byte) 0);
            } else {
                if (i != 1) {
                    gi6.j("invalid orientation");
                    return;
                }
                t28Var = new t28(this, (byte) 1);
            }
            this.q = t28Var;
            this.C.a = t28Var;
            this.o = i;
            k0();
        }
    }

    @Override // pg9
    public int j(bh9 bh9Var) {
        return A0(bh9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // pg9
    public int k(bh9 bh9Var) {
        return B0(bh9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // pg9
    public int l(bh9 bh9Var) {
        return C0(bh9Var);
    }

    @Override // pg9
    public int l0(int i, yj2 yj2Var, bh9 bh9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, yj2Var, bh9Var);
    }

    public final void l1(int i, int i2, boolean z, bh9 bh9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(bh9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        lb6 lb6Var = this.p;
        int i3 = z2 ? max2 : max;
        lb6Var.h = i3;
        if (!z2) {
            max = max2;
        }
        lb6Var.i = max;
        if (z2) {
            lb6Var.h = this.q.g() + i3;
            View T0 = T0();
            lb6 lb6Var2 = this.p;
            lb6Var2.e = this.v ? -1 : 1;
            int G = pg9.G(T0);
            lb6 lb6Var3 = this.p;
            lb6Var2.d = G + lb6Var3.e;
            lb6Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            lb6 lb6Var4 = this.p;
            lb6Var4.h = this.q.j() + lb6Var4.h;
            lb6 lb6Var5 = this.p;
            lb6Var5.e = this.v ? 1 : -1;
            int G2 = pg9.G(U0);
            lb6 lb6Var6 = this.p;
            lb6Var5.d = G2 + lb6Var6.e;
            lb6Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        lb6 lb6Var7 = this.p;
        lb6Var7.c = i2;
        if (z) {
            lb6Var7.c = i2 - j;
        }
        lb6Var7.g = j;
    }

    @Override // pg9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        mb6 mb6Var = this.B;
        if (mb6Var != null) {
            mb6Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        lb6 lb6Var = this.p;
        lb6Var.e = this.v ? -1 : 1;
        lb6Var.d = i;
        lb6Var.f = 1;
        lb6Var.b = i2;
        lb6Var.g = TLObject.FLAG_31;
    }

    @Override // pg9
    public int n0(int i, yj2 yj2Var, bh9 bh9Var) {
        if (this.o) {
            return f1(i, yj2Var, bh9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        lb6 lb6Var = this.p;
        lb6Var.d = i;
        lb6Var.e = this.v ? 1 : -1;
        lb6Var.f = -1;
        lb6Var.b = i2;
        lb6Var.g = TLObject.FLAG_31;
    }

    @Override // pg9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(bh9 bh9Var, int[] iArr) {
        int i;
        int V0 = V0(bh9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(bh9 bh9Var, lb6 lb6Var, qo qoVar) {
        int i = lb6Var.d;
        if (i < 0 || i >= bh9Var.b()) {
            return;
        }
        qoVar.b(i, Math.max(0, lb6Var.g));
    }

    public nb6() {
        this(1, false);
    }

    public void Z0(yj2 yj2Var, bh9 bh9Var, jb6 jb6Var, int i) {
    }
}
