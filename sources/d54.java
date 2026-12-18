// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d54 implements x85, rm9, lba, df4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i84 b;

    public /* synthetic */ d54(i84 i84Var, byte b) {
        this.a = b;
        this.b = i84Var;
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        this.b.R();
    }

    @Override // lba
    public final void a(int i) {
        int i2;
        v74 v74Var;
        byte b = this.a;
        i84 i84Var = this.b;
        switch (b) {
            case 2:
                o74 o74Var = i84Var.m0;
                int i3 = i84Var.g1;
                n74 n74Var = i84Var.r0;
                q74 q74Var = i84Var.o0;
                if (i != i84Var.w0 || !n74Var.y.isEmpty()) {
                    i84Var.l0.I0();
                    i84Var.t0.k(i, 0);
                    if (i == i84Var.v0 || i == i84Var.w0) {
                        i84Var.s0.d.setText("");
                        if (i != i84Var.w0 || (i2 = n74Var.M) < 1) {
                            j74 j74Var = i84Var.x1;
                            o74Var.g1((j74Var == null || !j74Var.A()) ? 1 : 0, 0);
                        } else {
                            o74Var.g1(i2, -cm.M(4.0f));
                        }
                        if (i == i84Var.w0) {
                            ArrayList arrayList = ep7.s1(i3).D3;
                            if (!arrayList.isEmpty()) {
                                q74Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = ep7.s1(i3).D3;
                        i84Var.n0.H((String) arrayList2.get(i - i84Var.x0));
                        int i4 = i - i84Var.x0;
                        if (i4 > 0) {
                            q74Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - i84Var.x0 < arrayList2.size() - 1) {
                            q74Var.a((String) arrayList2.get((i - i84Var.x0) + 1), true);
                        }
                    }
                    i84Var.C(2);
                    break;
                }
                break;
            default:
                v54 v54Var = i84Var.K0;
                ArrayList arrayList3 = i84Var.h1;
                w54 w54Var = i84Var.F0;
                a84 a84Var = i84Var.C0;
                s54 s54Var = i84Var.H0;
                if (!i84Var.W0) {
                    if (i != i84Var.L1) {
                        if (v54Var != null && (v74Var = v54Var.r) != null && v74Var.getSelectedCategory() != null) {
                            v54Var.b(null, false);
                            v74Var.P1(null);
                        }
                        if (i != i84Var.J1) {
                            if (i != i84Var.K1) {
                                if (i != i84Var.M1) {
                                    int i5 = i - i84Var.I1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        i84Var.M0 = false;
                                        s54Var.I0();
                                        i84Var.E(a84Var.E(arrayList3.get(i5)), 0);
                                        i84Var.C(0);
                                        i84Var.m(0);
                                        int i6 = i84Var.K1;
                                        if (i6 <= 0 && (i6 = i84Var.J1) <= 0) {
                                            i6 = i84Var.I1;
                                        }
                                        w54Var.k(i, i6);
                                        i84Var.b2 = false;
                                        i84Var.Y();
                                        break;
                                    }
                                } else {
                                    s54Var.I0();
                                    i84Var.E(a84Var.E("premium"), 0);
                                    i84Var.C(0);
                                    int i7 = i84Var.M1;
                                    w54Var.k(i7, i7 > 0 ? i7 : i84Var.I1);
                                    break;
                                }
                            } else {
                                s54Var.I0();
                                i84Var.E(a84Var.E("fav"), 0);
                                i84Var.C(0);
                                int i8 = i84Var.K1;
                                w54Var.k(i8, i8 > 0 ? i8 : i84Var.I1);
                                break;
                            }
                        } else {
                            s54Var.I0();
                            i84Var.E(a84Var.E("recent"), 0);
                            i84Var.C(0);
                            int i9 = i84Var.J1;
                            w54Var.k(i9, i9 > 0 ? i9 : i84Var.I1);
                            break;
                        }
                    } else {
                        i84Var.x1.g(new epc(i84Var.getContext(), new e64(i84Var), i84Var.B1, i84Var.C1, i84Var.D1, null, i84Var.d2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        String str;
        int i2;
        i84 i84Var = this.b;
        int i3 = i84Var.G1;
        int[] iArr = i84Var.H1;
        v64 v64Var = i84Var.T;
        x24 x24Var = i84Var.F1;
        if (view instanceof r74) {
            r74 r74Var = (r74) view;
            if (r74Var.b) {
                View I = v64Var.I(view);
                co9 W = I != null ? v64Var.W(I) : null;
                if (W != null && W.b() <= i84Var.getRecentEmoji().size()) {
                    i84Var.x1.n();
                }
                v64Var.H1(view);
                return true;
            }
            if (r74Var.getSpan() == null && (str = (String) r74Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !r74Var.b ? (String) m14.j.get(replace) : null;
                boolean z = fv2.a(replace, null, null) != null;
                if (z || f34.k.contains(replace)) {
                    i84Var.V1 = r74Var;
                    i84Var.Y1 = i84Var.W1;
                    i84Var.Z1 = i84Var.X1;
                    if (z) {
                        replace = i84.c(replace, str2);
                    } else {
                        int indexOf = fv2.a.indexOf(str2) + 1;
                        w24 w24Var = x24Var.c;
                        int[] iArr2 = w24Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            w24Var.invalidate();
                        }
                    }
                    x24Var.getClass();
                    w24 w24Var2 = x24Var.c;
                    int i4 = x24Var.e;
                    boolean z2 = fv2.a(replace, null, null) != null;
                    x24Var.d = z2;
                    Drawable[] drawableArr = w24Var2.b;
                    int[] iArr3 = w24Var2.n;
                    w24Var2.f = z2;
                    w24Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = fv2.a(replace, -1, -1);
                        drawableArr[1] = fv2.a(w24Var2.e, 0, -2);
                        drawableArr[2] = fv2.a(w24Var2.e, 1, -2);
                        drawableArr[3] = fv2.a(w24Var2.e, 2, -2);
                        drawableArr[4] = fv2.a(w24Var2.e, 3, -2);
                        drawableArr[5] = fv2.a(w24Var2.e, 4, -2);
                        drawableArr[6] = fv2.a(w24Var2.e, -2, 0);
                        drawableArr[7] = fv2.a(w24Var2.e, -2, 1);
                        drawableArr[8] = fv2.a(w24Var2.e, -2, 2);
                        drawableArr[9] = fv2.a(w24Var2.e, -2, 3);
                        drawableArr[10] = fv2.a(w24Var2.e, -2, 4);
                        Pair c = fv2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                w24Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                w24Var2.invalidate();
                            }
                            w24Var2.K = iArr3[0] == iArr3[1];
                        }
                        w24Var2.M = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = m14.f(i5 != 0 ? i84.c(replace, (String) fv2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    w24Var2.invalidate();
                    x24Var.setWidth(cm.M((x24Var.d ? 3 : 0) + 30) + (i4 * 6));
                    x24Var.setHeight(((x24Var.d ? 2 : 1) * i4) + cm.M(x24Var.d ? 11.66f : 15.0f));
                    int M = cm.M((x24Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((x24Var.d ? 2 : 1) * i4) + cm.M(x24Var.d ? 11.66f : 15.0f);
                    r74Var.getLocationOnScreen(iArr);
                    if (x24Var.d) {
                        i2 = 0;
                    } else {
                        i2 = cm.M((r4 << 2) - (cm.R1() ? 5 : 1)) + (w24Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < cm.M(5.0f)) {
                        i2 = fr1.h(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = cm.q;
                        if (i6 > point.x - cm.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - cm.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = r74Var.getTop() < 0 ? r74Var.getTop() : 0;
                    w24Var2.setArrowX((cm.M(cm.R1() ? 30.0f : 22.0f) - i7) + ((int) cm.O(0.5f)));
                    x24Var.setFocusable(true);
                    x24Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    i84Var.h.requestDisallowInterceptTouchEvent(true);
                    v64Var.i1(true);
                    v64Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // x85
    public final void r(int i) {
        i84 i84Var = this.b;
        jw3 jw3Var = i84Var.m2;
        if (Build.VERSION.SDK_INT < 31 || jw3Var == null) {
            return;
        }
        if (dfe.a(i, 4)) {
            jw3Var.h(i84Var.p2.e());
        }
        jw3Var.e(i84Var.n2, i84Var.getWidth(), i84Var.getHeight());
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
