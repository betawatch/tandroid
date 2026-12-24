// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k64 implements ga5, ko9, zca, hg4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p94 b;

    public /* synthetic */ k64(p94 p94Var, byte b) {
        this.a = b;
        this.b = p94Var;
    }

    @Override // zca
    public final void a(int i) {
        int i2;
        c94 c94Var;
        byte b = this.a;
        p94 p94Var = this.b;
        switch (b) {
            case 2:
                v84 v84Var = p94Var.m0;
                int i3 = p94Var.g1;
                u84 u84Var = p94Var.r0;
                x84 x84Var = p94Var.o0;
                if (i != p94Var.w0 || !u84Var.y.isEmpty()) {
                    p94Var.l0.I0();
                    p94Var.t0.k(i, 0);
                    if (i == p94Var.v0 || i == p94Var.w0) {
                        p94Var.s0.d.setText("");
                        if (i != p94Var.w0 || (i2 = u84Var.M) < 1) {
                            q84 q84Var = p94Var.x1;
                            v84Var.g1((q84Var == null || !q84Var.A()) ? 1 : 0, 0);
                        } else {
                            v84Var.g1(i2, -cn.M(4.0f));
                        }
                        if (i == p94Var.w0) {
                            ArrayList arrayList = pq7.v1(i3).D3;
                            if (!arrayList.isEmpty()) {
                                x84Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = pq7.v1(i3).D3;
                        p94Var.n0.H((String) arrayList2.get(i - p94Var.x0));
                        int i4 = i - p94Var.x0;
                        if (i4 > 0) {
                            x84Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - p94Var.x0 < arrayList2.size() - 1) {
                            x84Var.a((String) arrayList2.get((i - p94Var.x0) + 1), true);
                        }
                    }
                    p94Var.D(2);
                    break;
                }
                break;
            default:
                c74 c74Var = p94Var.K0;
                ArrayList arrayList3 = p94Var.h1;
                d74 d74Var = p94Var.F0;
                h94 h94Var = p94Var.C0;
                z64 z64Var = p94Var.H0;
                if (!p94Var.W0) {
                    if (i != p94Var.L1) {
                        if (c74Var != null && (c94Var = c74Var.r) != null && c94Var.getSelectedCategory() != null) {
                            c74Var.b(null, false);
                            c94Var.Q1(null);
                        }
                        if (i != p94Var.J1) {
                            if (i != p94Var.K1) {
                                if (i != p94Var.M1) {
                                    int i5 = i - p94Var.I1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        p94Var.M0 = false;
                                        z64Var.I0();
                                        p94Var.F(h94Var.E(arrayList3.get(i5)), 0);
                                        p94Var.D(0);
                                        p94Var.m(0);
                                        int i6 = p94Var.K1;
                                        if (i6 <= 0 && (i6 = p94Var.J1) <= 0) {
                                            i6 = p94Var.I1;
                                        }
                                        d74Var.k(i, i6);
                                        p94Var.b2 = false;
                                        p94Var.Y();
                                        break;
                                    }
                                } else {
                                    z64Var.I0();
                                    p94Var.F(h94Var.E("premium"), 0);
                                    p94Var.D(0);
                                    int i7 = p94Var.M1;
                                    d74Var.k(i7, i7 > 0 ? i7 : p94Var.I1);
                                    break;
                                }
                            } else {
                                z64Var.I0();
                                p94Var.F(h94Var.E("fav"), 0);
                                p94Var.D(0);
                                int i8 = p94Var.K1;
                                d74Var.k(i8, i8 > 0 ? i8 : p94Var.I1);
                                break;
                            }
                        } else {
                            z64Var.I0();
                            p94Var.F(h94Var.E("recent"), 0);
                            p94Var.D(0);
                            int i9 = p94Var.J1;
                            d74Var.k(i9, i9 > 0 ? i9 : p94Var.I1);
                            break;
                        }
                    } else {
                        p94Var.x1.g(new jrc(p94Var.getContext(), new l74(p94Var), p94Var.B1, p94Var.C1, p94Var.D1, null, p94Var.d2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        String str;
        int i2;
        p94 p94Var = this.b;
        int i3 = p94Var.G1;
        int[] iArr = p94Var.H1;
        c84 c84Var = p94Var.T;
        f44 f44Var = p94Var.F1;
        if (view instanceof y84) {
            y84 y84Var = (y84) view;
            if (y84Var.b) {
                View I = c84Var.I(view);
                vp9 W = I != null ? c84Var.W(I) : null;
                if (W != null && W.b() <= p94Var.getRecentEmoji().size()) {
                    p94Var.x1.n();
                }
                c84Var.I1(view);
                return true;
            }
            if (y84Var.getSpan() == null && (str = (String) y84Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !y84Var.b ? (String) u24.j.get(replace) : null;
                boolean z = iw2.a(replace, null, null) != null;
                if (z || n44.k.contains(replace)) {
                    p94Var.V1 = y84Var;
                    p94Var.Y1 = p94Var.W1;
                    p94Var.Z1 = p94Var.X1;
                    if (z) {
                        replace = p94.c(replace, str2);
                    } else {
                        int indexOf = iw2.a.indexOf(str2) + 1;
                        e44 e44Var = f44Var.c;
                        int[] iArr2 = e44Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            e44Var.invalidate();
                        }
                    }
                    f44Var.getClass();
                    e44 e44Var2 = f44Var.c;
                    int i4 = f44Var.e;
                    boolean z2 = iw2.a(replace, null, null) != null;
                    f44Var.d = z2;
                    Drawable[] drawableArr = e44Var2.b;
                    int[] iArr3 = e44Var2.n;
                    e44Var2.f = z2;
                    e44Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = iw2.a(replace, -1, -1);
                        drawableArr[1] = iw2.a(e44Var2.e, 0, -2);
                        drawableArr[2] = iw2.a(e44Var2.e, 1, -2);
                        drawableArr[3] = iw2.a(e44Var2.e, 2, -2);
                        drawableArr[4] = iw2.a(e44Var2.e, 3, -2);
                        drawableArr[5] = iw2.a(e44Var2.e, 4, -2);
                        drawableArr[6] = iw2.a(e44Var2.e, -2, 0);
                        drawableArr[7] = iw2.a(e44Var2.e, -2, 1);
                        drawableArr[8] = iw2.a(e44Var2.e, -2, 2);
                        drawableArr[9] = iw2.a(e44Var2.e, -2, 3);
                        drawableArr[10] = iw2.a(e44Var2.e, -2, 4);
                        Pair c = iw2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                e44Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                e44Var2.invalidate();
                            }
                            e44Var2.K = iArr3[0] == iArr3[1];
                        }
                        e44Var2.M = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = u24.f(i5 != 0 ? p94.c(replace, (String) iw2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    e44Var2.invalidate();
                    f44Var.setWidth(cn.M((f44Var.d ? 3 : 0) + 30) + (i4 * 6));
                    f44Var.setHeight(((f44Var.d ? 2 : 1) * i4) + cn.M(f44Var.d ? 11.66f : 15.0f));
                    int M = cn.M((f44Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((f44Var.d ? 2 : 1) * i4) + cn.M(f44Var.d ? 11.66f : 15.0f);
                    y84Var.getLocationOnScreen(iArr);
                    if (f44Var.d) {
                        i2 = 0;
                    } else {
                        i2 = cn.M((r4 << 2) - (cn.S1() ? 5 : 1)) + (e44Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < cn.M(5.0f)) {
                        i2 = ds1.h(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = cn.q;
                        if (i6 > point.x - cn.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - cn.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = y84Var.getTop() < 0 ? y84Var.getTop() : 0;
                    e44Var2.setArrowX((cn.M(cn.S1() ? 30.0f : 22.0f) - i7) + ((int) cn.O(0.5f)));
                    f44Var.setFocusable(true);
                    f44Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    p94Var.h.requestDisallowInterceptTouchEvent(true);
                    c84Var.j1(true);
                    c84Var.I1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ga5
    public final void l(int i) {
        p94 p94Var = this.b;
        qx3 qx3Var = p94Var.m2;
        if (Build.VERSION.SDK_INT < 31 || qx3Var == null) {
            return;
        }
        if (the.a(i, 4)) {
            qx3Var.h(p94Var.p2.e());
        }
        qx3Var.e(p94Var.n2, p94Var.getWidth(), p94Var.getHeight());
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        this.b.R();
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
