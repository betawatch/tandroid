// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class p14 implements p25, sd9, x1a, wa4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w44 b;

    public /* synthetic */ p14(w44 w44Var, byte b) {
        this.a = b;
        this.b = w44Var;
    }

    @Override // x1a
    public final void a(int i) {
        int i2;
        j44 j44Var;
        byte b = this.a;
        w44 w44Var = this.b;
        switch (b) {
            case 2:
                c44 c44Var = w44Var.j0;
                int i3 = w44Var.d1;
                b44 b44Var = w44Var.o0;
                e44 e44Var = w44Var.l0;
                if (i != w44Var.t0 || !b44Var.y.isEmpty()) {
                    w44Var.i0.G0();
                    w44Var.q0.k(i, 0);
                    if (i == w44Var.s0 || i == w44Var.t0) {
                        w44Var.p0.d.setText("");
                        if (i != w44Var.t0 || (i2 = b44Var.J) < 1) {
                            x34 x34Var = w44Var.u1;
                            c44Var.g1((x34Var == null || !x34Var.A()) ? 1 : 0, 0);
                        } else {
                            c44Var.g1(i2, -ul.M(4.0f));
                        }
                        if (i == w44Var.t0) {
                            ArrayList arrayList = qh7.s1(i3).A3;
                            if (!arrayList.isEmpty()) {
                                e44Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = qh7.s1(i3).A3;
                        w44Var.k0.H((String) arrayList2.get(i - w44Var.u0));
                        int i4 = i - w44Var.u0;
                        if (i4 > 0) {
                            e44Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - w44Var.u0 < arrayList2.size() - 1) {
                            e44Var.a((String) arrayList2.get((i - w44Var.u0) + 1), true);
                        }
                    }
                    w44Var.D(2);
                    break;
                }
                break;
            default:
                i24 i24Var = w44Var.H0;
                ArrayList arrayList3 = w44Var.e1;
                j24 j24Var = w44Var.C0;
                o44 o44Var = w44Var.z0;
                e24 e24Var = w44Var.E0;
                if (!w44Var.T0) {
                    if (i != w44Var.I1) {
                        if (i24Var != null && (j44Var = i24Var.r) != null && j44Var.getSelectedCategory() != null) {
                            i24Var.b(null, false);
                            j44Var.P1(null);
                        }
                        if (i != w44Var.G1) {
                            if (i != w44Var.H1) {
                                if (i != w44Var.J1) {
                                    int i5 = i - w44Var.F1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        w44Var.J0 = false;
                                        e24Var.G0();
                                        w44Var.F(o44Var.E(arrayList3.get(i5)), 0);
                                        w44Var.D(0);
                                        w44Var.m(0);
                                        int i6 = w44Var.H1;
                                        if (i6 <= 0 && (i6 = w44Var.G1) <= 0) {
                                            i6 = w44Var.F1;
                                        }
                                        j24Var.k(i, i6);
                                        w44Var.Y1 = false;
                                        w44Var.Z();
                                        break;
                                    }
                                } else {
                                    e24Var.G0();
                                    w44Var.F(o44Var.E("premium"), 0);
                                    w44Var.D(0);
                                    int i7 = w44Var.J1;
                                    j24Var.k(i7, i7 > 0 ? i7 : w44Var.F1);
                                    break;
                                }
                            } else {
                                e24Var.G0();
                                w44Var.F(o44Var.E("fav"), 0);
                                w44Var.D(0);
                                int i8 = w44Var.H1;
                                j24Var.k(i8, i8 > 0 ? i8 : w44Var.F1);
                                break;
                            }
                        } else {
                            e24Var.G0();
                            w44Var.F(o44Var.E("recent"), 0);
                            w44Var.D(0);
                            int i9 = w44Var.G1;
                            j24Var.k(i9, i9 > 0 ? i9 : w44Var.F1);
                            break;
                        }
                    } else {
                        w44Var.u1.g(new vdc(w44Var.getContext(), new r24(w44Var), w44Var.y1, w44Var.z1, w44Var.A1, null, w44Var.a2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        String str;
        int i2;
        w44 w44Var = this.b;
        int i3 = w44Var.D1;
        int[] iArr = w44Var.E1;
        j34 j34Var = w44Var.Q;
        kz3 kz3Var = w44Var.C1;
        if (view instanceof f44) {
            f44 f44Var = (f44) view;
            if (f44Var.c) {
                View G = j34Var.G(view);
                ef9 U = G != null ? j34Var.U(G) : null;
                if (U != null && U.b() <= w44Var.getRecentEmoji().size()) {
                    w44Var.u1.n();
                }
                j34Var.H1(view);
                return true;
            }
            if (f44Var.getSpan() == null && (str = (String) f44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !f44Var.c ? (String) yx3.j.get(replace) : null;
                boolean z = jt2.a(replace, null, null) != null;
                if (z || sz3.l.contains(replace)) {
                    w44Var.S1 = f44Var;
                    w44Var.V1 = w44Var.T1;
                    w44Var.W1 = w44Var.U1;
                    if (z) {
                        replace = w44.a(replace, str2);
                    } else {
                        int indexOf = jt2.a.indexOf(str2) + 1;
                        jz3 jz3Var = kz3Var.c;
                        int[] iArr2 = jz3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            jz3Var.invalidate();
                        }
                    }
                    kz3Var.getClass();
                    jz3 jz3Var2 = kz3Var.c;
                    int i4 = kz3Var.e;
                    boolean z2 = jt2.a(replace, null, null) != null;
                    kz3Var.d = z2;
                    Drawable[] drawableArr = jz3Var2.b;
                    int[] iArr3 = jz3Var2.n;
                    jz3Var2.f = z2;
                    jz3Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = jt2.a(replace, -1, -1);
                        drawableArr[1] = jt2.a(jz3Var2.e, 0, -2);
                        drawableArr[2] = jt2.a(jz3Var2.e, 1, -2);
                        drawableArr[3] = jt2.a(jz3Var2.e, 2, -2);
                        drawableArr[4] = jt2.a(jz3Var2.e, 3, -2);
                        drawableArr[5] = jt2.a(jz3Var2.e, 4, -2);
                        drawableArr[6] = jt2.a(jz3Var2.e, -2, 0);
                        drawableArr[7] = jt2.a(jz3Var2.e, -2, 1);
                        drawableArr[8] = jt2.a(jz3Var2.e, -2, 2);
                        drawableArr[9] = jt2.a(jz3Var2.e, -2, 3);
                        drawableArr[10] = jt2.a(jz3Var2.e, -2, 4);
                        Pair c = jt2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                jz3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                jz3Var2.invalidate();
                            }
                            jz3Var2.H = iArr3[0] == iArr3[1];
                        }
                        jz3Var2.J = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = yx3.f(i5 != 0 ? w44.a(replace, (String) jt2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    jz3Var2.invalidate();
                    kz3Var.setWidth(ul.M((kz3Var.d ? 3 : 0) + 30) + (i4 * 6));
                    kz3Var.setHeight(((kz3Var.d ? 2 : 1) * i4) + ul.M(kz3Var.d ? 11.66f : 15.0f));
                    int M = ul.M((kz3Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((kz3Var.d ? 2 : 1) * i4) + ul.M(kz3Var.d ? 11.66f : 15.0f);
                    f44Var.getLocationOnScreen(iArr);
                    if (kz3Var.d) {
                        i2 = 0;
                    } else {
                        i2 = ul.M((r4 << 2) - (ul.Q1() ? 5 : 1)) + (jz3Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < ul.M(5.0f)) {
                        i2 = f10.A(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = ul.q;
                        if (i6 > point.x - ul.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - ul.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = f44Var.getTop() < 0 ? f44Var.getTop() : 0;
                    jz3Var2.setArrowX((ul.M(ul.Q1() ? 30.0f : 22.0f) - i7) + ((int) ul.O(0.5f)));
                    kz3Var.setFocusable(true);
                    kz3Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    w44Var.h.requestDisallowInterceptTouchEvent(true);
                    j34Var.i1(true);
                    j34Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p25
    public final void j(int i) {
        w44 w44Var = this.b;
        at3 at3Var = w44Var.k2;
        if (Build.VERSION.SDK_INT < 31 || at3Var == null) {
            return;
        }
        if (v1e.a(i, 4)) {
            at3Var.h(w44Var.n2.e());
        }
        at3Var.e(w44Var.l2, w44Var.getWidth(), w44Var.getHeight());
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        this.b.S();
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
