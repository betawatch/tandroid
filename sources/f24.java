// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f24 implements f45, qf9, p3a, nb4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m54 b;

    public /* synthetic */ f24(m54 m54Var, byte b) {
        this.a = b;
        this.b = m54Var;
    }

    @Override // p3a
    public final void a(int i) {
        int i2;
        z44 z44Var;
        byte b = this.a;
        m54 m54Var = this.b;
        switch (b) {
            case 2:
                s44 s44Var = m54Var.j0;
                int i3 = m54Var.d1;
                r44 r44Var = m54Var.o0;
                u44 u44Var = m54Var.l0;
                if (i != m54Var.t0 || !r44Var.y.isEmpty()) {
                    m54Var.i0.H0();
                    m54Var.q0.k(i, 0);
                    if (i == m54Var.s0 || i == m54Var.t0) {
                        m54Var.p0.d.setText("");
                        if (i != m54Var.t0 || (i2 = r44Var.J) < 1) {
                            n44 n44Var = m54Var.u1;
                            s44Var.g1((n44Var == null || !n44Var.A()) ? 1 : 0, 0);
                        } else {
                            s44Var.g1(i2, -bm.M(4.0f));
                        }
                        if (i == m54Var.t0) {
                            ArrayList arrayList = ij7.s1(i3).A3;
                            if (!arrayList.isEmpty()) {
                                u44Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = ij7.s1(i3).A3;
                        m54Var.k0.H((String) arrayList2.get(i - m54Var.u0));
                        int i4 = i - m54Var.u0;
                        if (i4 > 0) {
                            u44Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - m54Var.u0 < arrayList2.size() - 1) {
                            u44Var.a((String) arrayList2.get((i - m54Var.u0) + 1), true);
                        }
                    }
                    m54Var.D(2);
                    break;
                }
                break;
            default:
                y24 y24Var = m54Var.H0;
                ArrayList arrayList3 = m54Var.e1;
                z24 z24Var = m54Var.C0;
                e54 e54Var = m54Var.z0;
                u24 u24Var = m54Var.E0;
                if (!m54Var.T0) {
                    if (i != m54Var.I1) {
                        if (y24Var != null && (z44Var = y24Var.r) != null && z44Var.getSelectedCategory() != null) {
                            y24Var.b(null, false);
                            z44Var.P1(null);
                        }
                        if (i != m54Var.G1) {
                            if (i != m54Var.H1) {
                                if (i != m54Var.J1) {
                                    int i5 = i - m54Var.F1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        m54Var.J0 = false;
                                        u24Var.H0();
                                        m54Var.G(e54Var.E(arrayList3.get(i5)), 0);
                                        m54Var.D(0);
                                        m54Var.m(0);
                                        int i6 = m54Var.H1;
                                        if (i6 <= 0 && (i6 = m54Var.G1) <= 0) {
                                            i6 = m54Var.F1;
                                        }
                                        z24Var.k(i, i6);
                                        m54Var.Y1 = false;
                                        m54Var.Z();
                                        break;
                                    }
                                } else {
                                    u24Var.H0();
                                    m54Var.G(e54Var.E("premium"), 0);
                                    m54Var.D(0);
                                    int i7 = m54Var.J1;
                                    z24Var.k(i7, i7 > 0 ? i7 : m54Var.F1);
                                    break;
                                }
                            } else {
                                u24Var.H0();
                                m54Var.G(e54Var.E("fav"), 0);
                                m54Var.D(0);
                                int i8 = m54Var.H1;
                                z24Var.k(i8, i8 > 0 ? i8 : m54Var.F1);
                                break;
                            }
                        } else {
                            u24Var.H0();
                            m54Var.G(e54Var.E("recent"), 0);
                            m54Var.D(0);
                            int i9 = m54Var.G1;
                            z24Var.k(i9, i9 > 0 ? i9 : m54Var.F1);
                            break;
                        }
                    } else {
                        m54Var.u1.g(new dgc(m54Var.getContext(), new h34(m54Var), m54Var.y1, m54Var.z1, m54Var.A1, null, m54Var.a2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        String str;
        int i2;
        m54 m54Var = this.b;
        int i3 = m54Var.D1;
        int[] iArr = m54Var.E1;
        z34 z34Var = m54Var.Q;
        a04 a04Var = m54Var.C1;
        if (view instanceof v44) {
            v44 v44Var = (v44) view;
            if (v44Var.c) {
                View H = z34Var.H(view);
                bh9 V = H != null ? z34Var.V(H) : null;
                if (V != null && V.b() <= m54Var.getRecentEmoji().size()) {
                    m54Var.u1.n();
                }
                z34Var.H1(view);
                return true;
            }
            if (v44Var.getSpan() == null && (str = (String) v44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !v44Var.c ? (String) oy3.j.get(replace) : null;
                boolean z = zt2.a(replace, null, null) != null;
                if (z || i04.k.contains(replace)) {
                    m54Var.S1 = v44Var;
                    m54Var.V1 = m54Var.T1;
                    m54Var.W1 = m54Var.U1;
                    if (z) {
                        replace = m54.c(replace, str2);
                    } else {
                        int indexOf = zt2.a.indexOf(str2) + 1;
                        zz3 zz3Var = a04Var.c;
                        int[] iArr2 = zz3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            zz3Var.invalidate();
                        }
                    }
                    a04Var.getClass();
                    zz3 zz3Var2 = a04Var.c;
                    int i4 = a04Var.e;
                    boolean z2 = zt2.a(replace, null, null) != null;
                    a04Var.d = z2;
                    Drawable[] drawableArr = zz3Var2.b;
                    int[] iArr3 = zz3Var2.n;
                    zz3Var2.f = z2;
                    zz3Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = zt2.a(replace, -1, -1);
                        drawableArr[1] = zt2.a(zz3Var2.e, 0, -2);
                        drawableArr[2] = zt2.a(zz3Var2.e, 1, -2);
                        drawableArr[3] = zt2.a(zz3Var2.e, 2, -2);
                        drawableArr[4] = zt2.a(zz3Var2.e, 3, -2);
                        drawableArr[5] = zt2.a(zz3Var2.e, 4, -2);
                        drawableArr[6] = zt2.a(zz3Var2.e, -2, 0);
                        drawableArr[7] = zt2.a(zz3Var2.e, -2, 1);
                        drawableArr[8] = zt2.a(zz3Var2.e, -2, 2);
                        drawableArr[9] = zt2.a(zz3Var2.e, -2, 3);
                        drawableArr[10] = zt2.a(zz3Var2.e, -2, 4);
                        Pair c = zt2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                zz3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                zz3Var2.invalidate();
                            }
                            zz3Var2.H = iArr3[0] == iArr3[1];
                        }
                        zz3Var2.J = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = oy3.f(i5 != 0 ? m54.c(replace, (String) zt2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    zz3Var2.invalidate();
                    a04Var.setWidth(bm.M((a04Var.d ? 3 : 0) + 30) + (i4 * 6));
                    a04Var.setHeight(((a04Var.d ? 2 : 1) * i4) + bm.M(a04Var.d ? 11.66f : 15.0f));
                    int M = bm.M((a04Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((a04Var.d ? 2 : 1) * i4) + bm.M(a04Var.d ? 11.66f : 15.0f);
                    v44Var.getLocationOnScreen(iArr);
                    if (a04Var.d) {
                        i2 = 0;
                    } else {
                        i2 = bm.M((r4 << 2) - (bm.R1() ? 5 : 1)) + (zz3Var2.n[0] * i3);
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
                    int top = v44Var.getTop() < 0 ? v44Var.getTop() : 0;
                    zz3Var2.setArrowX((bm.M(bm.R1() ? 30.0f : 22.0f) - i7) + ((int) bm.O(0.5f)));
                    a04Var.setFocusable(true);
                    a04Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    m54Var.h.requestDisallowInterceptTouchEvent(true);
                    z34Var.i1(true);
                    z34Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // f45
    public final void q(int i) {
        m54 m54Var = this.b;
        qt3 qt3Var = m54Var.k2;
        if (Build.VERSION.SDK_INT < 31 || qt3Var == null) {
            return;
        }
        if (z3e.a(i, 4)) {
            qt3Var.h(m54Var.n2.e());
        }
        qt3Var.e(m54Var.l2, m54Var.getWidth(), m54Var.getHeight());
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        this.b.S();
    }

    @Override // nb4
    public final void F(float f, int i) {
    }
}
