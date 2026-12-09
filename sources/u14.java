// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u14 implements u35, xe9, s2a, ab4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a54 b;

    public /* synthetic */ u14(a54 a54Var, byte b) {
        this.a = b;
        this.b = a54Var;
    }

    @Override // s2a
    public final void a(int i) {
        int i2;
        n44 n44Var;
        byte b = this.a;
        a54 a54Var = this.b;
        switch (b) {
            case 2:
                g44 g44Var = a54Var.j0;
                int i3 = a54Var.d1;
                f44 f44Var = a54Var.o0;
                i44 i44Var = a54Var.l0;
                if (i != a54Var.t0 || !f44Var.y.isEmpty()) {
                    a54Var.i0.G0();
                    a54Var.q0.k(i, 0);
                    if (i == a54Var.s0 || i == a54Var.t0) {
                        a54Var.p0.d.setText("");
                        if (i != a54Var.t0 || (i2 = f44Var.J) < 1) {
                            b44 b44Var = a54Var.u1;
                            g44Var.g1((b44Var == null || !b44Var.A()) ? 1 : 0, 0);
                        } else {
                            g44Var.g1(i2, -bm.M(4.0f));
                        }
                        if (i == a54Var.t0) {
                            ArrayList arrayList = xi7.s1(i3).A3;
                            if (!arrayList.isEmpty()) {
                                i44Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = xi7.s1(i3).A3;
                        a54Var.k0.H((String) arrayList2.get(i - a54Var.u0));
                        int i4 = i - a54Var.u0;
                        if (i4 > 0) {
                            i44Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - a54Var.u0 < arrayList2.size() - 1) {
                            i44Var.a((String) arrayList2.get((i - a54Var.u0) + 1), true);
                        }
                    }
                    a54Var.E(2);
                    break;
                }
                break;
            default:
                m24 m24Var = a54Var.H0;
                ArrayList arrayList3 = a54Var.e1;
                n24 n24Var = a54Var.C0;
                s44 s44Var = a54Var.z0;
                j24 j24Var = a54Var.E0;
                if (!a54Var.T0) {
                    if (i != a54Var.I1) {
                        if (m24Var != null && (n44Var = m24Var.r) != null && n44Var.getSelectedCategory() != null) {
                            m24Var.b(null, false);
                            n44Var.P1(null);
                        }
                        if (i != a54Var.G1) {
                            if (i != a54Var.H1) {
                                if (i != a54Var.J1) {
                                    int i5 = i - a54Var.F1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        a54Var.J0 = false;
                                        j24Var.G0();
                                        a54Var.G(s44Var.E(arrayList3.get(i5)), 0);
                                        a54Var.E(0);
                                        a54Var.m(0);
                                        int i6 = a54Var.H1;
                                        if (i6 <= 0 && (i6 = a54Var.G1) <= 0) {
                                            i6 = a54Var.F1;
                                        }
                                        n24Var.k(i, i6);
                                        a54Var.Y1 = false;
                                        a54Var.Z();
                                        break;
                                    }
                                } else {
                                    j24Var.G0();
                                    a54Var.G(s44Var.E("premium"), 0);
                                    a54Var.E(0);
                                    int i7 = a54Var.J1;
                                    n24Var.k(i7, i7 > 0 ? i7 : a54Var.F1);
                                    break;
                                }
                            } else {
                                j24Var.G0();
                                a54Var.G(s44Var.E("fav"), 0);
                                a54Var.E(0);
                                int i8 = a54Var.H1;
                                n24Var.k(i8, i8 > 0 ? i8 : a54Var.F1);
                                break;
                            }
                        } else {
                            j24Var.G0();
                            a54Var.G(s44Var.E("recent"), 0);
                            a54Var.E(0);
                            int i9 = a54Var.G1;
                            n24Var.k(i9, i9 > 0 ? i9 : a54Var.F1);
                            break;
                        }
                    } else {
                        a54Var.u1.g(new pec(a54Var.getContext(), new v24(a54Var), a54Var.y1, a54Var.z1, a54Var.A1, null, a54Var.a2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        String str;
        int i2;
        a54 a54Var = this.b;
        int i3 = a54Var.D1;
        int[] iArr = a54Var.E1;
        n34 n34Var = a54Var.Q;
        oz3 oz3Var = a54Var.C1;
        if (view instanceof j44) {
            j44 j44Var = (j44) view;
            if (j44Var.c) {
                View G = n34Var.G(view);
                ig9 U = G != null ? n34Var.U(G) : null;
                if (U != null && U.b() <= a54Var.getRecentEmoji().size()) {
                    a54Var.u1.n();
                }
                n34Var.H1(view);
                return true;
            }
            if (j44Var.getSpan() == null && (str = (String) j44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !j44Var.c ? (String) dy3.j.get(replace) : null;
                boolean z = ot2.a(replace, null, null) != null;
                if (z || wz3.l.contains(replace)) {
                    a54Var.S1 = j44Var;
                    a54Var.V1 = a54Var.T1;
                    a54Var.W1 = a54Var.U1;
                    if (z) {
                        replace = a54.a(replace, str2);
                    } else {
                        int indexOf = ot2.a.indexOf(str2) + 1;
                        nz3 nz3Var = oz3Var.c;
                        int[] iArr2 = nz3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            nz3Var.invalidate();
                        }
                    }
                    oz3Var.getClass();
                    nz3 nz3Var2 = oz3Var.c;
                    int i4 = oz3Var.e;
                    boolean z2 = ot2.a(replace, null, null) != null;
                    oz3Var.d = z2;
                    Drawable[] drawableArr = nz3Var2.b;
                    int[] iArr3 = nz3Var2.n;
                    nz3Var2.f = z2;
                    nz3Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = ot2.a(replace, -1, -1);
                        drawableArr[1] = ot2.a(nz3Var2.e, 0, -2);
                        drawableArr[2] = ot2.a(nz3Var2.e, 1, -2);
                        drawableArr[3] = ot2.a(nz3Var2.e, 2, -2);
                        drawableArr[4] = ot2.a(nz3Var2.e, 3, -2);
                        drawableArr[5] = ot2.a(nz3Var2.e, 4, -2);
                        drawableArr[6] = ot2.a(nz3Var2.e, -2, 0);
                        drawableArr[7] = ot2.a(nz3Var2.e, -2, 1);
                        drawableArr[8] = ot2.a(nz3Var2.e, -2, 2);
                        drawableArr[9] = ot2.a(nz3Var2.e, -2, 3);
                        drawableArr[10] = ot2.a(nz3Var2.e, -2, 4);
                        Pair c = ot2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                nz3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                nz3Var2.invalidate();
                            }
                            nz3Var2.H = iArr3[0] == iArr3[1];
                        }
                        nz3Var2.J = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = dy3.f(i5 != 0 ? a54.a(replace, (String) ot2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    nz3Var2.invalidate();
                    oz3Var.setWidth(bm.M((oz3Var.d ? 3 : 0) + 30) + (i4 * 6));
                    oz3Var.setHeight(((oz3Var.d ? 2 : 1) * i4) + bm.M(oz3Var.d ? 11.66f : 15.0f));
                    int M = bm.M((oz3Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((oz3Var.d ? 2 : 1) * i4) + bm.M(oz3Var.d ? 11.66f : 15.0f);
                    j44Var.getLocationOnScreen(iArr);
                    if (oz3Var.d) {
                        i2 = 0;
                    } else {
                        i2 = bm.M((r4 << 2) - (bm.R1() ? 5 : 1)) + (nz3Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < bm.M(5.0f)) {
                        i2 = k10.A(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = bm.q;
                        if (i6 > point.x - bm.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - bm.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = j44Var.getTop() < 0 ? j44Var.getTop() : 0;
                    nz3Var2.setArrowX((bm.M(bm.R1() ? 30.0f : 22.0f) - i7) + ((int) bm.O(0.5f)));
                    oz3Var.setFocusable(true);
                    oz3Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    a54Var.h.requestDisallowInterceptTouchEvent(true);
                    n34Var.i1(true);
                    n34Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // u35
    public final void p(int i) {
        a54 a54Var = this.b;
        et3 et3Var = a54Var.k2;
        if (Build.VERSION.SDK_INT < 31 || et3Var == null) {
            return;
        }
        if (o2e.a(i, 4)) {
            et3Var.h(a54Var.n2.e());
        }
        et3Var.e(a54Var.l2, a54Var.getWidth(), a54Var.getHeight());
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        this.b.S();
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}
