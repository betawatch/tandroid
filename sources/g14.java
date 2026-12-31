// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class g14 implements ka4, hb9, wy9, f35 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w34 b;

    public /* synthetic */ g14(w34 w34Var, byte b) {
        this.a = b;
        this.b = w34Var;
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        this.b.R();
    }

    @Override // wy9
    public final void a(int i) {
        int i2;
        l34 l34Var;
        byte b = this.a;
        w34 w34Var = this.b;
        switch (b) {
            case 2:
                f34 f34Var = w34Var.m0;
                int i3 = w34Var.g1;
                e34 e34Var = w34Var.r0;
                oj3 oj3Var = w34Var.o0;
                if (i != w34Var.w0 || !e34Var.y.isEmpty()) {
                    w34Var.l0.I0();
                    w34Var.t0.k(i, 0);
                    if (i == w34Var.v0 || i == w34Var.w0) {
                        w34Var.s0.d.setText("");
                        if (i != w34Var.w0 || (i2 = e34Var.M) < 1) {
                            a34 a34Var = w34Var.x1;
                            f34Var.g1((a34Var == null || !a34Var.A()) ? 1 : 0, 0);
                        } else {
                            f34Var.g1(i2, -pm.M(4.0f));
                        }
                        if (i == w34Var.w0) {
                            ArrayList arrayList = gg7.w1(i3).D3;
                            if (!arrayList.isEmpty()) {
                                oj3Var.s((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = gg7.w1(i3).D3;
                        w34Var.n0.H((String) arrayList2.get(i - w34Var.x0));
                        int i4 = i - w34Var.x0;
                        if (i4 > 0) {
                            oj3Var.s((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - w34Var.x0 < arrayList2.size() - 1) {
                            oj3Var.s((String) arrayList2.get((i - w34Var.x0) + 1), true);
                        }
                    }
                    w34Var.C(2);
                    break;
                }
                break;
            default:
                o14 o14Var = w34Var.K0;
                ArrayList arrayList3 = w34Var.h1;
                v14 v14Var = w34Var.F0;
                p34 p34Var = w34Var.C0;
                q14 q14Var = w34Var.H0;
                if (!w34Var.W0) {
                    if (i != w34Var.L1) {
                        if (o14Var != null && (l34Var = o14Var.r) != null && l34Var.getSelectedCategory() != null) {
                            o14Var.b(null, false);
                            l34Var.R1(null);
                        }
                        if (i != w34Var.J1) {
                            if (i != w34Var.K1) {
                                if (i != w34Var.M1) {
                                    int i5 = i - w34Var.I1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        w34Var.M0 = false;
                                        q14Var.I0();
                                        w34Var.E(p34Var.E(arrayList3.get(i5)), 0);
                                        w34Var.C(0);
                                        w34Var.m(0);
                                        int i6 = w34Var.K1;
                                        if (i6 <= 0 && (i6 = w34Var.J1) <= 0) {
                                            i6 = w34Var.I1;
                                        }
                                        v14Var.k(i, i6);
                                        w34Var.b2 = false;
                                        w34Var.Y();
                                        break;
                                    }
                                } else {
                                    q14Var.I0();
                                    w34Var.E(p34Var.E("premium"), 0);
                                    w34Var.C(0);
                                    int i7 = w34Var.M1;
                                    v14Var.k(i7, i7 > 0 ? i7 : w34Var.I1);
                                    break;
                                }
                            } else {
                                q14Var.I0();
                                w34Var.E(p34Var.E("fav"), 0);
                                w34Var.C(0);
                                int i8 = w34Var.K1;
                                v14Var.k(i8, i8 > 0 ? i8 : w34Var.I1);
                                break;
                            }
                        } else {
                            q14Var.I0();
                            w34Var.E(p34Var.E("recent"), 0);
                            w34Var.C(0);
                            int i9 = w34Var.J1;
                            v14Var.k(i9, i9 > 0 ? i9 : w34Var.I1);
                            break;
                        }
                    } else {
                        w34Var.x1.f(new edf(w34Var.getContext(), new b24(w34Var), w34Var.B1, w34Var.C1, w34Var.D1, null, w34Var.d2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        String str;
        int i2;
        w34 w34Var = this.b;
        int i3 = w34Var.G1;
        int[] iArr = w34Var.H1;
        n24 n24Var = w34Var.T;
        hz3 hz3Var = w34Var.F1;
        if (view instanceof h34) {
            h34 h34Var = (h34) view;
            if (h34Var.b) {
                View I = n24Var.I(view);
                rc9 W = I != null ? n24Var.W(I) : null;
                if (W != null && W.b() <= w34Var.getRecentEmoji().size()) {
                    w34Var.x1.m();
                }
                n24Var.J1(view);
                return true;
            }
            if (h34Var.getSpan() == null && (str = (String) h34Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !h34Var.b ? (String) wx3.j.get(replace) : null;
                boolean z = wr2.a(replace, null, null) != null;
                if (z || pz3.k.contains(replace)) {
                    w34Var.V1 = h34Var;
                    w34Var.Y1 = w34Var.W1;
                    w34Var.Z1 = w34Var.X1;
                    if (z) {
                        replace = w34.a(replace, str2);
                    } else {
                        int indexOf = wr2.a.indexOf(str2) + 1;
                        gz3 gz3Var = hz3Var.c;
                        int[] iArr2 = gz3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            gz3Var.invalidate();
                        }
                    }
                    hz3Var.getClass();
                    gz3 gz3Var2 = hz3Var.c;
                    int i4 = hz3Var.e;
                    boolean z2 = wr2.a(replace, null, null) != null;
                    hz3Var.d = z2;
                    Drawable[] drawableArr = gz3Var2.b;
                    int[] iArr3 = gz3Var2.n;
                    gz3Var2.f = z2;
                    gz3Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = wr2.a(replace, -1, -1);
                        drawableArr[1] = wr2.a(gz3Var2.e, 0, -2);
                        drawableArr[2] = wr2.a(gz3Var2.e, 1, -2);
                        drawableArr[3] = wr2.a(gz3Var2.e, 2, -2);
                        drawableArr[4] = wr2.a(gz3Var2.e, 3, -2);
                        drawableArr[5] = wr2.a(gz3Var2.e, 4, -2);
                        drawableArr[6] = wr2.a(gz3Var2.e, -2, 0);
                        drawableArr[7] = wr2.a(gz3Var2.e, -2, 1);
                        drawableArr[8] = wr2.a(gz3Var2.e, -2, 2);
                        drawableArr[9] = wr2.a(gz3Var2.e, -2, 3);
                        drawableArr[10] = wr2.a(gz3Var2.e, -2, 4);
                        Pair c = wr2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                gz3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                gz3Var2.invalidate();
                            }
                            gz3Var2.K = iArr3[0] == iArr3[1];
                        }
                        gz3Var2.M = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = wx3.f(i5 != 0 ? w34.a(replace, (String) wr2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    gz3Var2.invalidate();
                    hz3Var.setWidth(pm.M((hz3Var.d ? 3 : 0) + 30) + (i4 * 6));
                    hz3Var.setHeight(((hz3Var.d ? 2 : 1) * i4) + pm.M(hz3Var.d ? 11.66f : 15.0f));
                    int M = pm.M((hz3Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((hz3Var.d ? 2 : 1) * i4) + pm.M(hz3Var.d ? 11.66f : 15.0f);
                    h34Var.getLocationOnScreen(iArr);
                    if (hz3Var.d) {
                        i2 = 0;
                    } else {
                        i2 = pm.M((r4 << 2) - (pm.S1() ? 5 : 1)) + (gz3Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < pm.M(5.0f)) {
                        i2 = vp1.h(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = pm.q;
                        if (i6 > point.x - pm.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - pm.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = h34Var.getTop() < 0 ? h34Var.getTop() : 0;
                    gz3Var2.setArrowX((pm.M(pm.S1() ? 30.0f : 22.0f) - i7) + ((int) pm.O(0.5f)));
                    hz3Var.setFocusable(true);
                    hz3Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    w34Var.h.requestDisallowInterceptTouchEvent(true);
                    n24Var.j1(true);
                    n24Var.J1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // f35
    public final void r(int i) {
        w34 w34Var = this.b;
        ts3 ts3Var = w34Var.m2;
        if (Build.VERSION.SDK_INT < 31 || ts3Var == null) {
            return;
        }
        if (o3h.a(i, 4)) {
            ts3Var.h(w34Var.p2.e());
        }
        ts3Var.e(w34Var.n2, w34Var.getWidth(), w34Var.getHeight());
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }
}
