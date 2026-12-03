// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l14 implements b25, cc9, f0a, ta4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s44 b;

    public /* synthetic */ l14(s44 s44Var, byte b) {
        this.a = b;
        this.b = s44Var;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        this.b.S();
    }

    @Override // f0a
    public final void a(int i) {
        int i2;
        f44 f44Var;
        byte b = this.a;
        s44 s44Var = this.b;
        switch (b) {
            case 2:
                y34 y34Var = s44Var.j0;
                int i3 = s44Var.d1;
                x34 x34Var = s44Var.o0;
                a44 a44Var = s44Var.l0;
                if (i != s44Var.t0 || !x34Var.y.isEmpty()) {
                    s44Var.i0.G0();
                    s44Var.q0.k(i, 0);
                    if (i == s44Var.s0 || i == s44Var.t0) {
                        s44Var.p0.d.setText("");
                        if (i != s44Var.t0 || (i2 = x34Var.J) < 1) {
                            t34 t34Var = s44Var.u1;
                            y34Var.g1((t34Var == null || !t34Var.A()) ? 1 : 0, 0);
                        } else {
                            y34Var.g1(i2, -pl.M(4.0f));
                        }
                        if (i == s44Var.t0) {
                            ArrayList arrayList = ah7.s1(i3).A3;
                            if (!arrayList.isEmpty()) {
                                a44Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = ah7.s1(i3).A3;
                        s44Var.k0.H((String) arrayList2.get(i - s44Var.u0));
                        int i4 = i - s44Var.u0;
                        if (i4 > 0) {
                            a44Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - s44Var.u0 < arrayList2.size() - 1) {
                            a44Var.a((String) arrayList2.get((i - s44Var.u0) + 1), true);
                        }
                    }
                    s44Var.C(2);
                    break;
                }
                break;
            default:
                e24 e24Var = s44Var.H0;
                ArrayList arrayList3 = s44Var.e1;
                f24 f24Var = s44Var.C0;
                k44 k44Var = s44Var.z0;
                a24 a24Var = s44Var.E0;
                if (!s44Var.T0) {
                    if (i != s44Var.I1) {
                        if (e24Var != null && (f44Var = e24Var.r) != null && f44Var.getSelectedCategory() != null) {
                            e24Var.b(null, false);
                            f44Var.P1(null);
                        }
                        if (i != s44Var.G1) {
                            if (i != s44Var.H1) {
                                if (i != s44Var.J1) {
                                    int i5 = i - s44Var.F1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        s44Var.J0 = false;
                                        a24Var.G0();
                                        s44Var.F(k44Var.E(arrayList3.get(i5)), 0);
                                        s44Var.C(0);
                                        s44Var.m(0);
                                        int i6 = s44Var.H1;
                                        if (i6 <= 0 && (i6 = s44Var.G1) <= 0) {
                                            i6 = s44Var.F1;
                                        }
                                        f24Var.k(i, i6);
                                        s44Var.Y1 = false;
                                        s44Var.Z();
                                        break;
                                    }
                                } else {
                                    a24Var.G0();
                                    s44Var.F(k44Var.E("premium"), 0);
                                    s44Var.C(0);
                                    int i7 = s44Var.J1;
                                    f24Var.k(i7, i7 > 0 ? i7 : s44Var.F1);
                                    break;
                                }
                            } else {
                                a24Var.G0();
                                s44Var.F(k44Var.E("fav"), 0);
                                s44Var.C(0);
                                int i8 = s44Var.H1;
                                f24Var.k(i8, i8 > 0 ? i8 : s44Var.F1);
                                break;
                            }
                        } else {
                            a24Var.G0();
                            s44Var.F(k44Var.E("recent"), 0);
                            s44Var.C(0);
                            int i9 = s44Var.G1;
                            f24Var.k(i9, i9 > 0 ? i9 : s44Var.F1);
                            break;
                        }
                    } else {
                        s44Var.u1.g(new bcc(s44Var.getContext(), new n24(s44Var), s44Var.y1, s44Var.z1, s44Var.A1, null, s44Var.a2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        String str;
        int i2;
        s44 s44Var = this.b;
        int i3 = s44Var.D1;
        int[] iArr = s44Var.E1;
        f34 f34Var = s44Var.Q;
        fz3 fz3Var = s44Var.C1;
        if (view instanceof b44) {
            b44 b44Var = (b44) view;
            if (b44Var.c) {
                View G = f34Var.G(view);
                pd9 U = G != null ? f34Var.U(G) : null;
                if (U != null && U.b() <= s44Var.getRecentEmoji().size()) {
                    s44Var.u1.n();
                }
                f34Var.H1(view);
                return true;
            }
            if (b44Var.getSpan() == null && (str = (String) b44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !b44Var.c ? (String) tx3.j.get(replace) : null;
                boolean z = ft2.a(replace, null, null) != null;
                if (z || nz3.l.contains(replace)) {
                    s44Var.S1 = b44Var;
                    s44Var.V1 = s44Var.T1;
                    s44Var.W1 = s44Var.U1;
                    if (z) {
                        replace = s44.c(replace, str2);
                    } else {
                        int indexOf = ft2.a.indexOf(str2) + 1;
                        ez3 ez3Var = fz3Var.c;
                        int[] iArr2 = ez3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            ez3Var.invalidate();
                        }
                    }
                    fz3Var.getClass();
                    ez3 ez3Var2 = fz3Var.c;
                    int i4 = fz3Var.e;
                    boolean z2 = ft2.a(replace, null, null) != null;
                    fz3Var.d = z2;
                    Drawable[] drawableArr = ez3Var2.b;
                    int[] iArr3 = ez3Var2.n;
                    ez3Var2.f = z2;
                    ez3Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = ft2.a(replace, -1, -1);
                        drawableArr[1] = ft2.a(ez3Var2.e, 0, -2);
                        drawableArr[2] = ft2.a(ez3Var2.e, 1, -2);
                        drawableArr[3] = ft2.a(ez3Var2.e, 2, -2);
                        drawableArr[4] = ft2.a(ez3Var2.e, 3, -2);
                        drawableArr[5] = ft2.a(ez3Var2.e, 4, -2);
                        drawableArr[6] = ft2.a(ez3Var2.e, -2, 0);
                        drawableArr[7] = ft2.a(ez3Var2.e, -2, 1);
                        drawableArr[8] = ft2.a(ez3Var2.e, -2, 2);
                        drawableArr[9] = ft2.a(ez3Var2.e, -2, 3);
                        drawableArr[10] = ft2.a(ez3Var2.e, -2, 4);
                        Pair c = ft2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                ez3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                ez3Var2.invalidate();
                            }
                            ez3Var2.H = iArr3[0] == iArr3[1];
                        }
                        ez3Var2.J = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = tx3.f(i5 != 0 ? s44.c(replace, (String) ft2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    ez3Var2.invalidate();
                    fz3Var.setWidth(pl.M((fz3Var.d ? 3 : 0) + 30) + (i4 * 6));
                    fz3Var.setHeight(((fz3Var.d ? 2 : 1) * i4) + pl.M(fz3Var.d ? 11.66f : 15.0f));
                    int M = pl.M((fz3Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((fz3Var.d ? 2 : 1) * i4) + pl.M(fz3Var.d ? 11.66f : 15.0f);
                    b44Var.getLocationOnScreen(iArr);
                    if (fz3Var.d) {
                        i2 = 0;
                    } else {
                        i2 = pl.M((r4 << 2) - (pl.Q1() ? 5 : 1)) + (ez3Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < pl.M(5.0f)) {
                        i2 = a10.A(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = pl.q;
                        if (i6 > point.x - pl.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - pl.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = b44Var.getTop() < 0 ? b44Var.getTop() : 0;
                    ez3Var2.setArrowX((pl.M(pl.Q1() ? 30.0f : 22.0f) - i7) + ((int) pl.O(0.5f)));
                    fz3Var.setFocusable(true);
                    fz3Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    s44Var.h.requestDisallowInterceptTouchEvent(true);
                    f34Var.i1(true);
                    f34Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // b25
    public final void o(int i) {
        s44 s44Var = this.b;
        vs3 vs3Var = s44Var.k2;
        if (Build.VERSION.SDK_INT < 31 || vs3Var == null) {
            return;
        }
        if (a0e.a(i, 4)) {
            vs3Var.h(s44Var.n2.e());
        }
        vs3Var.e(s44Var.l2, s44Var.getWidth(), s44Var.getHeight());
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
