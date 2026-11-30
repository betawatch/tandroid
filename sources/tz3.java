// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz3 implements j05, ha9, my9, d94 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a34 b;

    public /* synthetic */ tz3(a34 a34Var, byte b) {
        this.a = b;
        this.b = a34Var;
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        this.b.R();
    }

    @Override // my9
    public final void a(int i) {
        int i2;
        n24 n24Var;
        byte b = this.a;
        a34 a34Var = this.b;
        switch (b) {
            case 2:
                g24 g24Var = a34Var.j0;
                int i3 = a34Var.d1;
                f24 f24Var = a34Var.o0;
                i24 i24Var = a34Var.l0;
                if (i != a34Var.t0 || !f24Var.y.isEmpty()) {
                    a34Var.i0.F0();
                    a34Var.q0.k(i, 0);
                    if (i == a34Var.s0 || i == a34Var.t0) {
                        a34Var.p0.d.setText("");
                        if (i != a34Var.t0 || (i2 = f24Var.J) < 1) {
                            b24 b24Var = a34Var.u1;
                            g24Var.g1((b24Var == null || !b24Var.A()) ? 1 : 0, 0);
                        } else {
                            g24Var.g1(i2, -hl.M(4.0f));
                        }
                        if (i == a34Var.t0) {
                            ArrayList arrayList = ef7.s1(i3).y3;
                            if (!arrayList.isEmpty()) {
                                i24Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = ef7.s1(i3).y3;
                        a34Var.k0.H((String) arrayList2.get(i - a34Var.u0));
                        int i4 = i - a34Var.u0;
                        if (i4 > 0) {
                            i24Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - a34Var.u0 < arrayList2.size() - 1) {
                            i24Var.a((String) arrayList2.get((i - a34Var.u0) + 1), true);
                        }
                    }
                    a34Var.D(2);
                    break;
                }
                break;
            default:
                m04 m04Var = a34Var.H0;
                ArrayList arrayList3 = a34Var.e1;
                n04 n04Var = a34Var.C0;
                s24 s24Var = a34Var.z0;
                i04 i04Var = a34Var.E0;
                if (!a34Var.T0) {
                    if (i != a34Var.I1) {
                        if (m04Var != null && (n24Var = m04Var.r) != null && n24Var.getSelectedCategory() != null) {
                            m04Var.b(null, false);
                            n24Var.L1(null);
                        }
                        if (i != a34Var.G1) {
                            if (i != a34Var.H1) {
                                if (i != a34Var.J1) {
                                    int i5 = i - a34Var.F1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        a34Var.J0 = false;
                                        i04Var.F0();
                                        a34Var.F(s24Var.E(arrayList3.get(i5)), 0);
                                        a34Var.D(0);
                                        a34Var.m(0);
                                        int i6 = a34Var.H1;
                                        if (i6 <= 0 && (i6 = a34Var.G1) <= 0) {
                                            i6 = a34Var.F1;
                                        }
                                        n04Var.k(i, i6);
                                        a34Var.Y1 = false;
                                        a34Var.Z();
                                        break;
                                    }
                                } else {
                                    i04Var.F0();
                                    a34Var.F(s24Var.E("premium"), 0);
                                    a34Var.D(0);
                                    int i7 = a34Var.J1;
                                    n04Var.k(i7, i7 > 0 ? i7 : a34Var.F1);
                                    break;
                                }
                            } else {
                                i04Var.F0();
                                a34Var.F(s24Var.E("fav"), 0);
                                a34Var.D(0);
                                int i8 = a34Var.H1;
                                n04Var.k(i8, i8 > 0 ? i8 : a34Var.F1);
                                break;
                            }
                        } else {
                            i04Var.F0();
                            a34Var.F(s24Var.E("recent"), 0);
                            a34Var.D(0);
                            int i9 = a34Var.G1;
                            n04Var.k(i9, i9 > 0 ? i9 : a34Var.F1);
                            break;
                        }
                    } else {
                        a34Var.u1.g(new aac(a34Var.getContext(), new v04(a34Var), a34Var.y1, a34Var.z1, a34Var.A1, null, a34Var.a2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        String str;
        int i2;
        a34 a34Var = this.b;
        int i3 = a34Var.D1;
        int[] iArr = a34Var.E1;
        n14 n14Var = a34Var.Q;
        nx3 nx3Var = a34Var.C1;
        if (view instanceof j24) {
            j24 j24Var = (j24) view;
            if (j24Var.c) {
                View G = n14Var.G(view);
                ub9 U = G != null ? n14Var.U(G) : null;
                if (U != null && U.b() <= a34Var.getRecentEmoji().size()) {
                    a34Var.u1.n();
                }
                n14Var.D1(view);
                return true;
            }
            if (j24Var.getSpan() == null && (str = (String) j24Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !j24Var.c ? (String) bw3.j.get(replace) : null;
                boolean z = tr2.a(replace, null, null) != null;
                if (z || vx3.l.contains(replace)) {
                    a34Var.S1 = j24Var;
                    a34Var.V1 = a34Var.T1;
                    a34Var.W1 = a34Var.U1;
                    if (z) {
                        replace = a34.c(replace, str2);
                    } else {
                        int indexOf = tr2.a.indexOf(str2) + 1;
                        mx3 mx3Var = nx3Var.c;
                        int[] iArr2 = mx3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            mx3Var.invalidate();
                        }
                    }
                    nx3Var.getClass();
                    mx3 mx3Var2 = nx3Var.c;
                    int i4 = nx3Var.e;
                    boolean z2 = tr2.a(replace, null, null) != null;
                    nx3Var.d = z2;
                    Drawable[] drawableArr = mx3Var2.b;
                    int[] iArr3 = mx3Var2.n;
                    mx3Var2.f = z2;
                    mx3Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = tr2.a(replace, -1, -1);
                        drawableArr[1] = tr2.a(mx3Var2.e, 0, -2);
                        drawableArr[2] = tr2.a(mx3Var2.e, 1, -2);
                        drawableArr[3] = tr2.a(mx3Var2.e, 2, -2);
                        drawableArr[4] = tr2.a(mx3Var2.e, 3, -2);
                        drawableArr[5] = tr2.a(mx3Var2.e, 4, -2);
                        drawableArr[6] = tr2.a(mx3Var2.e, -2, 0);
                        drawableArr[7] = tr2.a(mx3Var2.e, -2, 1);
                        drawableArr[8] = tr2.a(mx3Var2.e, -2, 2);
                        drawableArr[9] = tr2.a(mx3Var2.e, -2, 3);
                        drawableArr[10] = tr2.a(mx3Var2.e, -2, 4);
                        Pair c = tr2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                mx3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                mx3Var2.invalidate();
                            }
                            mx3Var2.H = iArr3[0] == iArr3[1];
                        }
                        mx3Var2.J = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = bw3.f(i5 != 0 ? a34.c(replace, (String) tr2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    mx3Var2.invalidate();
                    nx3Var.setWidth(hl.M((nx3Var.d ? 3 : 0) + 30) + (i4 * 6));
                    nx3Var.setHeight(((nx3Var.d ? 2 : 1) * i4) + hl.M(nx3Var.d ? 11.66f : 15.0f));
                    int M = hl.M((nx3Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((nx3Var.d ? 2 : 1) * i4) + hl.M(nx3Var.d ? 11.66f : 15.0f);
                    j24Var.getLocationOnScreen(iArr);
                    if (nx3Var.d) {
                        i2 = 0;
                    } else {
                        i2 = hl.M((r4 << 2) - (hl.P1() ? 5 : 1)) + (mx3Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < hl.M(5.0f)) {
                        i2 = b00.A(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = hl.q;
                        if (i6 > point.x - hl.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - hl.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = j24Var.getTop() < 0 ? j24Var.getTop() : 0;
                    mx3Var2.setArrowX((hl.M(hl.P1() ? 30.0f : 22.0f) - i7) + ((int) hl.O(0.5f)));
                    nx3Var.setFocusable(true);
                    nx3Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    a34Var.h.requestDisallowInterceptTouchEvent(true);
                    n14Var.h1(true);
                    n14Var.D1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // j05
    public final void j(int i) {
        a34 a34Var = this.b;
        gr3 gr3Var = a34Var.k2;
        if (Build.VERSION.SDK_INT < 31 || gr3Var == null) {
            return;
        }
        if (uxd.a(i, 4)) {
            gr3Var.h(a34Var.n2.e());
        }
        gr3Var.e(a34Var.l2, a34Var.getWidth(), a34Var.getHeight());
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
