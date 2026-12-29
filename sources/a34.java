// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class a34 implements lc4, sg9, u4a, z55 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u54 b;

    public /* synthetic */ a34(u54 u54Var, byte b) {
        this.a = b;
        this.b = u54Var;
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        this.b.R();
    }

    @Override // u4a
    public final void a(int i) {
        int i2;
        i54 i54Var;
        byte b = this.a;
        u54 u54Var = this.b;
        switch (b) {
            case 2:
                b54 b54Var = u54Var.m0;
                int i3 = u54Var.g1;
                a54 a54Var = u54Var.r0;
                d54 d54Var = u54Var.o0;
                if (i != u54Var.w0 || !a54Var.y.isEmpty()) {
                    u54Var.l0.I0();
                    u54Var.t0.k(i, 0);
                    if (i == u54Var.v0 || i == u54Var.w0) {
                        u54Var.s0.d.setText("");
                        if (i != u54Var.w0 || (i2 = a54Var.M) < 1) {
                            w44 w44Var = u54Var.x1;
                            b54Var.g1((w44Var == null || !w44Var.A()) ? 1 : 0, 0);
                        } else {
                            b54Var.g1(i2, -nm.M(4.0f));
                        }
                        if (i == u54Var.w0) {
                            ArrayList arrayList = mk7.w1(i3).D3;
                            if (!arrayList.isEmpty()) {
                                d54Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = mk7.w1(i3).D3;
                        u54Var.n0.H((String) arrayList2.get(i - u54Var.x0));
                        int i4 = i - u54Var.x0;
                        if (i4 > 0) {
                            d54Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - u54Var.x0 < arrayList2.size() - 1) {
                            d54Var.a((String) arrayList2.get((i - u54Var.x0) + 1), true);
                        }
                    }
                    u54Var.C(2);
                    break;
                }
                break;
            default:
                i34 i34Var = u54Var.K0;
                ArrayList arrayList3 = u54Var.h1;
                p34 p34Var = u54Var.F0;
                m54 m54Var = u54Var.C0;
                k34 k34Var = u54Var.H0;
                if (!u54Var.W0) {
                    if (i != u54Var.L1) {
                        if (i34Var != null && (i54Var = i34Var.r) != null && i54Var.getSelectedCategory() != null) {
                            i34Var.b(null, false);
                            i54Var.R1(null);
                        }
                        if (i != u54Var.J1) {
                            if (i != u54Var.K1) {
                                if (i != u54Var.M1) {
                                    int i5 = i - u54Var.I1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        u54Var.M0 = false;
                                        k34Var.I0();
                                        u54Var.E(m54Var.E(arrayList3.get(i5)), 0);
                                        u54Var.C(0);
                                        u54Var.m(0);
                                        int i6 = u54Var.K1;
                                        if (i6 <= 0 && (i6 = u54Var.J1) <= 0) {
                                            i6 = u54Var.I1;
                                        }
                                        p34Var.k(i, i6);
                                        u54Var.b2 = false;
                                        u54Var.Z();
                                        break;
                                    }
                                } else {
                                    k34Var.I0();
                                    u54Var.E(m54Var.E("premium"), 0);
                                    u54Var.C(0);
                                    int i7 = u54Var.M1;
                                    p34Var.k(i7, i7 > 0 ? i7 : u54Var.I1);
                                    break;
                                }
                            } else {
                                k34Var.I0();
                                u54Var.E(m54Var.E("fav"), 0);
                                u54Var.C(0);
                                int i8 = u54Var.K1;
                                p34Var.k(i8, i8 > 0 ? i8 : u54Var.I1);
                                break;
                            }
                        } else {
                            k34Var.I0();
                            u54Var.E(m54Var.E("recent"), 0);
                            u54Var.C(0);
                            int i9 = u54Var.J1;
                            p34Var.k(i9, i9 > 0 ? i9 : u54Var.I1);
                            break;
                        }
                    } else {
                        u54Var.x1.f(new y4f(u54Var.getContext(), new v34(u54Var), u54Var.B1, u54Var.C1, u54Var.D1, null, u54Var.d2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        String str;
        int i2;
        u54 u54Var = this.b;
        int i3 = u54Var.G1;
        int[] iArr = u54Var.H1;
        i44 i44Var = u54Var.T;
        y04 y04Var = u54Var.F1;
        if (view instanceof e54) {
            e54 e54Var = (e54) view;
            if (e54Var.b) {
                View I = i44Var.I(view);
                ci9 W = I != null ? i44Var.W(I) : null;
                if (W != null && W.b() <= u54Var.getRecentEmoji().size()) {
                    u54Var.x1.n();
                }
                i44Var.J1(view);
                return true;
            }
            if (e54Var.getSpan() == null && (str = (String) e54Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !e54Var.b ? (String) oz3.j.get(replace) : null;
                boolean z = mt2.a(replace, null, null) != null;
                if (z || g14.k.contains(replace)) {
                    u54Var.V1 = e54Var;
                    u54Var.Y1 = u54Var.W1;
                    u54Var.Z1 = u54Var.X1;
                    if (z) {
                        replace = u54.b(replace, str2);
                    } else {
                        int indexOf = mt2.a.indexOf(str2) + 1;
                        x04 x04Var = y04Var.c;
                        int[] iArr2 = x04Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            x04Var.invalidate();
                        }
                    }
                    y04Var.getClass();
                    x04 x04Var2 = y04Var.c;
                    int i4 = y04Var.e;
                    boolean z2 = mt2.a(replace, null, null) != null;
                    y04Var.d = z2;
                    Drawable[] drawableArr = x04Var2.b;
                    int[] iArr3 = x04Var2.n;
                    x04Var2.f = z2;
                    x04Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = mt2.a(replace, -1, -1);
                        drawableArr[1] = mt2.a(x04Var2.e, 0, -2);
                        drawableArr[2] = mt2.a(x04Var2.e, 1, -2);
                        drawableArr[3] = mt2.a(x04Var2.e, 2, -2);
                        drawableArr[4] = mt2.a(x04Var2.e, 3, -2);
                        drawableArr[5] = mt2.a(x04Var2.e, 4, -2);
                        drawableArr[6] = mt2.a(x04Var2.e, -2, 0);
                        drawableArr[7] = mt2.a(x04Var2.e, -2, 1);
                        drawableArr[8] = mt2.a(x04Var2.e, -2, 2);
                        drawableArr[9] = mt2.a(x04Var2.e, -2, 3);
                        drawableArr[10] = mt2.a(x04Var2.e, -2, 4);
                        Pair c = mt2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                x04Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                x04Var2.invalidate();
                            }
                            x04Var2.K = iArr3[0] == iArr3[1];
                        }
                        x04Var2.M = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = oz3.f(i5 != 0 ? u54.b(replace, (String) mt2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    x04Var2.invalidate();
                    y04Var.setWidth(nm.M((y04Var.d ? 3 : 0) + 30) + (i4 * 6));
                    y04Var.setHeight(((y04Var.d ? 2 : 1) * i4) + nm.M(y04Var.d ? 11.66f : 15.0f));
                    int M = nm.M((y04Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((y04Var.d ? 2 : 1) * i4) + nm.M(y04Var.d ? 11.66f : 15.0f);
                    e54Var.getLocationOnScreen(iArr);
                    if (y04Var.d) {
                        i2 = 0;
                    } else {
                        i2 = nm.M((r4 << 2) - (nm.S1() ? 5 : 1)) + (x04Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < nm.M(5.0f)) {
                        i2 = oq1.h(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = nm.q;
                        if (i6 > point.x - nm.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - nm.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = e54Var.getTop() < 0 ? e54Var.getTop() : 0;
                    x04Var2.setArrowX((nm.M(nm.S1() ? 30.0f : 22.0f) - i7) + ((int) nm.O(0.5f)));
                    y04Var.setFocusable(true);
                    y04Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    u54Var.h.requestDisallowInterceptTouchEvent(true);
                    i44Var.j1(true);
                    i44Var.J1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // z55
    public final void l(int i) {
        u54 u54Var = this.b;
        ju3 ju3Var = u54Var.m2;
        if (Build.VERSION.SDK_INT < 31 || ju3Var == null) {
            return;
        }
        if (uvg.a(i, 4)) {
            ju3Var.h(u54Var.p2.e());
        }
        ju3Var.e(u54Var.n2, u54Var.getWidth(), u54Var.getHeight());
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
