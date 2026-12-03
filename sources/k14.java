// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k14 implements a25, cc9, f0a, ta4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r44 b;

    public /* synthetic */ k14(r44 r44Var, byte b) {
        this.a = b;
        this.b = r44Var;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        this.b.S();
    }

    @Override // f0a
    public final void a(int i) {
        int i2;
        e44 e44Var;
        byte b = this.a;
        r44 r44Var = this.b;
        switch (b) {
            case 2:
                x34 x34Var = r44Var.j0;
                int i3 = r44Var.d1;
                w34 w34Var = r44Var.o0;
                z34 z34Var = r44Var.l0;
                if (i != r44Var.t0 || !w34Var.y.isEmpty()) {
                    r44Var.i0.G0();
                    r44Var.q0.k(i, 0);
                    if (i == r44Var.s0 || i == r44Var.t0) {
                        r44Var.p0.d.setText("");
                        if (i != r44Var.t0 || (i2 = w34Var.J) < 1) {
                            s34 s34Var = r44Var.u1;
                            x34Var.g1((s34Var == null || !s34Var.A()) ? 1 : 0, 0);
                        } else {
                            x34Var.g1(i2, -ol.M(4.0f));
                        }
                        if (i == r44Var.t0) {
                            ArrayList arrayList = zg7.s1(i3).y3;
                            if (!arrayList.isEmpty()) {
                                z34Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = zg7.s1(i3).y3;
                        r44Var.k0.H((String) arrayList2.get(i - r44Var.u0));
                        int i4 = i - r44Var.u0;
                        if (i4 > 0) {
                            z34Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - r44Var.u0 < arrayList2.size() - 1) {
                            z34Var.a((String) arrayList2.get((i - r44Var.u0) + 1), true);
                        }
                    }
                    r44Var.C(2);
                    break;
                }
                break;
            default:
                d24 d24Var = r44Var.H0;
                ArrayList arrayList3 = r44Var.e1;
                e24 e24Var = r44Var.C0;
                j44 j44Var = r44Var.z0;
                z14 z14Var = r44Var.E0;
                if (!r44Var.T0) {
                    if (i != r44Var.I1) {
                        if (d24Var != null && (e44Var = d24Var.r) != null && e44Var.getSelectedCategory() != null) {
                            d24Var.b(null, false);
                            e44Var.P1(null);
                        }
                        if (i != r44Var.G1) {
                            if (i != r44Var.H1) {
                                if (i != r44Var.J1) {
                                    int i5 = i - r44Var.F1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        r44Var.J0 = false;
                                        z14Var.G0();
                                        r44Var.F(j44Var.E(arrayList3.get(i5)), 0);
                                        r44Var.C(0);
                                        r44Var.m(0);
                                        int i6 = r44Var.H1;
                                        if (i6 <= 0 && (i6 = r44Var.G1) <= 0) {
                                            i6 = r44Var.F1;
                                        }
                                        e24Var.k(i, i6);
                                        r44Var.Y1 = false;
                                        r44Var.Z();
                                        break;
                                    }
                                } else {
                                    z14Var.G0();
                                    r44Var.F(j44Var.E("premium"), 0);
                                    r44Var.C(0);
                                    int i7 = r44Var.J1;
                                    e24Var.k(i7, i7 > 0 ? i7 : r44Var.F1);
                                    break;
                                }
                            } else {
                                z14Var.G0();
                                r44Var.F(j44Var.E("fav"), 0);
                                r44Var.C(0);
                                int i8 = r44Var.H1;
                                e24Var.k(i8, i8 > 0 ? i8 : r44Var.F1);
                                break;
                            }
                        } else {
                            z14Var.G0();
                            r44Var.F(j44Var.E("recent"), 0);
                            r44Var.C(0);
                            int i9 = r44Var.G1;
                            e24Var.k(i9, i9 > 0 ? i9 : r44Var.F1);
                            break;
                        }
                    } else {
                        r44Var.u1.g(new bcc(r44Var.getContext(), new m24(r44Var), r44Var.y1, r44Var.z1, r44Var.A1, null, r44Var.a2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        String str;
        int i2;
        r44 r44Var = this.b;
        int i3 = r44Var.D1;
        int[] iArr = r44Var.E1;
        e34 e34Var = r44Var.Q;
        ez3 ez3Var = r44Var.C1;
        if (view instanceof a44) {
            a44 a44Var = (a44) view;
            if (a44Var.c) {
                View G = e34Var.G(view);
                pd9 U = G != null ? e34Var.U(G) : null;
                if (U != null && U.b() <= r44Var.getRecentEmoji().size()) {
                    r44Var.u1.n();
                }
                e34Var.H1(view);
                return true;
            }
            if (a44Var.getSpan() == null && (str = (String) a44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !a44Var.c ? (String) sx3.j.get(replace) : null;
                boolean z = et2.a(replace, null, null) != null;
                if (z || mz3.l.contains(replace)) {
                    r44Var.S1 = a44Var;
                    r44Var.V1 = r44Var.T1;
                    r44Var.W1 = r44Var.U1;
                    if (z) {
                        replace = r44.c(replace, str2);
                    } else {
                        int indexOf = et2.a.indexOf(str2) + 1;
                        dz3 dz3Var = ez3Var.c;
                        int[] iArr2 = dz3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            dz3Var.invalidate();
                        }
                    }
                    ez3Var.getClass();
                    dz3 dz3Var2 = ez3Var.c;
                    int i4 = ez3Var.e;
                    boolean z2 = et2.a(replace, null, null) != null;
                    ez3Var.d = z2;
                    Drawable[] drawableArr = dz3Var2.b;
                    int[] iArr3 = dz3Var2.n;
                    dz3Var2.f = z2;
                    dz3Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = et2.a(replace, -1, -1);
                        drawableArr[1] = et2.a(dz3Var2.e, 0, -2);
                        drawableArr[2] = et2.a(dz3Var2.e, 1, -2);
                        drawableArr[3] = et2.a(dz3Var2.e, 2, -2);
                        drawableArr[4] = et2.a(dz3Var2.e, 3, -2);
                        drawableArr[5] = et2.a(dz3Var2.e, 4, -2);
                        drawableArr[6] = et2.a(dz3Var2.e, -2, 0);
                        drawableArr[7] = et2.a(dz3Var2.e, -2, 1);
                        drawableArr[8] = et2.a(dz3Var2.e, -2, 2);
                        drawableArr[9] = et2.a(dz3Var2.e, -2, 3);
                        drawableArr[10] = et2.a(dz3Var2.e, -2, 4);
                        Pair c = et2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                dz3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                dz3Var2.invalidate();
                            }
                            dz3Var2.H = iArr3[0] == iArr3[1];
                        }
                        dz3Var2.J = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = sx3.f(i5 != 0 ? r44.c(replace, (String) et2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    dz3Var2.invalidate();
                    ez3Var.setWidth(ol.M((ez3Var.d ? 3 : 0) + 30) + (i4 * 6));
                    ez3Var.setHeight(((ez3Var.d ? 2 : 1) * i4) + ol.M(ez3Var.d ? 11.66f : 15.0f));
                    int M = ol.M((ez3Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((ez3Var.d ? 2 : 1) * i4) + ol.M(ez3Var.d ? 11.66f : 15.0f);
                    a44Var.getLocationOnScreen(iArr);
                    if (ez3Var.d) {
                        i2 = 0;
                    } else {
                        i2 = ol.M((r4 << 2) - (ol.P1() ? 5 : 1)) + (dz3Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < ol.M(5.0f)) {
                        i2 = z00.A(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = ol.q;
                        if (i6 > point.x - ol.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - ol.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = a44Var.getTop() < 0 ? a44Var.getTop() : 0;
                    dz3Var2.setArrowX((ol.M(ol.P1() ? 30.0f : 22.0f) - i7) + ((int) ol.O(0.5f)));
                    ez3Var.setFocusable(true);
                    ez3Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    r44Var.h.requestDisallowInterceptTouchEvent(true);
                    e34Var.i1(true);
                    e34Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // a25
    public final void o(int i) {
        r44 r44Var = this.b;
        us3 us3Var = r44Var.k2;
        if (Build.VERSION.SDK_INT < 31 || us3Var == null) {
            return;
        }
        if (b0e.a(i, 4)) {
            us3Var.h(r44Var.n2.e());
        }
        us3Var.e(r44Var.l2, r44Var.getWidth(), r44Var.getHeight());
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
