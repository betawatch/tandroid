// default package

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class l86 extends cc9 {
    public int A;
    public k86 B;
    public final h86 C;
    public final i86 D;
    public byte E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public boolean o;
    public j86 p;
    public is2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public l86(int i, boolean z) {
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
        h86 h86Var = new h86();
        h86Var.c();
        this.C = h86Var;
        this.D = new i86();
        this.E = (byte) 2;
        this.F = new int[2];
        this.G = true;
        this.H = true;
        i1(i);
        j1(z);
    }

    public final int A0(oc9 oc9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        is2 is2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || oc9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((dc9) J0.getLayoutParams()).a() - ((dc9) I0.getLayoutParams()).a()) + 1;
        }
        return Math.min(is2Var.k(), is2Var.a(I0) - is2Var.d(J0));
    }

    public final int B0(oc9 oc9Var) {
        if (r() != 0) {
            F0();
            is2 is2Var = this.q;
            boolean z = this.x;
            boolean z2 = !z;
            View J0 = J0(z2);
            View I0 = I0(z2);
            boolean z3 = this.v;
            if (r() != 0 && oc9Var.b() != 0 && J0 != null && I0 != null) {
                int max = z3 ? Math.max(0, (oc9Var.b() - Math.max(((dc9) J0.getLayoutParams()).a(), ((dc9) I0.getLayoutParams()).a())) - 1) : Math.max(0, Math.min(((dc9) J0.getLayoutParams()).a(), ((dc9) I0.getLayoutParams()).a()));
                if (z) {
                    return Math.round((max * (Math.abs(is2Var.a(I0) - is2Var.d(J0)) / (Math.abs(((dc9) J0.getLayoutParams()).a() - ((dc9) I0.getLayoutParams()).a()) + 1))) + (is2Var.j() - is2Var.d(J0)));
                }
                return max;
            }
        }
        return 0;
    }

    public final int C0(oc9 oc9Var) {
        if (r() == 0) {
            return 0;
        }
        F0();
        is2 is2Var = this.q;
        boolean z = this.x;
        boolean z2 = !z;
        View J0 = J0(z2);
        View I0 = I0(z2);
        if (r() == 0 || oc9Var.b() == 0 || J0 == null || I0 == null) {
            return 0;
        }
        if (!z) {
            return oc9Var.b();
        }
        return (int) (((is2Var.a(I0) - is2Var.d(J0)) / (Math.abs(((dc9) J0.getLayoutParams()).a() - ((dc9) I0.getLayoutParams()).a()) + 1)) * oc9Var.b());
    }

    public final PointF D0(int i) {
        if (r() == 0) {
            return null;
        }
        int i2 = (i < cc9.G(q(0))) != this.v ? -1 : 1;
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
            j86 j86Var = new j86();
            j86Var.a = true;
            j86Var.h = 0;
            j86Var.i = 0;
            j86Var.k = null;
            this.p = j86Var;
        }
    }

    public final int G0(xh2 xh2Var, j86 j86Var, oc9 oc9Var, boolean z) {
        int i = j86Var.c;
        int i2 = j86Var.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                j86Var.g = i2 + i;
            }
            b1(xh2Var, j86Var);
        }
        int i3 = j86Var.c + j86Var.h;
        while (true) {
            if ((!j86Var.l && i3 <= 0) || !j86Var.b(oc9Var)) {
                break;
            }
            i86 i86Var = this.D;
            i86Var.a = 0;
            i86Var.b = false;
            i86Var.c = false;
            i86Var.d = false;
            Y0(xh2Var, oc9Var, j86Var, i86Var);
            if (!i86Var.b) {
                int i4 = j86Var.b;
                int i5 = i86Var.a;
                j86Var.b = (j86Var.f * i5) + i4;
                if (!i86Var.c || j86Var.k != null || !oc9Var.g) {
                    j86Var.c -= i5;
                    i3 -= i5;
                }
                int i6 = j86Var.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    j86Var.g = i7;
                    int i8 = j86Var.c;
                    if (i8 < 0) {
                        j86Var.g = i7 + i8;
                    }
                    b1(xh2Var, j86Var);
                }
                if (z && i86Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - j86Var.c;
    }

    public final int H0() {
        View O0 = O0(0, r(), true, false);
        if (O0 == null) {
            return -1;
        }
        return ((dc9) O0.getLayoutParams()).a();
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
        return ((dc9) O0.getLayoutParams()).a();
    }

    public final int L0() {
        View O0 = O0(r() - 1, -1, true, false);
        if (O0 == null) {
            return -1;
        }
        return ((dc9) O0.getLayoutParams()).a();
    }

    public final int M0() {
        View O0 = O0(r() - 1, -1, false, true);
        if (O0 == null) {
            return -1;
        }
        return ((dc9) O0.getLayoutParams()).a();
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
        return !this.o ? this.c.v(i, i2, i3, i4) : this.d.v(i, i2, i3, i4);
    }

    public final View O0(int i, int i2, boolean z, boolean z2) {
        F0();
        int i3 = ws7.q5;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        return !this.o ? this.c.v(i, i2, i4, i3) : this.d.v(i, i2, i4, i3);
    }

    public View P0(xh2 xh2Var, oc9 oc9Var, int i, int i2, int i3) {
        F0();
        int j = this.r ? 0 : this.q.j();
        int f = this.q.f();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View q = q(i);
            int G = cc9.G(q);
            if (G >= 0 && G < i3) {
                if (((dc9) q.getLayoutParams()).a.j()) {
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

    @Override // cc9
    public View Q(View view, int i, xh2 xh2Var, oc9 oc9Var) {
        int E0;
        e1();
        if (r() != 0 && (E0 = E0(i)) != Integer.MIN_VALUE) {
            F0();
            l1(E0, (int) (this.q.k() * 0.33333334f), false, oc9Var);
            j86 j86Var = this.p;
            j86Var.g = TLObject.FLAG_31;
            j86Var.a = false;
            G0(xh2Var, j86Var, oc9Var, true);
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

    public final int R0(int i, xh2 xh2Var, oc9 oc9Var, boolean z) {
        int f;
        int f2;
        if (!this.G || !this.H || (f = this.q.f() - i) <= 0) {
            return 0;
        }
        int i2 = -f1(-f, xh2Var, oc9Var);
        int i3 = i + i2;
        if (!z || (f2 = this.q.f() - i3) <= 0) {
            return i2;
        }
        this.q.p(f2);
        return f2 + i2;
    }

    public final int S0(int i, xh2 xh2Var, oc9 oc9Var, boolean z) {
        int W0;
        int j;
        if (!this.G || (W0 = i - W0()) <= 0) {
            return 0;
        }
        int i2 = -f1(W0, xh2Var, oc9Var);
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

    public int V0(oc9 oc9Var) {
        if (oc9Var.a != -1) {
            return this.q.k();
        }
        return 0;
    }

    public int W0() {
        return this.q.j();
    }

    public boolean X0() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = fqf.a;
        return recyclerView.getLayoutDirection() == 1;
    }

    public void Y0(xh2 xh2Var, oc9 oc9Var, j86 j86Var, i86 i86Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View c = j86Var.c(xh2Var);
        if (c == null) {
            i86Var.b = true;
            return;
        }
        dc9 dc9Var = (dc9) c.getLayoutParams();
        List list = j86Var.k;
        boolean z = this.v;
        int i5 = j86Var.f;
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
        i86Var.a = this.q.b(c);
        if (this.o) {
            if (X0()) {
                i4 = this.m - D();
                i2 = i4 - this.q.c(c);
            } else {
                int C = C();
                i4 = this.q.c(c) + C;
                i2 = C;
            }
            int i6 = j86Var.f;
            i3 = j86Var.b;
            int i7 = i86Var.a;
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
            int i9 = j86Var.f;
            int i10 = j86Var.b;
            int i11 = i86Var.a;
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
        cc9.N(c, i2, i3, i4, i);
        if (dc9Var.a.j() || dc9Var.a.m()) {
            i86Var.c = true;
        }
        i86Var.d = c.hasFocusable();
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
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a0(xh2 xh2Var, oc9 oc9Var) {
        View view;
        xh2 xh2Var2;
        View view2;
        View P0;
        l86 l86Var;
        int i;
        int d;
        l86 l86Var2;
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
        l86 l86Var3 = this;
        oc9 oc9Var2 = oc9Var;
        int i9 = -1;
        if (!(l86Var3.B == null && l86Var3.y == -1) && oc9Var2.b() == 0) {
            f0(xh2Var);
            return;
        }
        k86 k86Var = l86Var3.B;
        if (k86Var != null && (i8 = k86Var.a) >= 0) {
            l86Var3.y = i8;
        }
        l86Var3.F0();
        boolean z = false;
        l86Var3.p.a = false;
        l86Var3.e1();
        RecyclerView recyclerView = l86Var3.b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) l86Var3.a.d).contains(view)) {
            view = null;
        }
        h86 h86Var = l86Var3.C;
        if (h86Var.e && l86Var3.y == -1 && l86Var3.B == null) {
            if (view != null && (l86Var3.q.d(view) >= l86Var3.q.f() || l86Var3.q.a(view) <= l86Var3.q.j())) {
                h86Var.b(((dc9) view.getLayoutParams()).a(), view);
            }
            xh2Var2 = xh2Var;
            l86Var2 = l86Var3;
        } else {
            h86Var.c();
            h86Var.d = l86Var3.v ^ l86Var3.w;
            if (!oc9Var2.g && (i = l86Var3.y) != -1) {
                if (i < 0 || i >= oc9Var2.b()) {
                    l86Var3.y = -1;
                    l86Var3.A = TLObject.FLAG_31;
                } else {
                    int i10 = l86Var3.y;
                    h86Var.b = i10;
                    k86 k86Var2 = l86Var3.B;
                    if (k86Var2 != null && k86Var2.a >= 0) {
                        boolean z2 = k86Var2.c;
                        h86Var.d = z2;
                        is2 is2Var = l86Var3.q;
                        if (z2) {
                            h86Var.c = is2Var.f() - l86Var3.B.b;
                        } else {
                            h86Var.c = is2Var.j() + l86Var3.B.b;
                        }
                    } else if (l86Var3.A == Integer.MIN_VALUE) {
                        View m2 = l86Var3.m(i10);
                        if (m2 == null) {
                            if (l86Var3.r() > 0) {
                                h86Var.d = (l86Var3.y < cc9.G(l86Var3.q(0))) == l86Var3.z;
                            }
                            h86Var.a();
                        } else if (l86Var3.q.b(m2) > l86Var3.q.k()) {
                            h86Var.a();
                        } else {
                            int d3 = l86Var3.q.d(m2) - l86Var3.q.j();
                            is2 is2Var2 = l86Var3.q;
                            if (d3 < 0) {
                                h86Var.c = is2Var2.j();
                                h86Var.d = false;
                            } else if (is2Var2.f() - l86Var3.q.a(m2) < 0) {
                                h86Var.c = l86Var3.q.f();
                                h86Var.d = true;
                            } else {
                                boolean z3 = h86Var.d;
                                is2 is2Var3 = l86Var3.q;
                                if (z3) {
                                    int a = is2Var3.a(m2);
                                    is2 is2Var4 = l86Var3.q;
                                    d = (Integer.MIN_VALUE == is2Var4.a ? 0 : is2Var4.k() - is2Var4.a) + a;
                                } else {
                                    d = is2Var3.d(m2);
                                }
                                h86Var.c = d;
                            }
                        }
                    } else {
                        boolean z4 = l86Var3.z;
                        h86Var.d = z4;
                        is2 is2Var5 = l86Var3.q;
                        if (z4) {
                            h86Var.c = is2Var5.f() - l86Var3.A;
                        } else {
                            h86Var.c = is2Var5.j() + l86Var3.A;
                        }
                    }
                    xh2Var2 = xh2Var;
                    l86Var = l86Var3;
                    h86Var.e = true;
                    l86Var2 = l86Var;
                }
            }
            if (l86Var3.r() != 0) {
                RecyclerView recyclerView2 = l86Var3.b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) l86Var3.a.d).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    dc9 dc9Var = (dc9) view2.getLayoutParams();
                    if (!dc9Var.a.j() && dc9Var.a() >= 0 && dc9Var.a() < oc9Var2.b()) {
                        h86Var.b(((dc9) view2.getLayoutParams()).a(), view2);
                        xh2Var2 = xh2Var;
                        l86Var = l86Var3;
                        h86Var.e = true;
                        l86Var2 = l86Var;
                    }
                }
                if (l86Var3.s == l86Var3.w) {
                    boolean z5 = h86Var.d;
                    boolean z6 = l86Var3.v;
                    if (z5) {
                        P0 = z6 ? l86Var3.P0(xh2Var, oc9Var2, 0, l86Var3.r(), oc9Var2.b()) : P0(xh2Var, oc9Var, r() - 1, -1, oc9Var.b());
                        l86Var3 = this;
                        xh2Var2 = xh2Var;
                        oc9Var2 = oc9Var;
                    } else if (z6) {
                        l86 l86Var4 = this;
                        xh2Var2 = xh2Var;
                        oc9Var2 = oc9Var;
                        P0 = l86Var4.P0(xh2Var2, oc9Var2, r() - 1, -1, oc9Var.b());
                        l86Var3 = l86Var4;
                    } else {
                        l86 l86Var5 = this;
                        xh2Var2 = xh2Var;
                        oc9Var2 = oc9Var;
                        P0 = l86Var5.P0(xh2Var2, oc9Var2, 0, r(), oc9Var.b());
                        l86Var3 = l86Var5;
                    }
                    if (P0 != null) {
                        int a2 = ((dc9) P0.getLayoutParams()).a();
                        boolean z7 = h86Var.d;
                        is2 is2Var6 = (is2) h86Var.f;
                        if (z7) {
                            int a3 = is2Var6.a(P0);
                            is2 is2Var7 = (is2) h86Var.f;
                            h86Var.c = (Integer.MIN_VALUE == is2Var7.a ? 0 : is2Var7.k() - is2Var7.a) + a3;
                        } else {
                            h86Var.c = is2Var6.d(P0);
                        }
                        h86Var.b = a2;
                        l86Var = l86Var3;
                        if (!oc9Var2.g) {
                            boolean x0 = l86Var3.x0();
                            l86Var = l86Var3;
                            if (x0) {
                                if (l86Var3.q.d(P0) < l86Var3.q.f()) {
                                    int a4 = l86Var3.q.a(P0);
                                    int j = l86Var3.q.j();
                                    l86Var = l86Var3;
                                }
                                boolean z8 = h86Var.d;
                                is2 is2Var8 = l86Var3.q;
                                h86Var.c = z8 ? is2Var8.f() : is2Var8.j();
                                l86Var = l86Var3;
                            }
                        }
                        h86Var.e = true;
                        l86Var2 = l86Var;
                    }
                    h86Var.a();
                    h86Var.b = !l86Var3.w ? oc9Var2.b() - 1 : l86Var3.Q0();
                    l86Var = l86Var3;
                    h86Var.e = true;
                    l86Var2 = l86Var;
                }
            }
            xh2Var2 = xh2Var;
            h86Var.a();
            h86Var.b = !l86Var3.w ? oc9Var2.b() - 1 : l86Var3.Q0();
            l86Var = l86Var3;
            h86Var.e = true;
            l86Var2 = l86Var;
        }
        j86 j86Var = l86Var2.p;
        j86Var.f = j86Var.j >= 0 ? 1 : -1;
        int[] iArr = l86Var2.F;
        iArr[0] = 0;
        iArr[1] = 0;
        l86Var2.y0(oc9Var2, iArr);
        int j2 = l86Var2.q.j() + Math.max(0, iArr[0]);
        int g = l86Var2.q.g() + Math.max(0, iArr[1]);
        if (oc9Var2.g && (i6 = l86Var2.y) != -1 && l86Var2.A != Integer.MIN_VALUE && (m = l86Var2.m(i6)) != null) {
            boolean z9 = l86Var2.z;
            is2 is2Var9 = l86Var2.q;
            if (z9) {
                i7 = is2Var9.f() - l86Var2.q.a(m);
                d2 = l86Var2.A;
            } else {
                d2 = is2Var9.d(m) - l86Var2.q.j();
                i7 = l86Var2.A;
            }
            int i11 = i7 - d2;
            if (i11 > 0) {
                j2 += i11;
            } else {
                g -= i11;
            }
        }
        boolean z10 = h86Var.d;
        boolean z11 = l86Var2.v;
        if (!z10 ? !z11 : z11) {
            i9 = 1;
        }
        l86Var2.Z0(xh2Var2, oc9Var2, h86Var, i9);
        for (int r = l86Var2.r() - 1; r >= 0; r--) {
            View q = l86Var2.q(r);
            rc9 X = RecyclerView.X(q);
            if (X != null && !X.r()) {
                if (!X.h() || X.j() || l86Var2.b.x.b) {
                    l86Var2.q(r);
                    l86Var2.a.t(r);
                    xh2Var2.j(q);
                    l86Var2.b.f.P(X);
                } else {
                    l86Var2.i0(r);
                    xh2Var2.i(X);
                }
            }
        }
        l86Var2.p.l = l86Var2.q.h() == 0 && l86Var2.q.e() == 0;
        l86Var2.p.getClass();
        l86Var2.p.i = 0;
        boolean z12 = h86Var.d;
        int i12 = h86Var.b;
        if (z12) {
            l86Var2.n1(i12, h86Var.c);
            j86 j86Var2 = l86Var2.p;
            j86Var2.h = j2;
            l86Var2.G0(xh2Var2, j86Var2, oc9Var2, false);
            j86 j86Var3 = l86Var2.p;
            i3 = j86Var3.b;
            int i13 = j86Var3.d;
            int i14 = j86Var3.c;
            if (i14 > 0) {
                g += i14;
            }
            l86Var2.m1(h86Var.b, h86Var.c);
            j86 j86Var4 = l86Var2.p;
            j86Var4.h = g;
            j86Var4.d += j86Var4.e;
            l86Var2.G0(xh2Var2, j86Var4, oc9Var2, false);
            j86 j86Var5 = l86Var2.p;
            i2 = j86Var5.b;
            int i15 = j86Var5.c;
            if (i15 > 0) {
                l86Var2.n1(i13, i3);
                j86 j86Var6 = l86Var2.p;
                j86Var6.h = i15;
                l86Var2.G0(xh2Var2, j86Var6, oc9Var2, false);
                i3 = l86Var2.p.b;
            }
        } else {
            l86Var2.m1(i12, h86Var.c);
            j86 j86Var7 = l86Var2.p;
            j86Var7.h = g;
            l86Var2.G0(xh2Var2, j86Var7, oc9Var2, false);
            j86 j86Var8 = l86Var2.p;
            i2 = j86Var8.b;
            int i16 = j86Var8.d;
            int i17 = j86Var8.c;
            if (i17 > 0) {
                j2 += i17;
            }
            l86Var2.n1(h86Var.b, h86Var.c);
            j86 j86Var9 = l86Var2.p;
            j86Var9.h = j2;
            j86Var9.d += j86Var9.e;
            l86Var2.G0(xh2Var2, j86Var9, oc9Var2, false);
            j86 j86Var10 = l86Var2.p;
            i3 = j86Var10.b;
            int i18 = j86Var10.c;
            if (i18 > 0) {
                l86Var2.m1(i16, i2);
                j86 j86Var11 = l86Var2.p;
                j86Var11.h = i18;
                l86Var2.G0(xh2Var2, j86Var11, oc9Var2, false);
                i2 = l86Var2.p.b;
            }
        }
        if (l86Var2.r() > 0) {
            if (l86Var2.v ^ l86Var2.w) {
                int R02 = l86Var2.R0(i2, xh2Var2, oc9Var2, true);
                i4 = i3 + R02;
                i5 = i2 + R02;
                R0 = l86Var2.S0(i4, xh2Var2, oc9Var2, false);
            } else {
                int S0 = l86Var2.S0(i3, xh2Var2, oc9Var2, true);
                i4 = i3 + S0;
                i5 = i2 + S0;
                R0 = l86Var2.R0(i5, xh2Var2, oc9Var2, false);
            }
            i3 = i4 + R0;
            i2 = i5 + R0;
        }
        if (oc9Var2.k && l86Var2.r() != 0 && !oc9Var2.g && l86Var2.x0()) {
            List list2 = (List) xh2Var2.f;
            int size = list2.size();
            int G = cc9.G(l86Var2.q(0));
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < size) {
                rc9 rc9Var = (rc9) list2.get(i19);
                boolean j3 = rc9Var.j();
                View view3 = rc9Var.a;
                if (!j3) {
                    boolean z13 = rc9Var.c() < G ? true : z;
                    boolean z14 = l86Var2.v;
                    is2 is2Var10 = l86Var2.q;
                    if (z13 != z14) {
                        i20 += is2Var10.b(view3);
                    } else {
                        i21 += is2Var10.b(view3);
                    }
                }
                i19++;
                z = false;
            }
            l86Var2.p.k = list2;
            if (i20 > 0) {
                l86Var2.n1(cc9.G(l86Var2.U0()), i3);
                j86 j86Var12 = l86Var2.p;
                j86Var12.h = i20;
                r5 = 0;
                j86Var12.c = 0;
                j86Var12.a(null);
                l86Var2.G0(xh2Var2, l86Var2.p, oc9Var2, false);
            } else {
                r5 = 0;
            }
            if (i21 > 0) {
                l86Var2.m1(cc9.G(l86Var2.T0()), i2);
                j86 j86Var13 = l86Var2.p;
                j86Var13.h = i21;
                j86Var13.c = r5;
                list = null;
                j86Var13.a(null);
                l86Var2.G0(xh2Var2, l86Var2.p, oc9Var2, r5);
            } else {
                list = null;
            }
            l86Var2.p.k = list;
        }
        if (oc9Var2.g) {
            h86Var.c();
        } else {
            is2 is2Var11 = l86Var2.q;
            is2Var11.a = is2Var11.k();
        }
        l86Var2.s = l86Var2.w;
    }

    public void a1(View view, View view2, int i, int i2) {
        b("Cannot drop a view during a scroll or layout calculation");
        F0();
        e1();
        int G = cc9.G(view);
        int G2 = cc9.G(view2);
        char c = G < G2 ? (char) 1 : (char) 65535;
        boolean z = this.v;
        is2 is2Var = this.q;
        if (z) {
            if (c == 1) {
                g1(G2, is2Var.f() - (this.q.b(view) + this.q.d(view2)));
                return;
            } else {
                g1(G2, is2Var.f() - this.q.a(view2));
                return;
            }
        }
        if (c == 65535) {
            g1(G2, is2Var.d(view2));
        } else {
            g1(G2, is2Var.a(view2) - this.q.b(view));
        }
    }

    @Override // cc9
    public final void b(String str) {
        RecyclerView recyclerView;
        if (this.B != null || (recyclerView = this.b) == null) {
            return;
        }
        recyclerView.n(str);
    }

    @Override // cc9
    public void b0(oc9 oc9Var) {
        this.B = null;
        this.y = -1;
        this.A = TLObject.FLAG_31;
        this.C.c();
    }

    public final void b1(xh2 xh2Var, j86 j86Var) {
        rc9 W;
        rc9 W2;
        if (!j86Var.a || j86Var.l) {
            return;
        }
        int i = j86Var.g;
        int i2 = j86Var.i;
        if (j86Var.f != -1) {
            d1(xh2Var, i, i2);
            return;
        }
        int r = r();
        if (i >= 0) {
            int e = (this.q.e() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < r; i3++) {
                    View q = q(i3);
                    if (q != null && (W2 = this.b.W(q)) != null && !W2.r() && (this.q.d(q) < e || this.q.m(q) < e)) {
                        c1(xh2Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = r - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View q2 = q(i5);
                if (q2 != null && (W = this.b.W(q2)) != null && !W.r() && (this.q.d(q2) < e || this.q.m(q2) < e)) {
                    c1(xh2Var, i4, i5);
                    return;
                }
            }
        }
    }

    public final void c1(xh2 xh2Var, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    h0(i, xh2Var);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    h0(i3, xh2Var);
                }
            }
        }
    }

    @Override // cc9
    public final boolean d() {
        return (this.u || this.o) ? false : true;
    }

    @Override // cc9
    public final k86 d0() {
        k86 k86Var = this.B;
        if (k86Var != null) {
            k86 k86Var2 = new k86();
            k86Var2.a = k86Var.a;
            k86Var2.b = k86Var.b;
            k86Var2.c = k86Var.c;
            return k86Var2;
        }
        k86 k86Var3 = new k86();
        if (r() <= 0) {
            k86Var3.a = -1;
            return k86Var3;
        }
        F0();
        boolean z = this.s ^ this.v;
        k86Var3.c = z;
        if (z) {
            View T0 = T0();
            k86Var3.b = this.q.f() - this.q.a(T0);
            k86Var3.a = ((dc9) T0.getLayoutParams()).a();
            return k86Var3;
        }
        View U0 = U0();
        k86Var3.a = cc9.G(U0);
        k86Var3.b = this.q.d(U0) - this.q.j();
        return k86Var3;
    }

    public void d1(xh2 xh2Var, int i, int i2) {
        rc9 W;
        rc9 W2;
        if (i >= 0) {
            int i3 = i - i2;
            int r = r();
            if (!this.v) {
                for (int i4 = 0; i4 < r; i4++) {
                    View q = q(i4);
                    if (q != null && (W = this.b.W(q)) != null && !W.r() && (this.q.a(q) > i3 || this.q.l(q) > i3)) {
                        c1(xh2Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = r - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View q2 = q(i6);
                if (q2 != null && (W2 = this.b.W(q2)) != null && !W2.r() && (this.q.a(q2) > i3 || this.q.l(q2) > i3)) {
                    c1(xh2Var, i5, i6);
                    return;
                }
            }
        }
    }

    @Override // cc9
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

    public final int f1(int i, xh2 xh2Var, oc9 oc9Var) {
        if (r() == 0 || i == 0) {
            return 0;
        }
        F0();
        this.p.a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        l1(i2, abs, true, oc9Var);
        j86 j86Var = this.p;
        int G0 = G0(xh2Var, j86Var, oc9Var, false) + j86Var.g;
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

    @Override // cc9
    public int h(oc9 oc9Var) {
        return B0(oc9Var);
    }

    public void h1(int i, int i2, boolean z) {
        if (this.y == i && this.A == i2 && this.z == z) {
            return;
        }
        this.y = i;
        this.A = i2;
        this.z = z;
        k86 k86Var = this.B;
        if (k86Var != null) {
            k86Var.a = -1;
        }
        k0();
    }

    @Override // cc9
    public int i(oc9 oc9Var) {
        return C0(oc9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(int i) {
        i08 i08Var;
        if (i != 0 && i != 1) {
            qf6.j(loa.k(i, "invalid orientation:"));
            return;
        }
        b(null);
        if (i != this.o || this.q == null) {
            if (i == 0) {
                i08Var = new i08(this, (byte) 0);
            } else {
                if (i != 1) {
                    qf6.j("invalid orientation");
                    return;
                }
                i08Var = new i08(this, (byte) 1);
            }
            this.q = i08Var;
            this.C.f = i08Var;
            this.o = i;
            k0();
        }
    }

    @Override // cc9
    public int j(oc9 oc9Var) {
        return A0(oc9Var);
    }

    public void j1(boolean z) {
        b(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        k0();
    }

    @Override // cc9
    public int k(oc9 oc9Var) {
        return B0(oc9Var);
    }

    public void k1(boolean z) {
        b(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        k0();
    }

    @Override // cc9
    public int l(oc9 oc9Var) {
        return C0(oc9Var);
    }

    @Override // cc9
    public int l0(int i, xh2 xh2Var, oc9 oc9Var) {
        if (this.o) {
            return 0;
        }
        return f1(i, xh2Var, oc9Var);
    }

    public final void l1(int i, int i2, boolean z, oc9 oc9Var) {
        int j;
        this.p.l = this.q.h() == 0 && this.q.e() == 0;
        this.p.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(oc9Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        j86 j86Var = this.p;
        int i3 = z2 ? max2 : max;
        j86Var.h = i3;
        if (!z2) {
            max = max2;
        }
        j86Var.i = max;
        if (z2) {
            j86Var.h = this.q.g() + i3;
            View T0 = T0();
            j86 j86Var2 = this.p;
            j86Var2.e = this.v ? -1 : 1;
            int G = cc9.G(T0);
            j86 j86Var3 = this.p;
            j86Var2.d = G + j86Var3.e;
            j86Var3.b = this.q.a(T0);
            j = this.q.a(T0) - this.q.f();
        } else {
            View U0 = U0();
            j86 j86Var4 = this.p;
            j86Var4.h = this.q.j() + j86Var4.h;
            j86 j86Var5 = this.p;
            j86Var5.e = this.v ? 1 : -1;
            int G2 = cc9.G(U0);
            j86 j86Var6 = this.p;
            j86Var5.d = G2 + j86Var6.e;
            j86Var6.b = this.q.d(U0);
            j = (-this.q.d(U0)) + this.q.j();
        }
        j86 j86Var7 = this.p;
        j86Var7.c = i2;
        if (z) {
            j86Var7.c = i2 - j;
        }
        j86Var7.g = j;
    }

    @Override // cc9
    public final void m0(int i) {
        this.y = i;
        this.A = TLObject.FLAG_31;
        k86 k86Var = this.B;
        if (k86Var != null) {
            k86Var.a = -1;
        }
        k0();
    }

    public final void m1(int i, int i2) {
        this.p.c = this.q.f() - i2;
        j86 j86Var = this.p;
        j86Var.e = this.v ? -1 : 1;
        j86Var.d = i;
        j86Var.f = 1;
        j86Var.b = i2;
        j86Var.g = TLObject.FLAG_31;
    }

    @Override // cc9
    public int n0(int i, xh2 xh2Var, oc9 oc9Var) {
        if (this.o) {
            return f1(i, xh2Var, oc9Var);
        }
        return 0;
    }

    public final void n1(int i, int i2) {
        this.p.c = i2 - this.q.j();
        j86 j86Var = this.p;
        j86Var.d = i;
        j86Var.e = this.v ? 1 : -1;
        j86Var.f = -1;
        j86Var.b = i2;
        j86Var.g = TLObject.FLAG_31;
    }

    @Override // cc9
    public boolean x0() {
        return this.B == null && this.s == this.w;
    }

    public void y0(oc9 oc9Var, int[] iArr) {
        int i;
        int V0 = V0(oc9Var);
        if (this.p.f == -1) {
            i = 0;
        } else {
            i = V0;
            V0 = 0;
        }
        iArr[0] = V0;
        iArr[1] = i;
    }

    public void z0(oc9 oc9Var, j86 j86Var, ep epVar) {
        int i = j86Var.d;
        if (i < 0 || i >= oc9Var.b()) {
            return;
        }
        epVar.b(i, Math.max(0, j86Var.g));
    }

    public l86() {
        this(1, false);
    }

    public void Z0(xh2 xh2Var, oc9 oc9Var, h86 h86Var, int i) {
    }
}
