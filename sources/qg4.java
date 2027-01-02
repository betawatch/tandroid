// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qg4 extends wb3 {
    public final /* synthetic */ yg4 F;

    public qg4(yg4 yg4Var) {
        this.F = yg4Var;
    }

    @Override // wb3
    public final void C(z89 z89Var, vb3 vb3Var) {
        super.C(z89Var, vb3Var);
        View view = z89Var.a;
        if (view instanceof wg4) {
            wg4 wg4Var = (wg4) view;
            if (wg4Var.x) {
                ValueAnimator valueAnimator = wg4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    wg4Var.a.removeAllUpdateListeners();
                    wg4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new pg4(wg4Var, (byte) 0));
                ofFloat.addListener(new xe4(wg4Var, (byte) 1));
                wg4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // wb3, i89
    public final void f(z89 z89Var) {
        super.f(z89Var);
        View view = z89Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof wg4) {
            ((wg4) view).a();
        }
    }

    @Override // wb3, i89
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new v94(this, (byte) 7));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0326, code lost:
    
        if (r1.getMeasuredWidth() != r1.n0) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    @Override // wb3, lka
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(z89 z89Var, a29 a29Var, int i, int i2, int i3, int i4) {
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
        boolean z3;
        boolean z4;
        boolean z5;
        CharSequence charSequence;
        CharSequence charSequence2;
        boolean z6;
        boolean z7;
        boolean z8;
        int i11;
        int i12;
        View view = z89Var.a;
        if (!(view instanceof wg4)) {
            return super.r(z89Var, a29Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(z89Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        wg4 wg4Var = (wg4) view;
        yg4 yg4Var = wg4Var.q0;
        TextPaint textPaint = yg4Var.b;
        TextPaint textPaint2 = yg4Var.c;
        int i15 = wg4Var.b.d;
        int i16 = wg4Var.M;
        if (i15 != i16) {
            wg4Var.L = true;
            wg4Var.N = i16;
            wg4Var.j0 = wg4Var.h0;
            wg4Var.k0 = wg4Var.i0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z7 = true;
                z8 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(wg4Var.b.d);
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
                            spannableStringBuilder.setSpan(new nx2((byte) 1), i17, i19, 0);
                            i12 = i13;
                            spannableStringBuilder2.setSpan(new nx2((byte) 1), i17, i19, 0);
                        } else {
                            i11 = translationY;
                            i12 = i13;
                            spannableStringBuilder3.setSpan(new nx2((byte) 1), i17, i17 + 1, 0);
                        }
                        i17++;
                        i13 = i12;
                        translationY = i11;
                        translationX = i18;
                    }
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z8 = false;
                    int ceil = (int) Math.ceil(eve.I0.measureText(valueOf));
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    z7 = true;
                    wg4Var.P = new StaticLayout(spannableStringBuilder, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    wg4Var.Q = new StaticLayout(spannableStringBuilder3, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    wg4Var.O = new StaticLayout(spannableStringBuilder2, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z7 = true;
                    z8 = false;
                    int ceil2 = (int) Math.ceil(eve.I0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    wg4Var.P = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    wg4Var.O = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(eve.I0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
                }
            }
            z = z7;
            i8 = z7;
            r4 = z8;
        } else {
            i5 = translationX;
            i6 = translationY;
            i7 = i13;
            i8 = 1;
            r4 = 0;
            z = false;
        }
        int i20 = wg4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(pm.M(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + pm.M(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = wg4Var.b.c;
        if (i9 != 0) {
            i10 = pm.M((str != null ? 1.0f : yg4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (wg4Var.getMeasuredWidth() - i22) / 2;
        float f = wg4Var.I;
        if (measuredWidth != f) {
            wg4Var.K = i8;
            wg4Var.J = f;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = wg4Var.R;
        if (charSequence3 == null || wg4Var.b.b.equals(charSequence3)) {
            z3 = r4;
            z4 = z2;
        } else {
            if (wg4Var.R.length() > wg4Var.b.b.length()) {
                charSequence = wg4Var.R;
                charSequence2 = wg4Var.b.b;
                z6 = i8;
            } else {
                charSequence = wg4Var.b.b;
                charSequence2 = wg4Var.R;
                z6 = r4;
            }
            int t = pm.t(charSequence, charSequence2);
            if (t >= 0) {
                CharSequence m = lw3.m(charSequence, textPaint.getFontMetricsInt(), r4, null, r4);
                CharSequence charSequence4 = charSequence2;
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m);
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(m);
                if (t != 0) {
                    spannableStringBuilder5.setSpan(new nx2(i8), r4, t, r4);
                }
                if (charSequence4.length() + t != charSequence.length()) {
                    spannableStringBuilder5.setSpan(new nx2(i8), charSequence4.length() + t, charSequence.length(), r4);
                }
                spannableStringBuilder4.setSpan(new nx2(i8), t, charSequence4.length() + t, r4);
                boolean z9 = z6;
                int M = pm.M(400.0f);
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                z3 = r4;
                StaticLayout staticLayout = new StaticLayout(spannableStringBuilder4, textPaint, M, alignment3, 1.0f, 0.0f, false);
                wg4Var.T = staticLayout;
                if (wg4Var.p0) {
                    int i23 = wg4Var.b.g ? 26 : z3 ? 1 : 0;
                    ln lnVar = wg4Var.S;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[z3 ? 1 : 0] = staticLayout;
                    wg4Var.S = pn.update(i23, wg4Var, lnVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder5, textPaint, pm.M(400.0f), alignment3, 1.0f, 0.0f, false);
                wg4Var.a0 = staticLayout2;
                if (wg4Var.p0) {
                    int i24 = wg4Var.b.g ? 26 : z3 ? 1 : 0;
                    ln lnVar2 = wg4Var.W;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[z3 ? 1 : 0] = staticLayout2;
                    wg4Var.W = pn.update(i24, wg4Var, lnVar2, layoutArr2);
                }
                wg4Var.b0 = i8;
                wg4Var.c0 = z9;
                wg4Var.e0 = t == 0 ? 0.0f : -wg4Var.a0.getPrimaryHorizontal(t);
                wg4Var.g0 = wg4Var.f0;
                wg4Var.V = null;
                pn.release(wg4Var, wg4Var.U);
            } else {
                z3 = r4;
                CharSequence charSequence5 = wg4Var.b.b;
                int M2 = pm.M(400.0f);
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                StaticLayout staticLayout3 = new StaticLayout(charSequence5, textPaint, M2, alignment4, 1.0f, 0.0f, false);
                wg4Var.T = staticLayout3;
                if (wg4Var.p0) {
                    int i25 = wg4Var.b.g ? 26 : z3 ? 1 : 0;
                    ln lnVar3 = wg4Var.S;
                    Layout[] layoutArr3 = new Layout[i8];
                    layoutArr3[z3 ? 1 : 0] = staticLayout3;
                    wg4Var.S = pn.update(i25, wg4Var, lnVar3, layoutArr3);
                }
                StaticLayout staticLayout4 = new StaticLayout(wg4Var.R, textPaint, pm.M(400.0f), alignment4, 1.0f, 0.0f, false);
                wg4Var.V = staticLayout4;
                if (wg4Var.p0) {
                    int i26 = wg4Var.b.g ? 26 : z3 ? 1 : 0;
                    ln lnVar4 = wg4Var.U;
                    Layout[] layoutArr4 = new Layout[i8];
                    layoutArr4[z3 ? 1 : 0] = staticLayout4;
                    wg4Var.U = pn.update(i26, wg4Var, lnVar4, layoutArr4);
                }
                wg4Var.a0 = null;
                pn.release(wg4Var, wg4Var.W);
                wg4Var.b0 = i8;
                wg4Var.e0 = 0.0f;
                wg4Var.g0 = wg4Var.f0;
            }
            z4 = i8;
        }
        if (i22 == wg4Var.l0) {
            z5 = z4;
        }
        wg4Var.d0 = i8;
        wg4Var.m0 = wg4Var.l0;
        z5 = i8;
        if (z5) {
            wg4Var.y = 0.0f;
            wg4Var.x = i8;
            yg4 yg4Var2 = this.F;
            yg4Var2.J.invalidate();
            yg4Var2.invalidate();
        }
        if (i7 == 0 && i14 == 0 && !z5) {
            v(z89Var);
            return z3;
        }
        boolean z10 = i8;
        this.r.add(new vb3(z89Var, i5, i6, i3, i4));
        return z10;
    }

    @Override // lka
    public final void x(z89 z89Var) {
        z89Var.a.setTranslationX(0.0f);
        View view = z89Var.a;
        if (view instanceof wg4) {
            ((wg4) view).a();
        }
    }
}
