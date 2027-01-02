// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz3 implements s84, q79, ou9, j15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d24 b;

    public /* synthetic */ qz3(d24 d24Var, byte b) {
        this.a = b;
        this.b = d24Var;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        this.b.R();
    }

    @Override // ou9
    public final void a(int i) {
        int i2;
        s14 s14Var;
        byte b = this.a;
        d24 d24Var = this.b;
        switch (b) {
            case 2:
                ax3 ax3Var = d24Var.m0;
                int i3 = d24Var.g1;
                m14 m14Var = d24Var.r0;
                cu3 cu3Var = d24Var.o0;
                if (i != d24Var.w0 || !m14Var.y.isEmpty()) {
                    d24Var.l0.I0();
                    d24Var.t0.k(i, 0);
                    if (i == d24Var.v0 || i == d24Var.w0) {
                        d24Var.s0.d.setText("");
                        if (i != d24Var.w0 || (i2 = m14Var.M) < 1) {
                            i14 i14Var = d24Var.x1;
                            ax3Var.g1((i14Var == null || !i14Var.P2()) ? 1 : 0, 0);
                        } else {
                            ax3Var.g1(i2, -pm.M(4.0f));
                        }
                        if (i == d24Var.w0) {
                            ArrayList arrayList = rd7.w1(i3).D3;
                            if (!arrayList.isEmpty()) {
                                cu3Var.H((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = rd7.w1(i3).D3;
                        d24Var.n0.H((String) arrayList2.get(i - d24Var.x0));
                        int i4 = i - d24Var.x0;
                        if (i4 > 0) {
                            cu3Var.H((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - d24Var.x0 < arrayList2.size() - 1) {
                            cu3Var.H((String) arrayList2.get((i - d24Var.x0) + 1), true);
                        }
                    }
                    d24Var.C(2);
                    break;
                }
                break;
            default:
                yz3 yz3Var = d24Var.K0;
                ArrayList arrayList3 = d24Var.h1;
                f04 f04Var = d24Var.F0;
                w14 w14Var = d24Var.C0;
                a04 a04Var = d24Var.H0;
                if (!d24Var.W0) {
                    if (i != d24Var.L1) {
                        if (yz3Var != null && (s14Var = yz3Var.r) != null && s14Var.getSelectedCategory() != null) {
                            yz3Var.b(null, false);
                            s14Var.R1(null);
                        }
                        if (i != d24Var.J1) {
                            if (i != d24Var.K1) {
                                if (i != d24Var.M1) {
                                    int i5 = i - d24Var.I1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        d24Var.M0 = false;
                                        a04Var.I0();
                                        d24Var.E(w14Var.E(arrayList3.get(i5)), 0);
                                        d24Var.C(0);
                                        d24Var.m(0);
                                        int i6 = d24Var.K1;
                                        if (i6 <= 0 && (i6 = d24Var.J1) <= 0) {
                                            i6 = d24Var.I1;
                                        }
                                        f04Var.k(i, i6);
                                        d24Var.b2 = false;
                                        d24Var.Y();
                                        break;
                                    }
                                } else {
                                    a04Var.I0();
                                    d24Var.E(w14Var.E("premium"), 0);
                                    d24Var.C(0);
                                    int i7 = d24Var.M1;
                                    f04Var.k(i7, i7 > 0 ? i7 : d24Var.I1);
                                    break;
                                }
                            } else {
                                a04Var.I0();
                                d24Var.E(w14Var.E("fav"), 0);
                                d24Var.C(0);
                                int i8 = d24Var.K1;
                                f04Var.k(i8, i8 > 0 ? i8 : d24Var.I1);
                                break;
                            }
                        } else {
                            a04Var.I0();
                            d24Var.E(w14Var.E("recent"), 0);
                            d24Var.C(0);
                            int i9 = d24Var.J1;
                            f04Var.k(i9, i9 > 0 ? i9 : d24Var.I1);
                            break;
                        }
                    } else {
                        d24Var.x1.R(new ddf(d24Var.getContext(), new l04(d24Var), d24Var.B1, d24Var.C1, d24Var.D1, null, d24Var.d2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // q79
    public final boolean f(int i, View view) {
        String str;
        int i2;
        d24 d24Var = this.b;
        int i3 = d24Var.G1;
        int[] iArr = d24Var.H1;
        w04 w04Var = d24Var.T;
        ux3 ux3Var = d24Var.F1;
        if (view instanceof o14) {
            o14 o14Var = (o14) view;
            if (o14Var.b) {
                View I = w04Var.I(view);
                z89 W = I != null ? w04Var.W(I) : null;
                if (W != null && W.b() <= d24Var.getRecentEmoji().size()) {
                    d24Var.x1.i1();
                }
                w04Var.J1(view);
                return true;
            }
            if (o14Var.getSpan() == null && (str = (String) o14Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !o14Var.b ? (String) lw3.j.get(replace) : null;
                boolean z = ar2.a(replace, null, null) != null;
                if (z || cy3.k.contains(replace)) {
                    d24Var.V1 = o14Var;
                    d24Var.Y1 = d24Var.W1;
                    d24Var.Z1 = d24Var.X1;
                    if (z) {
                        replace = d24.c(replace, str2);
                    } else {
                        int indexOf = ar2.a.indexOf(str2) + 1;
                        tx3 tx3Var = ux3Var.c;
                        int[] iArr2 = tx3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            tx3Var.invalidate();
                        }
                    }
                    ux3Var.getClass();
                    tx3 tx3Var2 = ux3Var.c;
                    int i4 = ux3Var.e;
                    boolean z2 = ar2.a(replace, null, null) != null;
                    ux3Var.d = z2;
                    Drawable[] drawableArr = tx3Var2.b;
                    int[] iArr3 = tx3Var2.n;
                    tx3Var2.f = z2;
                    tx3Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = ar2.a(replace, -1, -1);
                        drawableArr[1] = ar2.a(tx3Var2.e, 0, -2);
                        drawableArr[2] = ar2.a(tx3Var2.e, 1, -2);
                        drawableArr[3] = ar2.a(tx3Var2.e, 2, -2);
                        drawableArr[4] = ar2.a(tx3Var2.e, 3, -2);
                        drawableArr[5] = ar2.a(tx3Var2.e, 4, -2);
                        drawableArr[6] = ar2.a(tx3Var2.e, -2, 0);
                        drawableArr[7] = ar2.a(tx3Var2.e, -2, 1);
                        drawableArr[8] = ar2.a(tx3Var2.e, -2, 2);
                        drawableArr[9] = ar2.a(tx3Var2.e, -2, 3);
                        drawableArr[10] = ar2.a(tx3Var2.e, -2, 4);
                        Pair c = ar2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                tx3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                tx3Var2.invalidate();
                            }
                            tx3Var2.K = iArr3[0] == iArr3[1];
                        }
                        tx3Var2.M = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = lw3.f(i5 != 0 ? d24.c(replace, (String) ar2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    tx3Var2.invalidate();
                    ux3Var.setWidth(pm.M((ux3Var.d ? 3 : 0) + 30) + (i4 * 6));
                    ux3Var.setHeight(((ux3Var.d ? 2 : 1) * i4) + pm.M(ux3Var.d ? 11.66f : 15.0f));
                    int M = pm.M((ux3Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((ux3Var.d ? 2 : 1) * i4) + pm.M(ux3Var.d ? 11.66f : 15.0f);
                    o14Var.getLocationOnScreen(iArr);
                    if (ux3Var.d) {
                        i2 = 0;
                    } else {
                        i2 = pm.M((r4 << 2) - (pm.S1() ? 5 : 1)) + (tx3Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < pm.M(5.0f)) {
                        i2 = op1.h(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = pm.q;
                        if (i6 > point.x - pm.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - pm.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = o14Var.getTop() < 0 ? o14Var.getTop() : 0;
                    tx3Var2.setArrowX((pm.M(pm.S1() ? 30.0f : 22.0f) - i7) + ((int) pm.O(0.5f)));
                    ux3Var.setFocusable(true);
                    ux3Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    d24Var.h.requestDisallowInterceptTouchEvent(true);
                    w04Var.j1(true);
                    w04Var.J1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // j15
    public final void s(int i) {
        d24 d24Var = this.b;
        kr3 kr3Var = d24Var.m2;
        if (Build.VERSION.SDK_INT < 31 || kr3Var == null) {
            return;
        }
        if (h3h.a(i, 4)) {
            kr3Var.h(d24Var.p2.e());
        }
        kr3Var.e(d24Var.n2, d24Var.getWidth(), d24Var.getHeight());
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
