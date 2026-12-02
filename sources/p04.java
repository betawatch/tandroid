// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p04 implements f15, kb9, pz9, y94 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w34 b;

    public /* synthetic */ p04(w34 w34Var, byte b) {
        this.a = b;
        this.b = w34Var;
    }

    @Override // pz9
    public final void a(int i) {
        int i2;
        j34 j34Var;
        byte b = this.a;
        w34 w34Var = this.b;
        switch (b) {
            case 2:
                c34 c34Var = w34Var.j0;
                int i3 = w34Var.d1;
                b34 b34Var = w34Var.o0;
                e34 e34Var = w34Var.l0;
                if (i != w34Var.t0 || !b34Var.y.isEmpty()) {
                    w34Var.i0.G0();
                    w34Var.q0.k(i, 0);
                    if (i == w34Var.s0 || i == w34Var.t0) {
                        w34Var.p0.d.setText("");
                        if (i != w34Var.t0 || (i2 = b34Var.J) < 1) {
                            x24 x24Var = w34Var.u1;
                            c34Var.g1((x24Var == null || !x24Var.A()) ? 1 : 0, 0);
                        } else {
                            c34Var.g1(i2, -gl.M(4.0f));
                        }
                        if (i == w34Var.t0) {
                            ArrayList arrayList = fg7.s1(i3).y3;
                            if (!arrayList.isEmpty()) {
                                e34Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = fg7.s1(i3).y3;
                        w34Var.k0.H((String) arrayList2.get(i - w34Var.u0));
                        int i4 = i - w34Var.u0;
                        if (i4 > 0) {
                            e34Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - w34Var.u0 < arrayList2.size() - 1) {
                            e34Var.a((String) arrayList2.get((i - w34Var.u0) + 1), true);
                        }
                    }
                    w34Var.E(2);
                    break;
                }
                break;
            default:
                i14 i14Var = w34Var.H0;
                ArrayList arrayList3 = w34Var.e1;
                j14 j14Var = w34Var.C0;
                o34 o34Var = w34Var.z0;
                e14 e14Var = w34Var.E0;
                if (!w34Var.T0) {
                    if (i != w34Var.I1) {
                        if (i14Var != null && (j34Var = i14Var.r) != null && j34Var.getSelectedCategory() != null) {
                            i14Var.b(null, false);
                            j34Var.O1(null);
                        }
                        if (i != w34Var.G1) {
                            if (i != w34Var.H1) {
                                if (i != w34Var.J1) {
                                    int i5 = i - w34Var.F1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        w34Var.J0 = false;
                                        e14Var.G0();
                                        w34Var.G(o34Var.E(arrayList3.get(i5)), 0);
                                        w34Var.E(0);
                                        w34Var.m(0);
                                        int i6 = w34Var.H1;
                                        if (i6 <= 0 && (i6 = w34Var.G1) <= 0) {
                                            i6 = w34Var.F1;
                                        }
                                        j14Var.k(i, i6);
                                        w34Var.Y1 = false;
                                        w34Var.Z();
                                        break;
                                    }
                                } else {
                                    e14Var.G0();
                                    w34Var.G(o34Var.E("premium"), 0);
                                    w34Var.E(0);
                                    int i7 = w34Var.J1;
                                    j14Var.k(i7, i7 > 0 ? i7 : w34Var.F1);
                                    break;
                                }
                            } else {
                                e14Var.G0();
                                w34Var.G(o34Var.E("fav"), 0);
                                w34Var.E(0);
                                int i8 = w34Var.H1;
                                j14Var.k(i8, i8 > 0 ? i8 : w34Var.F1);
                                break;
                            }
                        } else {
                            e14Var.G0();
                            w34Var.G(o34Var.E("recent"), 0);
                            w34Var.E(0);
                            int i9 = w34Var.G1;
                            j14Var.k(i9, i9 > 0 ? i9 : w34Var.F1);
                            break;
                        }
                    } else {
                        w34Var.u1.g(new ibc(w34Var.getContext(), new r14(w34Var), w34Var.y1, w34Var.z1, w34Var.A1, null, w34Var.a2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        String str;
        int i2;
        w34 w34Var = this.b;
        int i3 = w34Var.D1;
        int[] iArr = w34Var.E1;
        j24 j24Var = w34Var.Q;
        ky3 ky3Var = w34Var.C1;
        if (view instanceof f34) {
            f34 f34Var = (f34) view;
            if (f34Var.c) {
                View G = j24Var.G(view);
                zc9 U = G != null ? j24Var.U(G) : null;
                if (U != null && U.b() <= w34Var.getRecentEmoji().size()) {
                    w34Var.u1.n();
                }
                j24Var.G1(view);
                return true;
            }
            if (f34Var.getSpan() == null && (str = (String) f34Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !f34Var.c ? (String) yw3.j.get(replace) : null;
                boolean z = ms2.a(replace, null, null) != null;
                if (z || sy3.l.contains(replace)) {
                    w34Var.S1 = f34Var;
                    w34Var.V1 = w34Var.T1;
                    w34Var.W1 = w34Var.U1;
                    if (z) {
                        replace = w34.c(replace, str2);
                    } else {
                        int indexOf = ms2.a.indexOf(str2) + 1;
                        jy3 jy3Var = ky3Var.c;
                        int[] iArr2 = jy3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            jy3Var.invalidate();
                        }
                    }
                    ky3Var.getClass();
                    jy3 jy3Var2 = ky3Var.c;
                    int i4 = ky3Var.e;
                    boolean z2 = ms2.a(replace, null, null) != null;
                    ky3Var.d = z2;
                    Drawable[] drawableArr = jy3Var2.b;
                    int[] iArr3 = jy3Var2.n;
                    jy3Var2.f = z2;
                    jy3Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = ms2.a(replace, -1, -1);
                        drawableArr[1] = ms2.a(jy3Var2.e, 0, -2);
                        drawableArr[2] = ms2.a(jy3Var2.e, 1, -2);
                        drawableArr[3] = ms2.a(jy3Var2.e, 2, -2);
                        drawableArr[4] = ms2.a(jy3Var2.e, 3, -2);
                        drawableArr[5] = ms2.a(jy3Var2.e, 4, -2);
                        drawableArr[6] = ms2.a(jy3Var2.e, -2, 0);
                        drawableArr[7] = ms2.a(jy3Var2.e, -2, 1);
                        drawableArr[8] = ms2.a(jy3Var2.e, -2, 2);
                        drawableArr[9] = ms2.a(jy3Var2.e, -2, 3);
                        drawableArr[10] = ms2.a(jy3Var2.e, -2, 4);
                        Pair c = ms2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                jy3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                jy3Var2.invalidate();
                            }
                            jy3Var2.H = iArr3[0] == iArr3[1];
                        }
                        jy3Var2.J = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = yw3.f(i5 != 0 ? w34.c(replace, (String) ms2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    jy3Var2.invalidate();
                    ky3Var.setWidth(gl.M((ky3Var.d ? 3 : 0) + 30) + (i4 * 6));
                    ky3Var.setHeight(((ky3Var.d ? 2 : 1) * i4) + gl.M(ky3Var.d ? 11.66f : 15.0f));
                    int M = gl.M((ky3Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((ky3Var.d ? 2 : 1) * i4) + gl.M(ky3Var.d ? 11.66f : 15.0f);
                    f34Var.getLocationOnScreen(iArr);
                    if (ky3Var.d) {
                        i2 = 0;
                    } else {
                        i2 = gl.M((r4 << 2) - (gl.P1() ? 5 : 1)) + (jy3Var2.n[0] * i3);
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
                    int top = f34Var.getTop() < 0 ? f34Var.getTop() : 0;
                    jy3Var2.setArrowX((gl.M(gl.P1() ? 30.0f : 22.0f) - i7) + ((int) gl.O(0.5f)));
                    ky3Var.setFocusable(true);
                    ky3Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    w34Var.h.requestDisallowInterceptTouchEvent(true);
                    j24Var.i1(true);
                    j24Var.G1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // f15
    public final void o(int i) {
        w34 w34Var = this.b;
        as3 as3Var = w34Var.k2;
        if (Build.VERSION.SDK_INT < 31 || as3Var == null) {
            return;
        }
        if (bzd.a(i, 4)) {
            as3Var.h(w34Var.n2.e());
        }
        as3Var.e(w34Var.l2, w34Var.getWidth(), w34Var.getHeight());
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        this.b.S();
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
