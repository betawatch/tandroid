// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class i64 implements ea5, kn9, zba, fg4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n94 b;

    public /* synthetic */ i64(n94 n94Var, byte b) {
        this.a = b;
        this.b = n94Var;
    }

    @Override // zba
    public final void a(int i) {
        int i2;
        a94 a94Var;
        byte b = this.a;
        n94 n94Var = this.b;
        switch (b) {
            case 2:
                t84 t84Var = n94Var.m0;
                int i3 = n94Var.g1;
                s84 s84Var = n94Var.r0;
                v84 v84Var = n94Var.o0;
                if (i != n94Var.w0 || !s84Var.y.isEmpty()) {
                    n94Var.l0.I0();
                    n94Var.t0.k(i, 0);
                    if (i == n94Var.v0 || i == n94Var.w0) {
                        n94Var.s0.d.setText("");
                        if (i != n94Var.w0 || (i2 = s84Var.M) < 1) {
                            o84 o84Var = n94Var.x1;
                            t84Var.g1((o84Var == null || !o84Var.A()) ? 1 : 0, 0);
                        } else {
                            t84Var.g1(i2, -cn.M(4.0f));
                        }
                        if (i == n94Var.w0) {
                            ArrayList arrayList = cq7.w1(i3).D3;
                            if (!arrayList.isEmpty()) {
                                v84Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = cq7.w1(i3).D3;
                        n94Var.n0.H((String) arrayList2.get(i - n94Var.x0));
                        int i4 = i - n94Var.x0;
                        if (i4 > 0) {
                            v84Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - n94Var.x0 < arrayList2.size() - 1) {
                            v84Var.a((String) arrayList2.get((i - n94Var.x0) + 1), true);
                        }
                    }
                    n94Var.D(2);
                    break;
                }
                break;
            default:
                a74 a74Var = n94Var.K0;
                ArrayList arrayList3 = n94Var.h1;
                b74 b74Var = n94Var.F0;
                f94 f94Var = n94Var.C0;
                x64 x64Var = n94Var.H0;
                if (!n94Var.W0) {
                    if (i != n94Var.L1) {
                        if (a74Var != null && (a94Var = a74Var.r) != null && a94Var.getSelectedCategory() != null) {
                            a74Var.b(null, false);
                            a94Var.R1(null);
                        }
                        if (i != n94Var.J1) {
                            if (i != n94Var.K1) {
                                if (i != n94Var.M1) {
                                    int i5 = i - n94Var.I1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        n94Var.M0 = false;
                                        x64Var.I0();
                                        n94Var.F(f94Var.E(arrayList3.get(i5)), 0);
                                        n94Var.D(0);
                                        n94Var.m(0);
                                        int i6 = n94Var.K1;
                                        if (i6 <= 0 && (i6 = n94Var.J1) <= 0) {
                                            i6 = n94Var.I1;
                                        }
                                        b74Var.k(i, i6);
                                        n94Var.b2 = false;
                                        n94Var.Y();
                                        break;
                                    }
                                } else {
                                    x64Var.I0();
                                    n94Var.F(f94Var.E("premium"), 0);
                                    n94Var.D(0);
                                    int i7 = n94Var.M1;
                                    b74Var.k(i7, i7 > 0 ? i7 : n94Var.I1);
                                    break;
                                }
                            } else {
                                x64Var.I0();
                                n94Var.F(f94Var.E("fav"), 0);
                                n94Var.D(0);
                                int i8 = n94Var.K1;
                                b74Var.k(i8, i8 > 0 ? i8 : n94Var.I1);
                                break;
                            }
                        } else {
                            x64Var.I0();
                            n94Var.F(f94Var.E("recent"), 0);
                            n94Var.D(0);
                            int i9 = n94Var.J1;
                            b74Var.k(i9, i9 > 0 ? i9 : n94Var.I1);
                            break;
                        }
                    } else {
                        n94Var.x1.g(new aqc(n94Var.getContext(), new j74(n94Var), n94Var.B1, n94Var.C1, n94Var.D1, null, n94Var.d2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        String str;
        int i2;
        n94 n94Var = this.b;
        int i3 = n94Var.G1;
        int[] iArr = n94Var.H1;
        a84 a84Var = n94Var.T;
        d44 d44Var = n94Var.F1;
        if (view instanceof w84) {
            w84 w84Var = (w84) view;
            if (w84Var.b) {
                View I = a84Var.I(view);
                vo9 W = I != null ? a84Var.W(I) : null;
                if (W != null && W.b() <= n94Var.getRecentEmoji().size()) {
                    n94Var.x1.n();
                }
                a84Var.J1(view);
                return true;
            }
            if (w84Var.getSpan() == null && (str = (String) w84Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !w84Var.b ? (String) s24.j.get(replace) : null;
                boolean z = gw2.a(replace, null, null) != null;
                if (z || l44.k.contains(replace)) {
                    n94Var.V1 = w84Var;
                    n94Var.Y1 = n94Var.W1;
                    n94Var.Z1 = n94Var.X1;
                    if (z) {
                        replace = n94.c(replace, str2);
                    } else {
                        int indexOf = gw2.a.indexOf(str2) + 1;
                        c44 c44Var = d44Var.c;
                        int[] iArr2 = c44Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            c44Var.invalidate();
                        }
                    }
                    d44Var.getClass();
                    c44 c44Var2 = d44Var.c;
                    int i4 = d44Var.e;
                    boolean z2 = gw2.a(replace, null, null) != null;
                    d44Var.d = z2;
                    Drawable[] drawableArr = c44Var2.b;
                    int[] iArr3 = c44Var2.n;
                    c44Var2.f = z2;
                    c44Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = gw2.a(replace, -1, -1);
                        drawableArr[1] = gw2.a(c44Var2.e, 0, -2);
                        drawableArr[2] = gw2.a(c44Var2.e, 1, -2);
                        drawableArr[3] = gw2.a(c44Var2.e, 2, -2);
                        drawableArr[4] = gw2.a(c44Var2.e, 3, -2);
                        drawableArr[5] = gw2.a(c44Var2.e, 4, -2);
                        drawableArr[6] = gw2.a(c44Var2.e, -2, 0);
                        drawableArr[7] = gw2.a(c44Var2.e, -2, 1);
                        drawableArr[8] = gw2.a(c44Var2.e, -2, 2);
                        drawableArr[9] = gw2.a(c44Var2.e, -2, 3);
                        drawableArr[10] = gw2.a(c44Var2.e, -2, 4);
                        Pair c = gw2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                c44Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                c44Var2.invalidate();
                            }
                            c44Var2.K = iArr3[0] == iArr3[1];
                        }
                        c44Var2.M = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = s24.f(i5 != 0 ? n94.c(replace, (String) gw2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    c44Var2.invalidate();
                    d44Var.setWidth(cn.M((d44Var.d ? 3 : 0) + 30) + (i4 * 6));
                    d44Var.setHeight(((d44Var.d ? 2 : 1) * i4) + cn.M(d44Var.d ? 11.66f : 15.0f));
                    int M = cn.M((d44Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((d44Var.d ? 2 : 1) * i4) + cn.M(d44Var.d ? 11.66f : 15.0f);
                    w84Var.getLocationOnScreen(iArr);
                    if (d44Var.d) {
                        i2 = 0;
                    } else {
                        i2 = cn.M((r4 << 2) - (cn.S1() ? 5 : 1)) + (c44Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < cn.M(5.0f)) {
                        i2 = bs1.h(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = cn.q;
                        if (i6 > point.x - cn.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - cn.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = w84Var.getTop() < 0 ? w84Var.getTop() : 0;
                    c44Var2.setArrowX((cn.M(cn.S1() ? 30.0f : 22.0f) - i7) + ((int) cn.O(0.5f)));
                    d44Var.setFocusable(true);
                    d44Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    n94Var.h.requestDisallowInterceptTouchEvent(true);
                    a84Var.j1(true);
                    a84Var.J1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ea5
    public final void l(int i) {
        n94 n94Var = this.b;
        ox3 ox3Var = n94Var.m2;
        if (Build.VERSION.SDK_INT < 31 || ox3Var == null) {
            return;
        }
        if (pge.a(i, 4)) {
            ox3Var.h(n94Var.p2.e());
        }
        ox3Var.e(n94Var.n2, n94Var.getWidth(), n94Var.getHeight());
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        this.b.R();
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }
}
