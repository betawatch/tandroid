// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e64 implements aa5, eo9, rca, ag4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j94 b;

    public /* synthetic */ e64(j94 j94Var, byte b) {
        this.a = b;
        this.b = j94Var;
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        this.b.R();
    }

    @Override // rca
    public final void a(int i) {
        int i2;
        w84 w84Var;
        byte b = this.a;
        j94 j94Var = this.b;
        switch (b) {
            case 2:
                p84 p84Var = j94Var.m0;
                int i3 = j94Var.g1;
                o84 o84Var = j94Var.r0;
                r84 r84Var = j94Var.o0;
                if (i != j94Var.w0 || !o84Var.y.isEmpty()) {
                    j94Var.l0.I0();
                    j94Var.t0.k(i, 0);
                    if (i == j94Var.v0 || i == j94Var.w0) {
                        j94Var.s0.d.setText("");
                        if (i != j94Var.w0 || (i2 = o84Var.M) < 1) {
                            k84 k84Var = j94Var.x1;
                            p84Var.g1((k84Var == null || !k84Var.A()) ? 1 : 0, 0);
                        } else {
                            p84Var.g1(i2, -an.M(4.0f));
                        }
                        if (i == j94Var.w0) {
                            ArrayList arrayList = kq7.w1(i3).D3;
                            if (!arrayList.isEmpty()) {
                                r84Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = kq7.w1(i3).D3;
                        j94Var.n0.H((String) arrayList2.get(i - j94Var.x0));
                        int i4 = i - j94Var.x0;
                        if (i4 > 0) {
                            r84Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - j94Var.x0 < arrayList2.size() - 1) {
                            r84Var.a((String) arrayList2.get((i - j94Var.x0) + 1), true);
                        }
                    }
                    j94Var.C(2);
                    break;
                }
                break;
            default:
                w64 w64Var = j94Var.K0;
                ArrayList arrayList3 = j94Var.h1;
                x64 x64Var = j94Var.F0;
                b94 b94Var = j94Var.C0;
                t64 t64Var = j94Var.H0;
                if (!j94Var.W0) {
                    if (i != j94Var.L1) {
                        if (w64Var != null && (w84Var = w64Var.r) != null && w84Var.getSelectedCategory() != null) {
                            w64Var.b(null, false);
                            w84Var.R1(null);
                        }
                        if (i != j94Var.J1) {
                            if (i != j94Var.K1) {
                                if (i != j94Var.M1) {
                                    int i5 = i - j94Var.I1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        j94Var.M0 = false;
                                        t64Var.I0();
                                        j94Var.E(b94Var.E(arrayList3.get(i5)), 0);
                                        j94Var.C(0);
                                        j94Var.m(0);
                                        int i6 = j94Var.K1;
                                        if (i6 <= 0 && (i6 = j94Var.J1) <= 0) {
                                            i6 = j94Var.I1;
                                        }
                                        x64Var.k(i, i6);
                                        j94Var.b2 = false;
                                        j94Var.Y();
                                        break;
                                    }
                                } else {
                                    t64Var.I0();
                                    j94Var.E(b94Var.E("premium"), 0);
                                    j94Var.C(0);
                                    int i7 = j94Var.M1;
                                    x64Var.k(i7, i7 > 0 ? i7 : j94Var.I1);
                                    break;
                                }
                            } else {
                                t64Var.I0();
                                j94Var.E(b94Var.E("fav"), 0);
                                j94Var.C(0);
                                int i8 = j94Var.K1;
                                x64Var.k(i8, i8 > 0 ? i8 : j94Var.I1);
                                break;
                            }
                        } else {
                            t64Var.I0();
                            j94Var.E(b94Var.E("recent"), 0);
                            j94Var.C(0);
                            int i9 = j94Var.J1;
                            x64Var.k(i9, i9 > 0 ? i9 : j94Var.I1);
                            break;
                        }
                    } else {
                        j94Var.x1.g(new nae(j94Var.getContext(), new f74(j94Var), j94Var.B1, j94Var.C1, j94Var.D1, null, j94Var.d2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        String str;
        int i2;
        j94 j94Var = this.b;
        int i3 = j94Var.G1;
        int[] iArr = j94Var.H1;
        w74 w74Var = j94Var.T;
        a44 a44Var = j94Var.F1;
        if (view instanceof s84) {
            s84 s84Var = (s84) view;
            if (s84Var.b) {
                View I = w74Var.I(view);
                pp9 W = I != null ? w74Var.W(I) : null;
                if (W != null && W.b() <= j94Var.getRecentEmoji().size()) {
                    j94Var.x1.n();
                }
                w74Var.J1(view);
                return true;
            }
            if (s84Var.getSpan() == null && (str = (String) s84Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !s84Var.b ? (String) p24.j.get(replace) : null;
                boolean z = aw2.a(replace, null, null) != null;
                if (z || i44.k.contains(replace)) {
                    j94Var.V1 = s84Var;
                    j94Var.Y1 = j94Var.W1;
                    j94Var.Z1 = j94Var.X1;
                    if (z) {
                        replace = j94.a(replace, str2);
                    } else {
                        int indexOf = aw2.a.indexOf(str2) + 1;
                        z34 z34Var = a44Var.c;
                        int[] iArr2 = z34Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            z34Var.invalidate();
                        }
                    }
                    a44Var.getClass();
                    z34 z34Var2 = a44Var.c;
                    int i4 = a44Var.e;
                    boolean z2 = aw2.a(replace, null, null) != null;
                    a44Var.d = z2;
                    Drawable[] drawableArr = z34Var2.b;
                    int[] iArr3 = z34Var2.n;
                    z34Var2.f = z2;
                    z34Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = aw2.a(replace, -1, -1);
                        drawableArr[1] = aw2.a(z34Var2.e, 0, -2);
                        drawableArr[2] = aw2.a(z34Var2.e, 1, -2);
                        drawableArr[3] = aw2.a(z34Var2.e, 2, -2);
                        drawableArr[4] = aw2.a(z34Var2.e, 3, -2);
                        drawableArr[5] = aw2.a(z34Var2.e, 4, -2);
                        drawableArr[6] = aw2.a(z34Var2.e, -2, 0);
                        drawableArr[7] = aw2.a(z34Var2.e, -2, 1);
                        drawableArr[8] = aw2.a(z34Var2.e, -2, 2);
                        drawableArr[9] = aw2.a(z34Var2.e, -2, 3);
                        drawableArr[10] = aw2.a(z34Var2.e, -2, 4);
                        Pair c = aw2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                z34Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                z34Var2.invalidate();
                            }
                            z34Var2.K = iArr3[0] == iArr3[1];
                        }
                        z34Var2.M = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = p24.f(i5 != 0 ? j94.a(replace, (String) aw2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    z34Var2.invalidate();
                    a44Var.setWidth(an.M((a44Var.d ? 3 : 0) + 30) + (i4 * 6));
                    a44Var.setHeight(((a44Var.d ? 2 : 1) * i4) + an.M(a44Var.d ? 11.66f : 15.0f));
                    int M = an.M((a44Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((a44Var.d ? 2 : 1) * i4) + an.M(a44Var.d ? 11.66f : 15.0f);
                    s84Var.getLocationOnScreen(iArr);
                    if (a44Var.d) {
                        i2 = 0;
                    } else {
                        i2 = an.M((r4 << 2) - (an.S1() ? 5 : 1)) + (z34Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < an.M(5.0f)) {
                        i2 = xr1.h(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = an.q;
                        if (i6 > point.x - an.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - an.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = s84Var.getTop() < 0 ? s84Var.getTop() : 0;
                    z34Var2.setArrowX((an.M(an.S1() ? 30.0f : 22.0f) - i7) + ((int) an.O(0.5f)));
                    a44Var.setFocusable(true);
                    a44Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    j94Var.h.requestDisallowInterceptTouchEvent(true);
                    w74Var.j1(true);
                    w74Var.J1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // aa5
    public final void r(int i) {
        j94 j94Var = this.b;
        kx3 kx3Var = j94Var.m2;
        if (Build.VERSION.SDK_INT < 31 || kx3Var == null) {
            return;
        }
        if (e1g.a(i, 4)) {
            kx3Var.h(j94Var.p2.e());
        }
        kx3Var.e(j94Var.n2, j94Var.getWidth(), j94Var.getHeight());
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }
}
