// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m04 implements k05, k99, nx9, v94 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t34 b;

    public /* synthetic */ m04(t34 t34Var, byte b) {
        this.a = b;
        this.b = t34Var;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        this.b.R();
    }

    @Override // nx9
    public final void a(int i) {
        int i2;
        g34 g34Var;
        byte b = this.a;
        t34 t34Var = this.b;
        switch (b) {
            case 2:
                z24 z24Var = t34Var.j0;
                int i3 = t34Var.d1;
                y24 y24Var = t34Var.o0;
                b34 b34Var = t34Var.l0;
                if (i != t34Var.t0 || !y24Var.y.isEmpty()) {
                    t34Var.i0.E0();
                    t34Var.q0.k(i, 0);
                    if (i == t34Var.s0 || i == t34Var.t0) {
                        t34Var.p0.d.setText("");
                        if (i != t34Var.t0 || (i2 = y24Var.J) < 1) {
                            u24 u24Var = t34Var.u1;
                            z24Var.g1((u24Var == null || !u24Var.A()) ? 1 : 0, 0);
                        } else {
                            z24Var.g1(i2, -hm.L(4.0f));
                        }
                        if (i == t34Var.t0) {
                            ArrayList arrayList = ye7.t1(i3).y3;
                            if (!arrayList.isEmpty()) {
                                b34Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = ye7.t1(i3).y3;
                        t34Var.k0.H((String) arrayList2.get(i - t34Var.u0));
                        int i4 = i - t34Var.u0;
                        if (i4 > 0) {
                            b34Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - t34Var.u0 < arrayList2.size() - 1) {
                            b34Var.a((String) arrayList2.get((i - t34Var.u0) + 1), true);
                        }
                    }
                    t34Var.D(2);
                    break;
                }
                break;
            default:
                f14 f14Var = t34Var.H0;
                ArrayList arrayList3 = t34Var.e1;
                g14 g14Var = t34Var.C0;
                l34 l34Var = t34Var.z0;
                b14 b14Var = t34Var.E0;
                if (!t34Var.T0) {
                    if (i != t34Var.I1) {
                        if (f14Var != null && (g34Var = f14Var.r) != null && g34Var.getSelectedCategory() != null) {
                            f14Var.b(null, false);
                            g34Var.K1(null);
                        }
                        if (i != t34Var.G1) {
                            if (i != t34Var.H1) {
                                if (i != t34Var.J1) {
                                    int i5 = i - t34Var.F1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        t34Var.J0 = false;
                                        b14Var.E0();
                                        t34Var.F(l34Var.E(arrayList3.get(i5)), 0);
                                        t34Var.D(0);
                                        t34Var.m(0);
                                        int i6 = t34Var.H1;
                                        if (i6 <= 0 && (i6 = t34Var.G1) <= 0) {
                                            i6 = t34Var.F1;
                                        }
                                        g14Var.k(i, i6);
                                        t34Var.Y1 = false;
                                        t34Var.Z();
                                        break;
                                    }
                                } else {
                                    b14Var.E0();
                                    t34Var.F(l34Var.E("premium"), 0);
                                    t34Var.D(0);
                                    int i7 = t34Var.J1;
                                    g14Var.k(i7, i7 > 0 ? i7 : t34Var.F1);
                                    break;
                                }
                            } else {
                                b14Var.E0();
                                t34Var.F(l34Var.E("fav"), 0);
                                t34Var.D(0);
                                int i8 = t34Var.H1;
                                g14Var.k(i8, i8 > 0 ? i8 : t34Var.F1);
                                break;
                            }
                        } else {
                            b14Var.E0();
                            t34Var.F(l34Var.E("recent"), 0);
                            t34Var.D(0);
                            int i9 = t34Var.G1;
                            g14Var.k(i9, i9 > 0 ? i9 : t34Var.F1);
                            break;
                        }
                    } else {
                        t34Var.u1.g(new e9c(t34Var.getContext(), new o14(t34Var), t34Var.y1, t34Var.z1, t34Var.A1, null, t34Var.a2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // k99
    public final boolean d(int i, View view) {
        String str;
        int i2;
        t34 t34Var = this.b;
        int i3 = t34Var.D1;
        int[] iArr = t34Var.E1;
        g24 g24Var = t34Var.Q;
        hy3 hy3Var = t34Var.C1;
        if (view instanceof c34) {
            c34 c34Var = (c34) view;
            if (c34Var.c) {
                View G = g24Var.G(view);
                xa9 U = G != null ? g24Var.U(G) : null;
                if (U != null && U.b() <= t34Var.getRecentEmoji().size()) {
                    t34Var.u1.n();
                }
                g24Var.C1(view);
                return true;
            }
            if (c34Var.getSpan() == null && (str = (String) c34Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !c34Var.c ? (String) uw3.j.get(replace) : null;
                boolean z = ps2.a(replace, null, null) != null;
                if (z || py3.l.contains(replace)) {
                    t34Var.S1 = c34Var;
                    t34Var.V1 = t34Var.T1;
                    t34Var.W1 = t34Var.U1;
                    if (z) {
                        replace = t34.c(replace, str2);
                    } else {
                        int indexOf = ps2.a.indexOf(str2) + 1;
                        gy3 gy3Var = hy3Var.c;
                        int[] iArr2 = gy3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            gy3Var.invalidate();
                        }
                    }
                    hy3Var.getClass();
                    gy3 gy3Var2 = hy3Var.c;
                    int i4 = hy3Var.e;
                    boolean z2 = ps2.a(replace, null, null) != null;
                    hy3Var.d = z2;
                    Drawable[] drawableArr = gy3Var2.b;
                    int[] iArr3 = gy3Var2.n;
                    gy3Var2.f = z2;
                    gy3Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = ps2.a(replace, -1, -1);
                        drawableArr[1] = ps2.a(gy3Var2.e, 0, -2);
                        drawableArr[2] = ps2.a(gy3Var2.e, 1, -2);
                        drawableArr[3] = ps2.a(gy3Var2.e, 2, -2);
                        drawableArr[4] = ps2.a(gy3Var2.e, 3, -2);
                        drawableArr[5] = ps2.a(gy3Var2.e, 4, -2);
                        drawableArr[6] = ps2.a(gy3Var2.e, -2, 0);
                        drawableArr[7] = ps2.a(gy3Var2.e, -2, 1);
                        drawableArr[8] = ps2.a(gy3Var2.e, -2, 2);
                        drawableArr[9] = ps2.a(gy3Var2.e, -2, 3);
                        drawableArr[10] = ps2.a(gy3Var2.e, -2, 4);
                        Pair c = ps2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                gy3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                gy3Var2.invalidate();
                            }
                            gy3Var2.H = iArr3[0] == iArr3[1];
                        }
                        gy3Var2.J = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = uw3.f(i5 != 0 ? t34.c(replace, (String) ps2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    gy3Var2.invalidate();
                    hy3Var.setWidth(hm.L((hy3Var.d ? 3 : 0) + 30) + (i4 * 6));
                    hy3Var.setHeight(((hy3Var.d ? 2 : 1) * i4) + hm.L(hy3Var.d ? 11.66f : 15.0f));
                    int L = hm.L((hy3Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int L2 = ((hy3Var.d ? 2 : 1) * i4) + hm.L(hy3Var.d ? 11.66f : 15.0f);
                    c34Var.getLocationOnScreen(iArr);
                    if (hy3Var.d) {
                        i2 = 0;
                    } else {
                        i2 = hm.L((r4 << 2) - (hm.O1() ? 5 : 1)) + (gy3Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < hm.L(5.0f)) {
                        i2 = b10.A(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + L;
                        Point point = hm.q;
                        if (i6 > point.x - hm.L(5.0f)) {
                            i2 += ((iArr[0] - i2) + L) - (point.x - hm.L(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = c34Var.getTop() < 0 ? c34Var.getTop() : 0;
                    gy3Var2.setArrowX((hm.L(hm.O1() ? 30.0f : 22.0f) - i7) + ((int) hm.N(0.5f)));
                    hy3Var.setFocusable(true);
                    hy3Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - L2)) - top);
                    t34Var.h.requestDisallowInterceptTouchEvent(true);
                    g24Var.g1(true);
                    g24Var.C1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // k05
    public final void p(int i) {
        t34 t34Var = this.b;
        as3 as3Var = t34Var.k2;
        if (Build.VERSION.SDK_INT < 31 || as3Var == null) {
            return;
        }
        if (nwd.a(i, 4)) {
            as3Var.h(t34Var.n2.e());
        }
        as3Var.e(t34Var.l2, t34Var.getWidth(), t34Var.getHeight());
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
