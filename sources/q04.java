// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q04 implements g15, jb9, oz9, z94 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x34 b;

    public /* synthetic */ q04(x34 x34Var, byte b) {
        this.a = b;
        this.b = x34Var;
    }

    @Override // oz9
    public final void a(int i) {
        int i2;
        k34 k34Var;
        byte b = this.a;
        x34 x34Var = this.b;
        switch (b) {
            case 2:
                d34 d34Var = x34Var.j0;
                int i3 = x34Var.d1;
                c34 c34Var = x34Var.o0;
                f34 f34Var = x34Var.l0;
                if (i != x34Var.t0 || !c34Var.y.isEmpty()) {
                    x34Var.i0.G0();
                    x34Var.q0.k(i, 0);
                    if (i == x34Var.s0 || i == x34Var.t0) {
                        x34Var.p0.d.setText("");
                        if (i != x34Var.t0 || (i2 = c34Var.J) < 1) {
                            y24 y24Var = x34Var.u1;
                            d34Var.g1((y24Var == null || !y24Var.A()) ? 1 : 0, 0);
                        } else {
                            d34Var.g1(i2, -gl.M(4.0f));
                        }
                        if (i == x34Var.t0) {
                            ArrayList arrayList = fg7.s1(i3).y3;
                            if (!arrayList.isEmpty()) {
                                f34Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = fg7.s1(i3).y3;
                        x34Var.k0.H((String) arrayList2.get(i - x34Var.u0));
                        int i4 = i - x34Var.u0;
                        if (i4 > 0) {
                            f34Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - x34Var.u0 < arrayList2.size() - 1) {
                            f34Var.a((String) arrayList2.get((i - x34Var.u0) + 1), true);
                        }
                    }
                    x34Var.E(2);
                    break;
                }
                break;
            default:
                j14 j14Var = x34Var.H0;
                ArrayList arrayList3 = x34Var.e1;
                k14 k14Var = x34Var.C0;
                p34 p34Var = x34Var.z0;
                f14 f14Var = x34Var.E0;
                if (!x34Var.T0) {
                    if (i != x34Var.I1) {
                        if (j14Var != null && (k34Var = j14Var.r) != null && k34Var.getSelectedCategory() != null) {
                            j14Var.b(null, false);
                            k34Var.O1(null);
                        }
                        if (i != x34Var.G1) {
                            if (i != x34Var.H1) {
                                if (i != x34Var.J1) {
                                    int i5 = i - x34Var.F1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        x34Var.J0 = false;
                                        f14Var.G0();
                                        x34Var.G(p34Var.E(arrayList3.get(i5)), 0);
                                        x34Var.E(0);
                                        x34Var.m(0);
                                        int i6 = x34Var.H1;
                                        if (i6 <= 0 && (i6 = x34Var.G1) <= 0) {
                                            i6 = x34Var.F1;
                                        }
                                        k14Var.k(i, i6);
                                        x34Var.Y1 = false;
                                        x34Var.Z();
                                        break;
                                    }
                                } else {
                                    f14Var.G0();
                                    x34Var.G(p34Var.E("premium"), 0);
                                    x34Var.E(0);
                                    int i7 = x34Var.J1;
                                    k14Var.k(i7, i7 > 0 ? i7 : x34Var.F1);
                                    break;
                                }
                            } else {
                                f14Var.G0();
                                x34Var.G(p34Var.E("fav"), 0);
                                x34Var.E(0);
                                int i8 = x34Var.H1;
                                k14Var.k(i8, i8 > 0 ? i8 : x34Var.F1);
                                break;
                            }
                        } else {
                            f14Var.G0();
                            x34Var.G(p34Var.E("recent"), 0);
                            x34Var.E(0);
                            int i9 = x34Var.G1;
                            k14Var.k(i9, i9 > 0 ? i9 : x34Var.F1);
                            break;
                        }
                    } else {
                        x34Var.u1.g(new fbc(x34Var.getContext(), new s14(x34Var), x34Var.y1, x34Var.z1, x34Var.A1, null, x34Var.a2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // jb9
    public final boolean c(int i, View view) {
        String str;
        int i2;
        x34 x34Var = this.b;
        int i3 = x34Var.D1;
        int[] iArr = x34Var.E1;
        k24 k24Var = x34Var.Q;
        ly3 ly3Var = x34Var.C1;
        if (view instanceof g34) {
            g34 g34Var = (g34) view;
            if (g34Var.c) {
                View G = k24Var.G(view);
                yc9 U = G != null ? k24Var.U(G) : null;
                if (U != null && U.b() <= x34Var.getRecentEmoji().size()) {
                    x34Var.u1.n();
                }
                k24Var.G1(view);
                return true;
            }
            if (g34Var.getSpan() == null && (str = (String) g34Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !g34Var.c ? (String) zw3.j.get(replace) : null;
                boolean z = ms2.a(replace, null, null) != null;
                if (z || ty3.l.contains(replace)) {
                    x34Var.S1 = g34Var;
                    x34Var.V1 = x34Var.T1;
                    x34Var.W1 = x34Var.U1;
                    if (z) {
                        replace = x34.c(replace, str2);
                    } else {
                        int indexOf = ms2.a.indexOf(str2) + 1;
                        ky3 ky3Var = ly3Var.c;
                        int[] iArr2 = ky3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            ky3Var.invalidate();
                        }
                    }
                    ly3Var.getClass();
                    ky3 ky3Var2 = ly3Var.c;
                    int i4 = ly3Var.e;
                    boolean z2 = ms2.a(replace, null, null) != null;
                    ly3Var.d = z2;
                    Drawable[] drawableArr = ky3Var2.b;
                    int[] iArr3 = ky3Var2.n;
                    ky3Var2.f = z2;
                    ky3Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = ms2.a(replace, -1, -1);
                        drawableArr[1] = ms2.a(ky3Var2.e, 0, -2);
                        drawableArr[2] = ms2.a(ky3Var2.e, 1, -2);
                        drawableArr[3] = ms2.a(ky3Var2.e, 2, -2);
                        drawableArr[4] = ms2.a(ky3Var2.e, 3, -2);
                        drawableArr[5] = ms2.a(ky3Var2.e, 4, -2);
                        drawableArr[6] = ms2.a(ky3Var2.e, -2, 0);
                        drawableArr[7] = ms2.a(ky3Var2.e, -2, 1);
                        drawableArr[8] = ms2.a(ky3Var2.e, -2, 2);
                        drawableArr[9] = ms2.a(ky3Var2.e, -2, 3);
                        drawableArr[10] = ms2.a(ky3Var2.e, -2, 4);
                        Pair c = ms2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                ky3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                ky3Var2.invalidate();
                            }
                            ky3Var2.H = iArr3[0] == iArr3[1];
                        }
                        ky3Var2.J = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = zw3.f(i5 != 0 ? x34.c(replace, (String) ms2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    ky3Var2.invalidate();
                    ly3Var.setWidth(gl.M((ly3Var.d ? 3 : 0) + 30) + (i4 * 6));
                    ly3Var.setHeight(((ly3Var.d ? 2 : 1) * i4) + gl.M(ly3Var.d ? 11.66f : 15.0f));
                    int M = gl.M((ly3Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((ly3Var.d ? 2 : 1) * i4) + gl.M(ly3Var.d ? 11.66f : 15.0f);
                    g34Var.getLocationOnScreen(iArr);
                    if (ly3Var.d) {
                        i2 = 0;
                    } else {
                        i2 = gl.M((r4 << 2) - (gl.P1() ? 5 : 1)) + (ky3Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < gl.M(5.0f)) {
                        i2 = m00.A(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = gl.q;
                        if (i6 > point.x - gl.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - gl.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = g34Var.getTop() < 0 ? g34Var.getTop() : 0;
                    ky3Var2.setArrowX((gl.M(gl.P1() ? 30.0f : 22.0f) - i7) + ((int) gl.O(0.5f)));
                    ly3Var.setFocusable(true);
                    ly3Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    x34Var.h.requestDisallowInterceptTouchEvent(true);
                    k24Var.i1(true);
                    k24Var.G1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // g15
    public final void o(int i) {
        x34 x34Var = this.b;
        bs3 bs3Var = x34Var.k2;
        if (Build.VERSION.SDK_INT < 31 || bs3Var == null) {
            return;
        }
        if (azd.a(i, 4)) {
            bs3Var.h(x34Var.n2.e());
        }
        bs3Var.e(x34Var.l2, x34Var.getWidth(), x34Var.getHeight());
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        this.b.S();
    }

    @Override // z94
    public final void D(float f, int i) {
    }
}
