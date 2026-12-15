// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i24 implements k45, wf9, v3a, qb4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p54 b;

    public /* synthetic */ i24(p54 p54Var, byte b) {
        this.a = b;
        this.b = p54Var;
    }

    @Override // v3a
    public final void a(int i) {
        int i2;
        c54 c54Var;
        byte b = this.a;
        p54 p54Var = this.b;
        switch (b) {
            case 2:
                v44 v44Var = p54Var.j0;
                int i3 = p54Var.d1;
                u44 u44Var = p54Var.o0;
                x44 x44Var = p54Var.l0;
                if (i != p54Var.t0 || !u44Var.y.isEmpty()) {
                    p54Var.i0.H0();
                    p54Var.q0.k(i, 0);
                    if (i == p54Var.s0 || i == p54Var.t0) {
                        p54Var.p0.d.setText("");
                        if (i != p54Var.t0 || (i2 = u44Var.J) < 1) {
                            q44 q44Var = p54Var.u1;
                            v44Var.g1((q44Var == null || !q44Var.A()) ? 1 : 0, 0);
                        } else {
                            v44Var.g1(i2, -bm.M(4.0f));
                        }
                        if (i == p54Var.t0) {
                            ArrayList arrayList = oj7.s1(i3).A3;
                            if (!arrayList.isEmpty()) {
                                x44Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = oj7.s1(i3).A3;
                        p54Var.k0.H((String) arrayList2.get(i - p54Var.u0));
                        int i4 = i - p54Var.u0;
                        if (i4 > 0) {
                            x44Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - p54Var.u0 < arrayList2.size() - 1) {
                            x44Var.a((String) arrayList2.get((i - p54Var.u0) + 1), true);
                        }
                    }
                    p54Var.D(2);
                    break;
                }
                break;
            default:
                b34 b34Var = p54Var.H0;
                ArrayList arrayList3 = p54Var.e1;
                c34 c34Var = p54Var.C0;
                h54 h54Var = p54Var.z0;
                x24 x24Var = p54Var.E0;
                if (!p54Var.T0) {
                    if (i != p54Var.I1) {
                        if (b34Var != null && (c54Var = b34Var.r) != null && c54Var.getSelectedCategory() != null) {
                            b34Var.b(null, false);
                            c54Var.P1(null);
                        }
                        if (i != p54Var.G1) {
                            if (i != p54Var.H1) {
                                if (i != p54Var.J1) {
                                    int i5 = i - p54Var.F1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        p54Var.J0 = false;
                                        x24Var.H0();
                                        p54Var.G(h54Var.E(arrayList3.get(i5)), 0);
                                        p54Var.D(0);
                                        p54Var.m(0);
                                        int i6 = p54Var.H1;
                                        if (i6 <= 0 && (i6 = p54Var.G1) <= 0) {
                                            i6 = p54Var.F1;
                                        }
                                        c34Var.k(i, i6);
                                        p54Var.Y1 = false;
                                        p54Var.Z();
                                        break;
                                    }
                                } else {
                                    x24Var.H0();
                                    p54Var.G(h54Var.E("premium"), 0);
                                    p54Var.D(0);
                                    int i7 = p54Var.J1;
                                    c34Var.k(i7, i7 > 0 ? i7 : p54Var.F1);
                                    break;
                                }
                            } else {
                                x24Var.H0();
                                p54Var.G(h54Var.E("fav"), 0);
                                p54Var.D(0);
                                int i8 = p54Var.H1;
                                c34Var.k(i8, i8 > 0 ? i8 : p54Var.F1);
                                break;
                            }
                        } else {
                            x24Var.H0();
                            p54Var.G(h54Var.E("recent"), 0);
                            p54Var.D(0);
                            int i9 = p54Var.G1;
                            c34Var.k(i9, i9 > 0 ? i9 : p54Var.F1);
                            break;
                        }
                    } else {
                        p54Var.u1.g(new ogc(p54Var.getContext(), new k34(p54Var), p54Var.y1, p54Var.z1, p54Var.A1, null, p54Var.a2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        String str;
        int i2;
        p54 p54Var = this.b;
        int i3 = p54Var.D1;
        int[] iArr = p54Var.E1;
        c44 c44Var = p54Var.Q;
        d04 d04Var = p54Var.C1;
        if (view instanceof y44) {
            y44 y44Var = (y44) view;
            if (y44Var.c) {
                View H = c44Var.H(view);
                hh9 V = H != null ? c44Var.V(H) : null;
                if (V != null && V.b() <= p54Var.getRecentEmoji().size()) {
                    p54Var.u1.n();
                }
                c44Var.H1(view);
                return true;
            }
            if (y44Var.getSpan() == null && (str = (String) y44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !y44Var.c ? (String) ry3.j.get(replace) : null;
                boolean z = zt2.a(replace, null, null) != null;
                if (z || l04.k.contains(replace)) {
                    p54Var.S1 = y44Var;
                    p54Var.V1 = p54Var.T1;
                    p54Var.W1 = p54Var.U1;
                    if (z) {
                        replace = p54.c(replace, str2);
                    } else {
                        int indexOf = zt2.a.indexOf(str2) + 1;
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
                    boolean z2 = zt2.a(replace, null, null) != null;
                    d04Var.d = z2;
                    Drawable[] drawableArr = c04Var2.b;
                    int[] iArr3 = c04Var2.n;
                    c04Var2.f = z2;
                    c04Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = zt2.a(replace, -1, -1);
                        drawableArr[1] = zt2.a(c04Var2.e, 0, -2);
                        drawableArr[2] = zt2.a(c04Var2.e, 1, -2);
                        drawableArr[3] = zt2.a(c04Var2.e, 2, -2);
                        drawableArr[4] = zt2.a(c04Var2.e, 3, -2);
                        drawableArr[5] = zt2.a(c04Var2.e, 4, -2);
                        drawableArr[6] = zt2.a(c04Var2.e, -2, 0);
                        drawableArr[7] = zt2.a(c04Var2.e, -2, 1);
                        drawableArr[8] = zt2.a(c04Var2.e, -2, 2);
                        drawableArr[9] = zt2.a(c04Var2.e, -2, 3);
                        drawableArr[10] = zt2.a(c04Var2.e, -2, 4);
                        Pair c = zt2.c(replace);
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
                            drawableArr[i5] = ry3.f(i5 != 0 ? p54.c(replace, (String) zt2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    c04Var2.invalidate();
                    d04Var.setWidth(bm.M((d04Var.d ? 3 : 0) + 30) + (i4 * 6));
                    d04Var.setHeight(((d04Var.d ? 2 : 1) * i4) + bm.M(d04Var.d ? 11.66f : 15.0f));
                    int M = bm.M((d04Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((d04Var.d ? 2 : 1) * i4) + bm.M(d04Var.d ? 11.66f : 15.0f);
                    y44Var.getLocationOnScreen(iArr);
                    if (d04Var.d) {
                        i2 = 0;
                    } else {
                        i2 = bm.M((r4 << 2) - (bm.R1() ? 5 : 1)) + (c04Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < bm.M(5.0f)) {
                        i2 = ds1.k(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = bm.q;
                        if (i6 > point.x - bm.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - bm.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = y44Var.getTop() < 0 ? y44Var.getTop() : 0;
                    c04Var2.setArrowX((bm.M(bm.R1() ? 30.0f : 22.0f) - i7) + ((int) bm.O(0.5f)));
                    d04Var.setFocusable(true);
                    d04Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    p54Var.h.requestDisallowInterceptTouchEvent(true);
                    c44Var.i1(true);
                    c44Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // k45
    public final void q(int i) {
        p54 p54Var = this.b;
        tt3 tt3Var = p54Var.k2;
        if (Build.VERSION.SDK_INT < 31 || tt3Var == null) {
            return;
        }
        if (n4e.a(i, 4)) {
            tt3Var.h(p54Var.n2.e());
        }
        tt3Var.e(p54Var.l2, p54Var.getWidth(), p54Var.getHeight());
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        this.b.S();
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
