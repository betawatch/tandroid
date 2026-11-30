// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz3 implements oz4, b99, fx9, b94 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x24 b;

    public /* synthetic */ qz3(x24 x24Var, byte b) {
        this.a = b;
        this.b = x24Var;
    }

    @Override // fx9
    public final void a(int i) {
        int i2;
        k24 k24Var;
        byte b = this.a;
        x24 x24Var = this.b;
        switch (b) {
            case 2:
                d24 d24Var = x24Var.j0;
                int i3 = x24Var.d1;
                c24 c24Var = x24Var.o0;
                f24 f24Var = x24Var.l0;
                if (i != x24Var.t0 || !c24Var.y.isEmpty()) {
                    x24Var.i0.F0();
                    x24Var.q0.k(i, 0);
                    if (i == x24Var.s0 || i == x24Var.t0) {
                        x24Var.p0.d.setText("");
                        if (i != x24Var.t0 || (i2 = c24Var.J) < 1) {
                            y14 y14Var = x24Var.u1;
                            d24Var.g1((y14Var == null || !y14Var.A()) ? 1 : 0, 0);
                        } else {
                            d24Var.g1(i2, -gl.M(4.0f));
                        }
                        if (i == x24Var.t0) {
                            ArrayList arrayList = ce7.s1(i3).y3;
                            if (!arrayList.isEmpty()) {
                                f24Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = ce7.s1(i3).y3;
                        x24Var.k0.H((String) arrayList2.get(i - x24Var.u0));
                        int i4 = i - x24Var.u0;
                        if (i4 > 0) {
                            f24Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - x24Var.u0 < arrayList2.size() - 1) {
                            f24Var.a((String) arrayList2.get((i - x24Var.u0) + 1), true);
                        }
                    }
                    x24Var.D(2);
                    break;
                }
                break;
            default:
                j04 j04Var = x24Var.H0;
                ArrayList arrayList3 = x24Var.e1;
                k04 k04Var = x24Var.C0;
                p24 p24Var = x24Var.z0;
                f04 f04Var = x24Var.E0;
                if (!x24Var.T0) {
                    if (i != x24Var.I1) {
                        if (j04Var != null && (k24Var = j04Var.r) != null && k24Var.getSelectedCategory() != null) {
                            j04Var.b(null, false);
                            k24Var.L1(null);
                        }
                        if (i != x24Var.G1) {
                            if (i != x24Var.H1) {
                                if (i != x24Var.J1) {
                                    int i5 = i - x24Var.F1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        x24Var.J0 = false;
                                        f04Var.F0();
                                        x24Var.F(p24Var.E(arrayList3.get(i5)), 0);
                                        x24Var.D(0);
                                        x24Var.m(0);
                                        int i6 = x24Var.H1;
                                        if (i6 <= 0 && (i6 = x24Var.G1) <= 0) {
                                            i6 = x24Var.F1;
                                        }
                                        k04Var.k(i, i6);
                                        x24Var.Y1 = false;
                                        x24Var.Y();
                                        break;
                                    }
                                } else {
                                    f04Var.F0();
                                    x24Var.F(p24Var.E("premium"), 0);
                                    x24Var.D(0);
                                    int i7 = x24Var.J1;
                                    k04Var.k(i7, i7 > 0 ? i7 : x24Var.F1);
                                    break;
                                }
                            } else {
                                f04Var.F0();
                                x24Var.F(p24Var.E("fav"), 0);
                                x24Var.D(0);
                                int i8 = x24Var.H1;
                                k04Var.k(i8, i8 > 0 ? i8 : x24Var.F1);
                                break;
                            }
                        } else {
                            f04Var.F0();
                            x24Var.F(p24Var.E("recent"), 0);
                            x24Var.D(0);
                            int i9 = x24Var.G1;
                            k04Var.k(i9, i9 > 0 ? i9 : x24Var.F1);
                            break;
                        }
                    } else {
                        x24Var.u1.g(new t8c(x24Var.getContext(), new s04(x24Var), x24Var.y1, x24Var.z1, x24Var.A1, null, x24Var.a2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // b99
    public final boolean e(int i, View view) {
        String str;
        int i2;
        x24 x24Var = this.b;
        int i3 = x24Var.D1;
        int[] iArr = x24Var.E1;
        k14 k14Var = x24Var.Q;
        kx3 kx3Var = x24Var.C1;
        if (view instanceof g24) {
            g24 g24Var = (g24) view;
            if (g24Var.c) {
                View G = k14Var.G(view);
                na9 U = G != null ? k14Var.U(G) : null;
                if (U != null && U.b() <= x24Var.getRecentEmoji().size()) {
                    x24Var.u1.n();
                }
                k14Var.D1(view);
                return true;
            }
            if (g24Var.getSpan() == null && (str = (String) g24Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !g24Var.c ? (String) yv3.j.get(replace) : null;
                boolean z = sr2.a(replace, null, null) != null;
                if (z || sx3.l.contains(replace)) {
                    x24Var.S1 = g24Var;
                    x24Var.V1 = x24Var.T1;
                    x24Var.W1 = x24Var.U1;
                    if (z) {
                        replace = x24.c(replace, str2);
                    } else {
                        int indexOf = sr2.a.indexOf(str2) + 1;
                        jx3 jx3Var = kx3Var.c;
                        int[] iArr2 = jx3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            jx3Var.invalidate();
                        }
                    }
                    kx3Var.getClass();
                    jx3 jx3Var2 = kx3Var.c;
                    int i4 = kx3Var.e;
                    boolean z2 = sr2.a(replace, null, null) != null;
                    kx3Var.d = z2;
                    Drawable[] drawableArr = jx3Var2.b;
                    int[] iArr3 = jx3Var2.n;
                    jx3Var2.f = z2;
                    jx3Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = sr2.a(replace, -1, -1);
                        drawableArr[1] = sr2.a(jx3Var2.e, 0, -2);
                        drawableArr[2] = sr2.a(jx3Var2.e, 1, -2);
                        drawableArr[3] = sr2.a(jx3Var2.e, 2, -2);
                        drawableArr[4] = sr2.a(jx3Var2.e, 3, -2);
                        drawableArr[5] = sr2.a(jx3Var2.e, 4, -2);
                        drawableArr[6] = sr2.a(jx3Var2.e, -2, 0);
                        drawableArr[7] = sr2.a(jx3Var2.e, -2, 1);
                        drawableArr[8] = sr2.a(jx3Var2.e, -2, 2);
                        drawableArr[9] = sr2.a(jx3Var2.e, -2, 3);
                        drawableArr[10] = sr2.a(jx3Var2.e, -2, 4);
                        Pair c = sr2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                jx3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                jx3Var2.invalidate();
                            }
                            jx3Var2.H = iArr3[0] == iArr3[1];
                        }
                        jx3Var2.J = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = yv3.f(i5 != 0 ? x24.c(replace, (String) sr2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    jx3Var2.invalidate();
                    kx3Var.setWidth(gl.M((kx3Var.d ? 3 : 0) + 30) + (i4 * 6));
                    kx3Var.setHeight(((kx3Var.d ? 2 : 1) * i4) + gl.M(kx3Var.d ? 11.66f : 15.0f));
                    int M = gl.M((kx3Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((kx3Var.d ? 2 : 1) * i4) + gl.M(kx3Var.d ? 11.66f : 15.0f);
                    g24Var.getLocationOnScreen(iArr);
                    if (kx3Var.d) {
                        i2 = 0;
                    } else {
                        i2 = gl.M((r4 << 2) - (gl.P1() ? 5 : 1)) + (jx3Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < gl.M(5.0f)) {
                        i2 = b00.A(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = gl.q;
                        if (i6 > point.x - gl.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - gl.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = g24Var.getTop() < 0 ? g24Var.getTop() : 0;
                    jx3Var2.setArrowX((gl.M(gl.P1() ? 30.0f : 22.0f) - i7) + ((int) gl.O(0.5f)));
                    kx3Var.setFocusable(true);
                    kx3Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    x24Var.h.requestDisallowInterceptTouchEvent(true);
                    k14Var.h1(true);
                    k14Var.D1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // oz4
    public final void q(int i) {
        x24 x24Var = this.b;
        dr3 dr3Var = x24Var.k2;
        if (Build.VERSION.SDK_INT < 31 || dr3Var == null) {
            return;
        }
        if (svd.a(i, 4)) {
            dr3Var.h(x24Var.n2.e());
        }
        dr3Var.e(x24Var.l2, x24Var.getWidth(), x24Var.getHeight());
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        this.b.R();
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
