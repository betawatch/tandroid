// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h24 implements h45, tf9, s3a, pb4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o54 b;

    public /* synthetic */ h24(o54 o54Var, byte b) {
        this.a = b;
        this.b = o54Var;
    }

    @Override // s3a
    public final void a(int i) {
        int i2;
        b54 b54Var;
        byte b = this.a;
        o54 o54Var = this.b;
        switch (b) {
            case 2:
                u44 u44Var = o54Var.j0;
                int i3 = o54Var.d1;
                t44 t44Var = o54Var.o0;
                w44 w44Var = o54Var.l0;
                if (i != o54Var.t0 || !t44Var.y.isEmpty()) {
                    o54Var.i0.H0();
                    o54Var.q0.k(i, 0);
                    if (i == o54Var.s0 || i == o54Var.t0) {
                        o54Var.p0.d.setText("");
                        if (i != o54Var.t0 || (i2 = t44Var.J) < 1) {
                            p44 p44Var = o54Var.u1;
                            u44Var.g1((p44Var == null || !p44Var.A()) ? 1 : 0, 0);
                        } else {
                            u44Var.g1(i2, -bm.M(4.0f));
                        }
                        if (i == o54Var.t0) {
                            ArrayList arrayList = lj7.s1(i3).A3;
                            if (!arrayList.isEmpty()) {
                                w44Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = lj7.s1(i3).A3;
                        o54Var.k0.H((String) arrayList2.get(i - o54Var.u0));
                        int i4 = i - o54Var.u0;
                        if (i4 > 0) {
                            w44Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - o54Var.u0 < arrayList2.size() - 1) {
                            w44Var.a((String) arrayList2.get((i - o54Var.u0) + 1), true);
                        }
                    }
                    o54Var.D(2);
                    break;
                }
                break;
            default:
                a34 a34Var = o54Var.H0;
                ArrayList arrayList3 = o54Var.e1;
                b34 b34Var = o54Var.C0;
                g54 g54Var = o54Var.z0;
                w24 w24Var = o54Var.E0;
                if (!o54Var.T0) {
                    if (i != o54Var.I1) {
                        if (a34Var != null && (b54Var = a34Var.r) != null && b54Var.getSelectedCategory() != null) {
                            a34Var.b(null, false);
                            b54Var.P1(null);
                        }
                        if (i != o54Var.G1) {
                            if (i != o54Var.H1) {
                                if (i != o54Var.J1) {
                                    int i5 = i - o54Var.F1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        o54Var.J0 = false;
                                        w24Var.H0();
                                        o54Var.G(g54Var.E(arrayList3.get(i5)), 0);
                                        o54Var.D(0);
                                        o54Var.m(0);
                                        int i6 = o54Var.H1;
                                        if (i6 <= 0 && (i6 = o54Var.G1) <= 0) {
                                            i6 = o54Var.F1;
                                        }
                                        b34Var.k(i, i6);
                                        o54Var.Y1 = false;
                                        o54Var.Z();
                                        break;
                                    }
                                } else {
                                    w24Var.H0();
                                    o54Var.G(g54Var.E("premium"), 0);
                                    o54Var.D(0);
                                    int i7 = o54Var.J1;
                                    b34Var.k(i7, i7 > 0 ? i7 : o54Var.F1);
                                    break;
                                }
                            } else {
                                w24Var.H0();
                                o54Var.G(g54Var.E("fav"), 0);
                                o54Var.D(0);
                                int i8 = o54Var.H1;
                                b34Var.k(i8, i8 > 0 ? i8 : o54Var.F1);
                                break;
                            }
                        } else {
                            w24Var.H0();
                            o54Var.G(g54Var.E("recent"), 0);
                            o54Var.D(0);
                            int i9 = o54Var.G1;
                            b34Var.k(i9, i9 > 0 ? i9 : o54Var.F1);
                            break;
                        }
                    } else {
                        o54Var.u1.g(new kgc(o54Var.getContext(), new j34(o54Var), o54Var.y1, o54Var.z1, o54Var.A1, null, o54Var.a2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        String str;
        int i2;
        o54 o54Var = this.b;
        int i3 = o54Var.D1;
        int[] iArr = o54Var.E1;
        b44 b44Var = o54Var.Q;
        c04 c04Var = o54Var.C1;
        if (view instanceof x44) {
            x44 x44Var = (x44) view;
            if (x44Var.c) {
                View H = b44Var.H(view);
                eh9 V = H != null ? b44Var.V(H) : null;
                if (V != null && V.b() <= o54Var.getRecentEmoji().size()) {
                    o54Var.u1.n();
                }
                b44Var.H1(view);
                return true;
            }
            if (x44Var.getSpan() == null && (str = (String) x44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !x44Var.c ? (String) qy3.j.get(replace) : null;
                boolean z = zt2.a(replace, null, null) != null;
                if (z || k04.k.contains(replace)) {
                    o54Var.S1 = x44Var;
                    o54Var.V1 = o54Var.T1;
                    o54Var.W1 = o54Var.U1;
                    if (z) {
                        replace = o54.c(replace, str2);
                    } else {
                        int indexOf = zt2.a.indexOf(str2) + 1;
                        b04 b04Var = c04Var.c;
                        int[] iArr2 = b04Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            b04Var.invalidate();
                        }
                    }
                    c04Var.getClass();
                    b04 b04Var2 = c04Var.c;
                    int i4 = c04Var.e;
                    boolean z2 = zt2.a(replace, null, null) != null;
                    c04Var.d = z2;
                    Drawable[] drawableArr = b04Var2.b;
                    int[] iArr3 = b04Var2.n;
                    b04Var2.f = z2;
                    b04Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = zt2.a(replace, -1, -1);
                        drawableArr[1] = zt2.a(b04Var2.e, 0, -2);
                        drawableArr[2] = zt2.a(b04Var2.e, 1, -2);
                        drawableArr[3] = zt2.a(b04Var2.e, 2, -2);
                        drawableArr[4] = zt2.a(b04Var2.e, 3, -2);
                        drawableArr[5] = zt2.a(b04Var2.e, 4, -2);
                        drawableArr[6] = zt2.a(b04Var2.e, -2, 0);
                        drawableArr[7] = zt2.a(b04Var2.e, -2, 1);
                        drawableArr[8] = zt2.a(b04Var2.e, -2, 2);
                        drawableArr[9] = zt2.a(b04Var2.e, -2, 3);
                        drawableArr[10] = zt2.a(b04Var2.e, -2, 4);
                        Pair c = zt2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                b04Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                b04Var2.invalidate();
                            }
                            b04Var2.H = iArr3[0] == iArr3[1];
                        }
                        b04Var2.J = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = qy3.f(i5 != 0 ? o54.c(replace, (String) zt2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    b04Var2.invalidate();
                    c04Var.setWidth(bm.M((c04Var.d ? 3 : 0) + 30) + (i4 * 6));
                    c04Var.setHeight(((c04Var.d ? 2 : 1) * i4) + bm.M(c04Var.d ? 11.66f : 15.0f));
                    int M = bm.M((c04Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((c04Var.d ? 2 : 1) * i4) + bm.M(c04Var.d ? 11.66f : 15.0f);
                    x44Var.getLocationOnScreen(iArr);
                    if (c04Var.d) {
                        i2 = 0;
                    } else {
                        i2 = bm.M((r4 << 2) - (bm.R1() ? 5 : 1)) + (b04Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < bm.M(5.0f)) {
                        i2 = ds1.k(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = bm.q;
                        if (i6 > point.x - bm.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - bm.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = x44Var.getTop() < 0 ? x44Var.getTop() : 0;
                    b04Var2.setArrowX((bm.M(bm.R1() ? 30.0f : 22.0f) - i7) + ((int) bm.O(0.5f)));
                    c04Var.setFocusable(true);
                    c04Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    o54Var.h.requestDisallowInterceptTouchEvent(true);
                    b44Var.i1(true);
                    b44Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // h45
    public final void q(int i) {
        o54 o54Var = this.b;
        st3 st3Var = o54Var.k2;
        if (Build.VERSION.SDK_INT < 31 || st3Var == null) {
            return;
        }
        if (j4e.a(i, 4)) {
            st3Var.h(o54Var.n2.e());
        }
        st3Var.e(o54Var.l2, o54Var.getWidth(), o54Var.getHeight());
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        this.b.S();
    }

    @Override // pb4
    public final void E(float f, int i) {
    }
}
