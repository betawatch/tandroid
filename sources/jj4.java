// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jj4 extends he3 {
    public final /* synthetic */ rj4 F;

    public jj4(rj4 rj4Var) {
        this.F = rj4Var;
    }

    @Override // he3
    public final void C(zf9 zf9Var, ge3 ge3Var) {
        super.C(zf9Var, ge3Var);
        View view = zf9Var.a;
        if (view instanceof pj4) {
            pj4 pj4Var = (pj4) view;
            if (pj4Var.x) {
                ValueAnimator valueAnimator = pj4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    pj4Var.a.removeAllUpdateListeners();
                    pj4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ij4(pj4Var, (byte) 0));
                ofFloat.addListener(new ni2(pj4Var, (byte) 27));
                pj4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // he3, if9
    public final void f(zf9 zf9Var) {
        super.f(zf9Var);
        View view = zf9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof pj4) {
            ((pj4) view).a();
        }
    }

    @Override // he3, if9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new wc4((Object) this, (byte) 5));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:93:0x033c  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    @Override // he3, iua
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(zf9 zf9Var, k89 k89Var, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        ?? r4;
        boolean z;
        int i9;
        String str;
        int i10;
        boolean z2;
        float f;
        CharSequence charSequence;
        CharSequence charSequence2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i11;
        int i12;
        View view = zf9Var.a;
        if (!(view instanceof pj4)) {
            return super.r(zf9Var, k89Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(zf9Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        pj4 pj4Var = (pj4) view;
        rj4 rj4Var = pj4Var.n0;
        TextPaint textPaint = rj4Var.b;
        TextPaint textPaint2 = rj4Var.c;
        int i15 = pj4Var.b.d;
        int i16 = pj4Var.J;
        if (i15 != i16) {
            pj4Var.I = true;
            pj4Var.K = i16;
            pj4Var.g0 = pj4Var.e0;
            pj4Var.h0 = pj4Var.f0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z4 = true;
                z5 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(pj4Var.b.d);
                if (valueOf.length() == valueOf2.length()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(valueOf);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(valueOf2);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(valueOf2);
                    int i17 = 0;
                    while (i17 < valueOf.length()) {
                        int i18 = translationX;
                        if (valueOf.charAt(i17) == valueOf2.charAt(i17)) {
                            int i19 = i17 + 1;
                            i11 = translationY;
                            spannableStringBuilder.setSpan(new j03((byte) 1), i17, i19, 0);
                            i12 = i13;
                            spannableStringBuilder2.setSpan(new j03((byte) 1), i17, i19, 0);
                        } else {
                            i11 = translationY;
                            i12 = i13;
                            spannableStringBuilder3.setSpan(new j03((byte) 1), i17, i17 + 1, 0);
                        }
                        i17++;
                        i13 = i12;
                        translationY = i11;
                        translationX = i18;
                    }
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z5 = false;
                    int ceil = (int) Math.ceil(jwb.K0.measureText(valueOf));
                    TextPaint textPaint3 = rj4Var.c;
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    pj4Var.M = new StaticLayout(spannableStringBuilder, textPaint3, ceil, alignment, 1.0f, 0.0f, false);
                    pj4Var.N = new StaticLayout(spannableStringBuilder3, textPaint3, ceil, alignment, 1.0f, 0.0f, false);
                    pj4Var.L = new StaticLayout(spannableStringBuilder2, textPaint3, ceil, alignment, 1.0f, 0.0f, false);
                    z4 = true;
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z5 = false;
                    int ceil2 = (int) Math.ceil(jwb.K0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    z4 = true;
                    pj4Var.M = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    pj4Var.L = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(jwb.K0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
                }
            }
            z = z4;
            i8 = z4;
            r4 = z5;
        } else {
            i5 = translationX;
            i6 = translationY;
            i7 = i13;
            i8 = 1;
            r4 = 0;
            z = false;
        }
        int i20 = pj4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(am.M(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + am.M(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = pj4Var.b.c;
        if (i9 != 0) {
            i10 = am.M((str != null ? 1.0f : rj4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (pj4Var.getMeasuredWidth() - i22) / 2;
        float f2 = pj4Var.F;
        if (measuredWidth != f2) {
            pj4Var.H = i8;
            pj4Var.G = f2;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = pj4Var.O;
        if (charSequence3 != null && !pj4Var.b.b.equals(charSequence3)) {
            if (pj4Var.O.length() > pj4Var.b.b.length()) {
                charSequence = pj4Var.O;
                charSequence2 = pj4Var.b.b;
                z3 = i8;
            } else {
                charSequence = pj4Var.b.b;
                charSequence2 = pj4Var.O;
                z3 = r4;
            }
            int t = am.t(charSequence, charSequence2);
            if (t < 0) {
                CharSequence charSequence4 = pj4Var.b.b;
                int M = am.M(400.0f);
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                f = 0.0f;
                StaticLayout staticLayout = new StaticLayout(charSequence4, textPaint, M, alignment3, 1.0f, 0.0f, false);
                pj4Var.Q = staticLayout;
                if (pj4Var.m0) {
                    int i23 = pj4Var.b.g ? 26 : r4;
                    wm wmVar = pj4Var.P;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[r4] = staticLayout;
                    pj4Var.P = an.update(i23, pj4Var, wmVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(pj4Var.O, textPaint, am.M(400.0f), alignment3, 1.0f, 0.0f, false);
                pj4Var.S = staticLayout2;
                if (pj4Var.m0) {
                    int i24 = pj4Var.b.g ? 26 : r4;
                    wm wmVar2 = pj4Var.R;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[r4] = staticLayout2;
                    pj4Var.R = an.update(i24, pj4Var, wmVar2, layoutArr2);
                }
                pj4Var.U = null;
                an.release(pj4Var, pj4Var.T);
                pj4Var.V = i8;
                pj4Var.b0 = 0.0f;
                pj4Var.d0 = pj4Var.c0;
                z2 = i8;
                if (i22 == pj4Var.i0 || pj4Var.getMeasuredWidth() != pj4Var.k0) {
                    pj4Var.a0 = i8;
                    pj4Var.j0 = pj4Var.i0;
                    z2 = i8;
                }
                if (z2) {
                    pj4Var.y = f;
                    pj4Var.x = i8;
                    rj4 rj4Var2 = this.F;
                    rj4Var2.G.invalidate();
                    rj4Var2.invalidate();
                }
                if (i7 != 0 && i14 == 0 && !z2) {
                    v(zf9Var);
                    return r4;
                }
                boolean z6 = i8;
                this.r.add(new ge3(zf9Var, i5, i6, i3, i4));
                return z6;
            }
            TextPaint textPaint4 = rj4Var.b;
            CharSequence m = ay3.m(charSequence, textPaint4.getFontMetricsInt(), r4, null, r4);
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(m);
            if (t != 0) {
                spannableStringBuilder5.setSpan(new j03(i8), r4, t, r4);
            }
            if (charSequence2.length() + t != charSequence.length()) {
                spannableStringBuilder5.setSpan(new j03(i8), charSequence2.length() + t, charSequence.length(), r4);
            }
            spannableStringBuilder4.setSpan(new j03(i8), t, charSequence2.length() + t, r4);
            int M2 = am.M(400.0f);
            Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
            StaticLayout staticLayout3 = new StaticLayout(spannableStringBuilder4, textPaint4, M2, alignment4, 1.0f, 0.0f, false);
            pj4Var.Q = staticLayout3;
            if (pj4Var.m0) {
                int i25 = pj4Var.b.g ? 26 : r4;
                wm wmVar3 = pj4Var.P;
                Layout[] layoutArr3 = new Layout[i8];
                layoutArr3[r4] = staticLayout3;
                pj4Var.P = an.update(i25, pj4Var, wmVar3, layoutArr3);
            }
            StaticLayout staticLayout4 = new StaticLayout(spannableStringBuilder5, textPaint4, am.M(400.0f), alignment4, 1.0f, 0.0f, false);
            pj4Var.U = staticLayout4;
            if (pj4Var.m0) {
                int i26 = pj4Var.b.g ? 26 : r4;
                wm wmVar4 = pj4Var.T;
                Layout[] layoutArr4 = new Layout[i8];
                layoutArr4[r4] = staticLayout4;
                pj4Var.T = an.update(i26, pj4Var, wmVar4, layoutArr4);
            }
            pj4Var.V = i8;
            pj4Var.W = z3;
            pj4Var.b0 = t == 0 ? 0.0f : -pj4Var.U.getPrimaryHorizontal(t);
            pj4Var.d0 = pj4Var.c0;
            pj4Var.S = null;
            an.release(pj4Var, pj4Var.R);
            z2 = i8;
        }
        f = 0.0f;
        if (i22 == pj4Var.i0) {
        }
        pj4Var.a0 = i8;
        pj4Var.j0 = pj4Var.i0;
        z2 = i8;
        if (z2) {
        }
        if (i7 != 0) {
        }
        boolean z62 = i8;
        this.r.add(new ge3(zf9Var, i5, i6, i3, i4));
        return z62;
    }

    @Override // iua
    public final void x(zf9 zf9Var) {
        zf9Var.a.setTranslationX(0.0f);
        View view = zf9Var.a;
        if (view instanceof pj4) {
            ((pj4) view).a();
        }
    }
}
