// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s14 implements u35, oe9, j2a, za4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y44 b;

    public /* synthetic */ s14(y44 y44Var, byte b) {
        this.a = b;
        this.b = y44Var;
    }

    @Override // j2a
    public final void a(int i) {
        int i2;
        l44 l44Var;
        byte b = this.a;
        y44 y44Var = this.b;
        switch (b) {
            case 2:
                e44 e44Var = y44Var.j0;
                int i3 = y44Var.d1;
                d44 d44Var = y44Var.o0;
                g44 g44Var = y44Var.l0;
                if (i != y44Var.t0 || !d44Var.y.isEmpty()) {
                    y44Var.i0.G0();
                    y44Var.q0.k(i, 0);
                    if (i == y44Var.s0 || i == y44Var.t0) {
                        y44Var.p0.d.setText("");
                        if (i != y44Var.t0 || (i2 = d44Var.J) < 1) {
                            z34 z34Var = y44Var.u1;
                            e44Var.g1((z34Var == null || !z34Var.A()) ? 1 : 0, 0);
                        } else {
                            e44Var.g1(i2, -am.M(4.0f));
                        }
                        if (i == y44Var.t0) {
                            ArrayList arrayList = li7.s1(i3).A3;
                            if (!arrayList.isEmpty()) {
                                g44Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = li7.s1(i3).A3;
                        y44Var.k0.H((String) arrayList2.get(i - y44Var.u0));
                        int i4 = i - y44Var.u0;
                        if (i4 > 0) {
                            g44Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - y44Var.u0 < arrayList2.size() - 1) {
                            g44Var.a((String) arrayList2.get((i - y44Var.u0) + 1), true);
                        }
                    }
                    y44Var.D(2);
                    break;
                }
                break;
            default:
                k24 k24Var = y44Var.H0;
                ArrayList arrayList3 = y44Var.e1;
                l24 l24Var = y44Var.C0;
                q44 q44Var = y44Var.z0;
                h24 h24Var = y44Var.E0;
                if (!y44Var.T0) {
                    if (i != y44Var.I1) {
                        if (k24Var != null && (l44Var = k24Var.r) != null && l44Var.getSelectedCategory() != null) {
                            k24Var.b(null, false);
                            l44Var.P1(null);
                        }
                        if (i != y44Var.G1) {
                            if (i != y44Var.H1) {
                                if (i != y44Var.J1) {
                                    int i5 = i - y44Var.F1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        y44Var.J0 = false;
                                        h24Var.G0();
                                        y44Var.F(q44Var.E(arrayList3.get(i5)), 0);
                                        y44Var.D(0);
                                        y44Var.m(0);
                                        int i6 = y44Var.H1;
                                        if (i6 <= 0 && (i6 = y44Var.G1) <= 0) {
                                            i6 = y44Var.F1;
                                        }
                                        l24Var.k(i, i6);
                                        y44Var.Y1 = false;
                                        y44Var.Z();
                                        break;
                                    }
                                } else {
                                    h24Var.G0();
                                    y44Var.F(q44Var.E("premium"), 0);
                                    y44Var.D(0);
                                    int i7 = y44Var.J1;
                                    l24Var.k(i7, i7 > 0 ? i7 : y44Var.F1);
                                    break;
                                }
                            } else {
                                h24Var.G0();
                                y44Var.F(q44Var.E("fav"), 0);
                                y44Var.D(0);
                                int i8 = y44Var.H1;
                                l24Var.k(i8, i8 > 0 ? i8 : y44Var.F1);
                                break;
                            }
                        } else {
                            h24Var.G0();
                            y44Var.F(q44Var.E("recent"), 0);
                            y44Var.D(0);
                            int i9 = y44Var.G1;
                            l24Var.k(i9, i9 > 0 ? i9 : y44Var.F1);
                            break;
                        }
                    } else {
                        y44Var.u1.g(new kec(y44Var.getContext(), new t24(y44Var), y44Var.y1, y44Var.z1, y44Var.A1, null, y44Var.a2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        String str;
        int i2;
        y44 y44Var = this.b;
        int i3 = y44Var.D1;
        int[] iArr = y44Var.E1;
        l34 l34Var = y44Var.Q;
        mz3 mz3Var = y44Var.C1;
        if (view instanceof h44) {
            h44 h44Var = (h44) view;
            if (h44Var.c) {
                View G = l34Var.G(view);
                zf9 U = G != null ? l34Var.U(G) : null;
                if (U != null && U.b() <= y44Var.getRecentEmoji().size()) {
                    y44Var.u1.n();
                }
                l34Var.H1(view);
                return true;
            }
            if (h44Var.getSpan() == null && (str = (String) h44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !h44Var.c ? (String) ay3.j.get(replace) : null;
                boolean z = nt2.a(replace, null, null) != null;
                if (z || uz3.k.contains(replace)) {
                    y44Var.S1 = h44Var;
                    y44Var.V1 = y44Var.T1;
                    y44Var.W1 = y44Var.U1;
                    if (z) {
                        replace = y44.a(replace, str2);
                    } else {
                        int indexOf = nt2.a.indexOf(str2) + 1;
                        lz3 lz3Var = mz3Var.c;
                        int[] iArr2 = lz3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            lz3Var.invalidate();
                        }
                    }
                    mz3Var.getClass();
                    lz3 lz3Var2 = mz3Var.c;
                    int i4 = mz3Var.e;
                    boolean z2 = nt2.a(replace, null, null) != null;
                    mz3Var.d = z2;
                    Drawable[] drawableArr = lz3Var2.b;
                    int[] iArr3 = lz3Var2.n;
                    lz3Var2.f = z2;
                    lz3Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = nt2.a(replace, -1, -1);
                        drawableArr[1] = nt2.a(lz3Var2.e, 0, -2);
                        drawableArr[2] = nt2.a(lz3Var2.e, 1, -2);
                        drawableArr[3] = nt2.a(lz3Var2.e, 2, -2);
                        drawableArr[4] = nt2.a(lz3Var2.e, 3, -2);
                        drawableArr[5] = nt2.a(lz3Var2.e, 4, -2);
                        drawableArr[6] = nt2.a(lz3Var2.e, -2, 0);
                        drawableArr[7] = nt2.a(lz3Var2.e, -2, 1);
                        drawableArr[8] = nt2.a(lz3Var2.e, -2, 2);
                        drawableArr[9] = nt2.a(lz3Var2.e, -2, 3);
                        drawableArr[10] = nt2.a(lz3Var2.e, -2, 4);
                        Pair c = nt2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                lz3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                lz3Var2.invalidate();
                            }
                            lz3Var2.H = iArr3[0] == iArr3[1];
                        }
                        lz3Var2.J = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = ay3.f(i5 != 0 ? y44.a(replace, (String) nt2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    lz3Var2.invalidate();
                    mz3Var.setWidth(am.M((mz3Var.d ? 3 : 0) + 30) + (i4 * 6));
                    mz3Var.setHeight(((mz3Var.d ? 2 : 1) * i4) + am.M(mz3Var.d ? 11.66f : 15.0f));
                    int M = am.M((mz3Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((mz3Var.d ? 2 : 1) * i4) + am.M(mz3Var.d ? 11.66f : 15.0f);
                    h44Var.getLocationOnScreen(iArr);
                    if (mz3Var.d) {
                        i2 = 0;
                    } else {
                        i2 = am.M((r4 << 2) - (am.R1() ? 5 : 1)) + (lz3Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < am.M(5.0f)) {
                        i2 = j10.A(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = am.q;
                        if (i6 > point.x - am.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - am.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = h44Var.getTop() < 0 ? h44Var.getTop() : 0;
                    lz3Var2.setArrowX((am.M(am.R1() ? 30.0f : 22.0f) - i7) + ((int) am.O(0.5f)));
                    mz3Var.setFocusable(true);
                    mz3Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    y44Var.h.requestDisallowInterceptTouchEvent(true);
                    l34Var.i1(true);
                    l34Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // u35
    public final void o(int i) {
        y44 y44Var = this.b;
        ct3 ct3Var = y44Var.k2;
        if (Build.VERSION.SDK_INT < 31 || ct3Var == null) {
            return;
        }
        if (h2e.a(i, 4)) {
            ct3Var.h(y44Var.n2.e());
        }
        ct3Var.e(y44Var.l2, y44Var.getWidth(), y44Var.getHeight());
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        this.b.S();
    }

    @Override // za4
    public final void I(float f, int i) {
    }
}
