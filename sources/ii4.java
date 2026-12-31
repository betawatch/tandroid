// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ii4 extends ad3 {
    public final /* synthetic */ qi4 F;

    public ii4(qi4 qi4Var) {
        this.F = qi4Var;
    }

    @Override // ad3
    public final void C(rc9 rc9Var, zc3 zc3Var) {
        super.C(rc9Var, zc3Var);
        View view = rc9Var.a;
        if (view instanceof oi4) {
            oi4 oi4Var = (oi4) view;
            if (oi4Var.x) {
                ValueAnimator valueAnimator = oi4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    oi4Var.a.removeAllUpdateListeners();
                    oi4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new hi4(oi4Var, (byte) 0));
                ofFloat.addListener(new qg4(oi4Var, (byte) 1));
                oi4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // ad3, ac9
    public final void f(rc9 rc9Var) {
        super.f(rc9Var);
        View view = rc9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof oi4) {
            ((oi4) view).a();
        }
    }

    @Override // ad3, ac9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new nb4(this, (byte) 7));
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
    @Override // ad3, ipa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(rc9 rc9Var, n59 n59Var, int i, int i2, int i3, int i4) {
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
        View view = rc9Var.a;
        if (!(view instanceof oi4)) {
            return super.r(rc9Var, n59Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(rc9Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        oi4 oi4Var = (oi4) view;
        qi4 qi4Var = oi4Var.q0;
        TextPaint textPaint = qi4Var.b;
        TextPaint textPaint2 = qi4Var.c;
        int i15 = oi4Var.b.d;
        int i16 = oi4Var.M;
        if (i15 != i16) {
            oi4Var.L = true;
            oi4Var.N = i16;
            oi4Var.j0 = oi4Var.h0;
            oi4Var.k0 = oi4Var.i0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z7 = true;
                z8 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(oi4Var.b.d);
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
                            spannableStringBuilder.setSpan(new ny2((byte) 1), i17, i19, 0);
                            i12 = i13;
                            spannableStringBuilder2.setSpan(new ny2((byte) 1), i17, i19, 0);
                        } else {
                            i11 = translationY;
                            i12 = i13;
                            spannableStringBuilder3.setSpan(new ny2((byte) 1), i17, i17 + 1, 0);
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
                    int ceil = (int) Math.ceil(ave.I0.measureText(valueOf));
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    z7 = true;
                    oi4Var.P = new StaticLayout(spannableStringBuilder, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    oi4Var.Q = new StaticLayout(spannableStringBuilder3, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    oi4Var.O = new StaticLayout(spannableStringBuilder2, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z7 = true;
                    z8 = false;
                    int ceil2 = (int) Math.ceil(ave.I0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    oi4Var.P = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    oi4Var.O = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(ave.I0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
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
        int i20 = oi4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(pm.M(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + pm.M(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = oi4Var.b.c;
        if (i9 != 0) {
            i10 = pm.M((str != null ? 1.0f : qi4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (oi4Var.getMeasuredWidth() - i22) / 2;
        float f = oi4Var.I;
        if (measuredWidth != f) {
            oi4Var.K = i8;
            oi4Var.J = f;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = oi4Var.R;
        if (charSequence3 == null || oi4Var.b.b.equals(charSequence3)) {
            z3 = r4;
            z4 = z2;
        } else {
            if (oi4Var.R.length() > oi4Var.b.b.length()) {
                charSequence = oi4Var.R;
                charSequence2 = oi4Var.b.b;
                z6 = i8;
            } else {
                charSequence = oi4Var.b.b;
                charSequence2 = oi4Var.R;
                z6 = r4;
            }
            int t = pm.t(charSequence, charSequence2);
            if (t >= 0) {
                CharSequence m = wx3.m(charSequence, textPaint.getFontMetricsInt(), r4, null, r4);
                CharSequence charSequence4 = charSequence2;
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m);
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(m);
                if (t != 0) {
                    spannableStringBuilder5.setSpan(new ny2(i8), r4, t, r4);
                }
                if (charSequence4.length() + t != charSequence.length()) {
                    spannableStringBuilder5.setSpan(new ny2(i8), charSequence4.length() + t, charSequence.length(), r4);
                }
                spannableStringBuilder4.setSpan(new ny2(i8), t, charSequence4.length() + t, r4);
                boolean z9 = z6;
                int M = pm.M(400.0f);
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                z3 = r4;
                StaticLayout staticLayout = new StaticLayout(spannableStringBuilder4, textPaint, M, alignment3, 1.0f, 0.0f, false);
                oi4Var.T = staticLayout;
                if (oi4Var.p0) {
                    int i23 = oi4Var.b.g ? 26 : z3 ? 1 : 0;
                    ln lnVar = oi4Var.S;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[z3 ? 1 : 0] = staticLayout;
                    oi4Var.S = pn.update(i23, oi4Var, lnVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder5, textPaint, pm.M(400.0f), alignment3, 1.0f, 0.0f, false);
                oi4Var.a0 = staticLayout2;
                if (oi4Var.p0) {
                    int i24 = oi4Var.b.g ? 26 : z3 ? 1 : 0;
                    ln lnVar2 = oi4Var.W;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[z3 ? 1 : 0] = staticLayout2;
                    oi4Var.W = pn.update(i24, oi4Var, lnVar2, layoutArr2);
                }
                oi4Var.b0 = i8;
                oi4Var.c0 = z9;
                oi4Var.e0 = t == 0 ? 0.0f : -oi4Var.a0.getPrimaryHorizontal(t);
                oi4Var.g0 = oi4Var.f0;
                oi4Var.V = null;
                pn.release(oi4Var, oi4Var.U);
            } else {
                z3 = r4;
                CharSequence charSequence5 = oi4Var.b.b;
                int M2 = pm.M(400.0f);
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                StaticLayout staticLayout3 = new StaticLayout(charSequence5, textPaint, M2, alignment4, 1.0f, 0.0f, false);
                oi4Var.T = staticLayout3;
                if (oi4Var.p0) {
                    int i25 = oi4Var.b.g ? 26 : z3 ? 1 : 0;
                    ln lnVar3 = oi4Var.S;
                    Layout[] layoutArr3 = new Layout[i8];
                    layoutArr3[z3 ? 1 : 0] = staticLayout3;
                    oi4Var.S = pn.update(i25, oi4Var, lnVar3, layoutArr3);
                }
                StaticLayout staticLayout4 = new StaticLayout(oi4Var.R, textPaint, pm.M(400.0f), alignment4, 1.0f, 0.0f, false);
                oi4Var.V = staticLayout4;
                if (oi4Var.p0) {
                    int i26 = oi4Var.b.g ? 26 : z3 ? 1 : 0;
                    ln lnVar4 = oi4Var.U;
                    Layout[] layoutArr4 = new Layout[i8];
                    layoutArr4[z3 ? 1 : 0] = staticLayout4;
                    oi4Var.U = pn.update(i26, oi4Var, lnVar4, layoutArr4);
                }
                oi4Var.a0 = null;
                pn.release(oi4Var, oi4Var.W);
                oi4Var.b0 = i8;
                oi4Var.e0 = 0.0f;
                oi4Var.g0 = oi4Var.f0;
            }
            z4 = i8;
        }
        if (i22 == oi4Var.l0) {
            z5 = z4;
        }
        oi4Var.d0 = i8;
        oi4Var.m0 = oi4Var.l0;
        z5 = i8;
        if (z5) {
            oi4Var.y = 0.0f;
            oi4Var.x = i8;
            qi4 qi4Var2 = this.F;
            qi4Var2.J.invalidate();
            qi4Var2.invalidate();
        }
        if (i7 == 0 && i14 == 0 && !z5) {
            v(rc9Var);
            return z3;
        }
        boolean z10 = i8;
        this.r.add(new zc3(rc9Var, i5, i6, i3, i4));
        return z10;
    }

    @Override // ipa
    public final void x(rc9 rc9Var) {
        rc9Var.a.setTranslationX(0.0f);
        View view = rc9Var.a;
        if (view instanceof oi4) {
            ((oi4) view).a();
        }
    }
}
