// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d64 implements z95, fn9, sba, zf4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i94 b;

    public /* synthetic */ d64(i94 i94Var, byte b) {
        this.a = b;
        this.b = i94Var;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        this.b.R();
    }

    @Override // sba
    public final void a(int i) {
        int i2;
        v84 v84Var;
        byte b = this.a;
        i94 i94Var = this.b;
        switch (b) {
            case 2:
                o84 o84Var = i94Var.m0;
                int i3 = i94Var.g1;
                n84 n84Var = i94Var.r0;
                q84 q84Var = i94Var.o0;
                if (i != i94Var.w0 || !n84Var.y.isEmpty()) {
                    i94Var.l0.I0();
                    i94Var.t0.k(i, 0);
                    if (i == i94Var.v0 || i == i94Var.w0) {
                        i94Var.s0.d.setText("");
                        if (i != i94Var.w0 || (i2 = n84Var.M) < 1) {
                            j84 j84Var = i94Var.x1;
                            o84Var.g1((j84Var == null || !j84Var.A()) ? 1 : 0, 0);
                        } else {
                            o84Var.g1(i2, -an.M(4.0f));
                        }
                        if (i == i94Var.w0) {
                            ArrayList arrayList = wp7.w1(i3).D3;
                            if (!arrayList.isEmpty()) {
                                q84Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = wp7.w1(i3).D3;
                        i94Var.n0.H((String) arrayList2.get(i - i94Var.x0));
                        int i4 = i - i94Var.x0;
                        if (i4 > 0) {
                            q84Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - i94Var.x0 < arrayList2.size() - 1) {
                            q84Var.a((String) arrayList2.get((i - i94Var.x0) + 1), true);
                        }
                    }
                    i94Var.C(2);
                    break;
                }
                break;
            default:
                v64 v64Var = i94Var.K0;
                ArrayList arrayList3 = i94Var.h1;
                w64 w64Var = i94Var.F0;
                a94 a94Var = i94Var.C0;
                s64 s64Var = i94Var.H0;
                if (!i94Var.W0) {
                    if (i != i94Var.L1) {
                        if (v64Var != null && (v84Var = v64Var.r) != null && v84Var.getSelectedCategory() != null) {
                            v64Var.b(null, false);
                            v84Var.R1(null);
                        }
                        if (i != i94Var.J1) {
                            if (i != i94Var.K1) {
                                if (i != i94Var.M1) {
                                    int i5 = i - i94Var.I1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        i94Var.M0 = false;
                                        s64Var.I0();
                                        i94Var.E(a94Var.E(arrayList3.get(i5)), 0);
                                        i94Var.C(0);
                                        i94Var.m(0);
                                        int i6 = i94Var.K1;
                                        if (i6 <= 0 && (i6 = i94Var.J1) <= 0) {
                                            i6 = i94Var.I1;
                                        }
                                        w64Var.k(i, i6);
                                        i94Var.b2 = false;
                                        i94Var.Y();
                                        break;
                                    }
                                } else {
                                    s64Var.I0();
                                    i94Var.E(a94Var.E("premium"), 0);
                                    i94Var.C(0);
                                    int i7 = i94Var.M1;
                                    w64Var.k(i7, i7 > 0 ? i7 : i94Var.I1);
                                    break;
                                }
                            } else {
                                s64Var.I0();
                                i94Var.E(a94Var.E("fav"), 0);
                                i94Var.C(0);
                                int i8 = i94Var.K1;
                                w64Var.k(i8, i8 > 0 ? i8 : i94Var.I1);
                                break;
                            }
                        } else {
                            s64Var.I0();
                            i94Var.E(a94Var.E("recent"), 0);
                            i94Var.C(0);
                            int i9 = i94Var.J1;
                            w64Var.k(i9, i9 > 0 ? i9 : i94Var.I1);
                            break;
                        }
                    } else {
                        i94Var.x1.g(new b9e(i94Var.getContext(), new e74(i94Var), i94Var.B1, i94Var.C1, i94Var.D1, null, i94Var.d2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        String str;
        int i2;
        i94 i94Var = this.b;
        int i3 = i94Var.G1;
        int[] iArr = i94Var.H1;
        v74 v74Var = i94Var.T;
        z34 z34Var = i94Var.F1;
        if (view instanceof r84) {
            r84 r84Var = (r84) view;
            if (r84Var.b) {
                View I = v74Var.I(view);
                qo9 W = I != null ? v74Var.W(I) : null;
                if (W != null && W.b() <= i94Var.getRecentEmoji().size()) {
                    i94Var.x1.n();
                }
                v74Var.J1(view);
                return true;
            }
            if (r84Var.getSpan() == null && (str = (String) r84Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !r84Var.b ? (String) o24.j.get(replace) : null;
                boolean z = zv2.a(replace, null, null) != null;
                if (z || h44.k.contains(replace)) {
                    i94Var.V1 = r84Var;
                    i94Var.Y1 = i94Var.W1;
                    i94Var.Z1 = i94Var.X1;
                    if (z) {
                        replace = i94.a(replace, str2);
                    } else {
                        int indexOf = zv2.a.indexOf(str2) + 1;
                        y34 y34Var = z34Var.c;
                        int[] iArr2 = y34Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            y34Var.invalidate();
                        }
                    }
                    z34Var.getClass();
                    y34 y34Var2 = z34Var.c;
                    int i4 = z34Var.e;
                    boolean z2 = zv2.a(replace, null, null) != null;
                    z34Var.d = z2;
                    Drawable[] drawableArr = y34Var2.b;
                    int[] iArr3 = y34Var2.n;
                    y34Var2.f = z2;
                    y34Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = zv2.a(replace, -1, -1);
                        drawableArr[1] = zv2.a(y34Var2.e, 0, -2);
                        drawableArr[2] = zv2.a(y34Var2.e, 1, -2);
                        drawableArr[3] = zv2.a(y34Var2.e, 2, -2);
                        drawableArr[4] = zv2.a(y34Var2.e, 3, -2);
                        drawableArr[5] = zv2.a(y34Var2.e, 4, -2);
                        drawableArr[6] = zv2.a(y34Var2.e, -2, 0);
                        drawableArr[7] = zv2.a(y34Var2.e, -2, 1);
                        drawableArr[8] = zv2.a(y34Var2.e, -2, 2);
                        drawableArr[9] = zv2.a(y34Var2.e, -2, 3);
                        drawableArr[10] = zv2.a(y34Var2.e, -2, 4);
                        Pair c = zv2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                y34Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                y34Var2.invalidate();
                            }
                            y34Var2.K = iArr3[0] == iArr3[1];
                        }
                        y34Var2.M = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = o24.f(i5 != 0 ? i94.a(replace, (String) zv2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    y34Var2.invalidate();
                    z34Var.setWidth(an.M((z34Var.d ? 3 : 0) + 30) + (i4 * 6));
                    z34Var.setHeight(((z34Var.d ? 2 : 1) * i4) + an.M(z34Var.d ? 11.66f : 15.0f));
                    int M = an.M((z34Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((z34Var.d ? 2 : 1) * i4) + an.M(z34Var.d ? 11.66f : 15.0f);
                    r84Var.getLocationOnScreen(iArr);
                    if (z34Var.d) {
                        i2 = 0;
                    } else {
                        i2 = an.M((r4 << 2) - (an.S1() ? 5 : 1)) + (y34Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < an.M(5.0f)) {
                        i2 = wr1.h(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = an.q;
                        if (i6 > point.x - an.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - an.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = r84Var.getTop() < 0 ? r84Var.getTop() : 0;
                    y34Var2.setArrowX((an.M(an.S1() ? 30.0f : 22.0f) - i7) + ((int) an.O(0.5f)));
                    z34Var.setFocusable(true);
                    z34Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    i94Var.h.requestDisallowInterceptTouchEvent(true);
                    v74Var.j1(true);
                    v74Var.J1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // z95
    public final void r(int i) {
        i94 i94Var = this.b;
        jx3 jx3Var = i94Var.m2;
        if (Build.VERSION.SDK_INT < 31 || jx3Var == null) {
            return;
        }
        if (wzf.a(i, 4)) {
            jx3Var.h(i94Var.p2.e());
        }
        jx3Var.e(i94Var.n2, i94Var.getWidth(), i94Var.getHeight());
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
