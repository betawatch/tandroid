// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h24 implements t45, rh9, p5a, nb4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n54 b;

    public /* synthetic */ h24(n54 n54Var, byte b) {
        this.a = b;
        this.b = n54Var;
    }

    @Override // p5a
    public final void a(int i) {
        int i2;
        a54 a54Var;
        byte b = this.a;
        n54 n54Var = this.b;
        switch (b) {
            case 2:
                t44 t44Var = n54Var.j0;
                int i3 = n54Var.d1;
                s44 s44Var = n54Var.o0;
                v44 v44Var = n54Var.l0;
                if (i != n54Var.t0 || !s44Var.y.isEmpty()) {
                    n54Var.i0.I0();
                    n54Var.q0.k(i, 0);
                    if (i == n54Var.s0 || i == n54Var.t0) {
                        n54Var.p0.d.setText("");
                        if (i != n54Var.t0 || (i2 = s44Var.J) < 1) {
                            o44 o44Var = n54Var.u1;
                            t44Var.g1((o44Var == null || !o44Var.A()) ? 1 : 0, 0);
                        } else {
                            t44Var.g1(i2, -bm.M(4.0f));
                        }
                        if (i == n54Var.t0) {
                            ArrayList arrayList = pk7.u1(i3).A3;
                            if (!arrayList.isEmpty()) {
                                v44Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = pk7.u1(i3).A3;
                        n54Var.k0.H((String) arrayList2.get(i - n54Var.u0));
                        int i4 = i - n54Var.u0;
                        if (i4 > 0) {
                            v44Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - n54Var.u0 < arrayList2.size() - 1) {
                            v44Var.a((String) arrayList2.get((i - n54Var.u0) + 1), true);
                        }
                    }
                    n54Var.D(2);
                    break;
                }
                break;
            default:
                a34 a34Var = n54Var.H0;
                ArrayList arrayList3 = n54Var.e1;
                b34 b34Var = n54Var.C0;
                f54 f54Var = n54Var.z0;
                w24 w24Var = n54Var.E0;
                if (!n54Var.T0) {
                    if (i != n54Var.I1) {
                        if (a34Var != null && (a54Var = a34Var.r) != null && a54Var.getSelectedCategory() != null) {
                            a34Var.b(null, false);
                            a54Var.Q1(null);
                        }
                        if (i != n54Var.G1) {
                            if (i != n54Var.H1) {
                                if (i != n54Var.J1) {
                                    int i5 = i - n54Var.F1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        n54Var.J0 = false;
                                        w24Var.I0();
                                        n54Var.F(f54Var.E(arrayList3.get(i5)), 0);
                                        n54Var.D(0);
                                        n54Var.m(0);
                                        int i6 = n54Var.H1;
                                        if (i6 <= 0 && (i6 = n54Var.G1) <= 0) {
                                            i6 = n54Var.F1;
                                        }
                                        b34Var.k(i, i6);
                                        n54Var.Y1 = false;
                                        n54Var.Y();
                                        break;
                                    }
                                } else {
                                    w24Var.I0();
                                    n54Var.F(f54Var.E("premium"), 0);
                                    n54Var.D(0);
                                    int i7 = n54Var.J1;
                                    b34Var.k(i7, i7 > 0 ? i7 : n54Var.F1);
                                    break;
                                }
                            } else {
                                w24Var.I0();
                                n54Var.F(f54Var.E("fav"), 0);
                                n54Var.D(0);
                                int i8 = n54Var.H1;
                                b34Var.k(i8, i8 > 0 ? i8 : n54Var.F1);
                                break;
                            }
                        } else {
                            w24Var.I0();
                            n54Var.F(f54Var.E("recent"), 0);
                            n54Var.D(0);
                            int i9 = n54Var.G1;
                            b34Var.k(i9, i9 > 0 ? i9 : n54Var.F1);
                            break;
                        }
                    } else {
                        n54Var.u1.g(new djc(n54Var.getContext(), new j34(n54Var), n54Var.y1, n54Var.z1, n54Var.A1, null, n54Var.a2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        String str;
        int i2;
        n54 n54Var = this.b;
        int i3 = n54Var.D1;
        int[] iArr = n54Var.E1;
        a44 a44Var = n54Var.Q;
        d04 d04Var = n54Var.C1;
        if (view instanceof w44) {
            w44 w44Var = (w44) view;
            if (w44Var.b) {
                View I = a44Var.I(view);
                cj9 W = I != null ? a44Var.W(I) : null;
                if (W != null && W.b() <= n54Var.getRecentEmoji().size()) {
                    n54Var.u1.n();
                }
                a44Var.I1(view);
                return true;
            }
            if (w44Var.getSpan() == null && (str = (String) w44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !w44Var.b ? (String) sy3.j.get(replace) : null;
                boolean z = xt2.a(replace, null, null) != null;
                if (z || l04.k.contains(replace)) {
                    n54Var.S1 = w44Var;
                    n54Var.V1 = n54Var.T1;
                    n54Var.W1 = n54Var.U1;
                    if (z) {
                        replace = n54.a(replace, str2);
                    } else {
                        int indexOf = xt2.a.indexOf(str2) + 1;
                        c04 c04Var = d04Var.c;
                        int[] iArr2 = c04Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            c04Var.invalidate();
                        }
                    }
                    d04Var.getClass();
                    c04 c04Var2 = d04Var.c;
                    int i4 = d04Var.e;
                    boolean z2 = xt2.a(replace, null, null) != null;
                    d04Var.d = z2;
                    Drawable[] drawableArr = c04Var2.b;
                    int[] iArr3 = c04Var2.n;
                    c04Var2.f = z2;
                    c04Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = xt2.a(replace, -1, -1);
                        drawableArr[1] = xt2.a(c04Var2.e, 0, -2);
                        drawableArr[2] = xt2.a(c04Var2.e, 1, -2);
                        drawableArr[3] = xt2.a(c04Var2.e, 2, -2);
                        drawableArr[4] = xt2.a(c04Var2.e, 3, -2);
                        drawableArr[5] = xt2.a(c04Var2.e, 4, -2);
                        drawableArr[6] = xt2.a(c04Var2.e, -2, 0);
                        drawableArr[7] = xt2.a(c04Var2.e, -2, 1);
                        drawableArr[8] = xt2.a(c04Var2.e, -2, 2);
                        drawableArr[9] = xt2.a(c04Var2.e, -2, 3);
                        drawableArr[10] = xt2.a(c04Var2.e, -2, 4);
                        Pair c = xt2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                c04Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                c04Var2.invalidate();
                            }
                            c04Var2.H = iArr3[0] == iArr3[1];
                        }
                        c04Var2.J = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = sy3.f(i5 != 0 ? n54.a(replace, (String) xt2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    c04Var2.invalidate();
                    d04Var.setWidth(bm.M((d04Var.d ? 3 : 0) + 30) + (i4 * 6));
                    d04Var.setHeight(((d04Var.d ? 2 : 1) * i4) + bm.M(d04Var.d ? 11.66f : 15.0f));
                    int M = bm.M((d04Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((d04Var.d ? 2 : 1) * i4) + bm.M(d04Var.d ? 11.66f : 15.0f);
                    w44Var.getLocationOnScreen(iArr);
                    if (d04Var.d) {
                        i2 = 0;
                    } else {
                        i2 = bm.M((r4 << 2) - (bm.S1() ? 5 : 1)) + (c04Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < bm.M(5.0f)) {
                        i2 = xr1.k(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = bm.q;
                        if (i6 > point.x - bm.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - bm.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = w44Var.getTop() < 0 ? w44Var.getTop() : 0;
                    c04Var2.setArrowX((bm.M(bm.S1() ? 30.0f : 22.0f) - i7) + ((int) bm.O(0.5f)));
                    d04Var.setFocusable(true);
                    d04Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    n54Var.h.requestDisallowInterceptTouchEvent(true);
                    a44Var.j1(true);
                    a44Var.I1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // t45
    public final void o(int i) {
        n54 n54Var = this.b;
        wt3 wt3Var = n54Var.j2;
        if (Build.VERSION.SDK_INT < 31 || wt3Var == null) {
            return;
        }
        if (q7e.a(i, 4)) {
            wt3Var.h(n54Var.m2.e());
        }
        wt3Var.e(n54Var.k2, n54Var.getWidth(), n54Var.getHeight());
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        this.b.R();
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
