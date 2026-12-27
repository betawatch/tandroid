// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ko4 extends lh3 {
    public final /* synthetic */ so4 F;

    public ko4(so4 so4Var) {
        this.F = so4Var;
    }

    @Override // lh3
    public final void C(pp9 pp9Var, kh3 kh3Var) {
        super.C(pp9Var, kh3Var);
        View view = pp9Var.a;
        if (view instanceof qo4) {
            qo4 qo4Var = (qo4) view;
            if (qo4Var.x) {
                ValueAnimator valueAnimator = qo4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    qo4Var.a.removeAllUpdateListeners();
                    qo4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new io4(qo4Var, (byte) 0));
                ofFloat.addListener(new jo4(qo4Var, (byte) 0));
                qo4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // lh3, yo9
    public final void f(pp9 pp9Var) {
        super.f(pp9Var);
        View view = pp9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof qo4) {
            ((qo4) view).a();
        }
    }

    @Override // lh3, yo9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new gh4(this, (byte) 7));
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
    @Override // lh3, g5b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(pp9 pp9Var, ai9 ai9Var, int i, int i2, int i3, int i4) {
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
        View view = pp9Var.a;
        if (!(view instanceof qo4)) {
            return super.r(pp9Var, ai9Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(pp9Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        qo4 qo4Var = (qo4) view;
        so4 so4Var = qo4Var.q0;
        TextPaint textPaint = so4Var.b;
        TextPaint textPaint2 = so4Var.c;
        int i15 = qo4Var.b.d;
        int i16 = qo4Var.M;
        if (i15 != i16) {
            qo4Var.L = true;
            qo4Var.N = i16;
            qo4Var.j0 = qo4Var.h0;
            qo4Var.k0 = qo4Var.i0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z7 = true;
                z8 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(qo4Var.b.d);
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
                            spannableStringBuilder.setSpan(new v23((byte) 1), i17, i19, 0);
                            i12 = i13;
                            spannableStringBuilder2.setSpan(new v23((byte) 1), i17, i19, 0);
                        } else {
                            i11 = translationY;
                            i12 = i13;
                            spannableStringBuilder3.setSpan(new v23((byte) 1), i17, i17 + 1, 0);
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
                    int ceil = (int) Math.ceil(ord.I0.measureText(valueOf));
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    z7 = true;
                    qo4Var.P = new StaticLayout(spannableStringBuilder, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    qo4Var.Q = new StaticLayout(spannableStringBuilder3, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    qo4Var.O = new StaticLayout(spannableStringBuilder2, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z7 = true;
                    z8 = false;
                    int ceil2 = (int) Math.ceil(ord.I0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    qo4Var.P = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    qo4Var.O = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(ord.I0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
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
        int i20 = qo4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(an.M(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + an.M(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = qo4Var.b.c;
        if (i9 != 0) {
            i10 = an.M((str != null ? 1.0f : so4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (qo4Var.getMeasuredWidth() - i22) / 2;
        float f = qo4Var.I;
        if (measuredWidth != f) {
            qo4Var.K = i8;
            qo4Var.J = f;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = qo4Var.R;
        if (charSequence3 == null || qo4Var.b.b.equals(charSequence3)) {
            z3 = r4;
            z4 = z2;
        } else {
            if (qo4Var.R.length() > qo4Var.b.b.length()) {
                charSequence = qo4Var.R;
                charSequence2 = qo4Var.b.b;
                z6 = i8;
            } else {
                charSequence = qo4Var.b.b;
                charSequence2 = qo4Var.R;
                z6 = r4;
            }
            int t = an.t(charSequence, charSequence2);
            if (t >= 0) {
                CharSequence m = p24.m(charSequence, textPaint.getFontMetricsInt(), r4, null, r4);
                CharSequence charSequence4 = charSequence2;
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m);
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(m);
                if (t != 0) {
                    spannableStringBuilder5.setSpan(new v23(i8), r4, t, r4);
                }
                if (charSequence4.length() + t != charSequence.length()) {
                    spannableStringBuilder5.setSpan(new v23(i8), charSequence4.length() + t, charSequence.length(), r4);
                }
                spannableStringBuilder4.setSpan(new v23(i8), t, charSequence4.length() + t, r4);
                boolean z9 = z6;
                int M = an.M(400.0f);
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                z3 = r4;
                StaticLayout staticLayout = new StaticLayout(spannableStringBuilder4, textPaint, M, alignment3, 1.0f, 0.0f, false);
                qo4Var.T = staticLayout;
                if (qo4Var.p0) {
                    int i23 = qo4Var.b.g ? 26 : z3 ? 1 : 0;
                    wn wnVar = qo4Var.S;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[z3 ? 1 : 0] = staticLayout;
                    qo4Var.S = ao.update(i23, qo4Var, wnVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder5, textPaint, an.M(400.0f), alignment3, 1.0f, 0.0f, false);
                qo4Var.a0 = staticLayout2;
                if (qo4Var.p0) {
                    int i24 = qo4Var.b.g ? 26 : z3 ? 1 : 0;
                    wn wnVar2 = qo4Var.W;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[z3 ? 1 : 0] = staticLayout2;
                    qo4Var.W = ao.update(i24, qo4Var, wnVar2, layoutArr2);
                }
                qo4Var.b0 = i8;
                qo4Var.c0 = z9;
                qo4Var.e0 = t == 0 ? 0.0f : -qo4Var.a0.getPrimaryHorizontal(t);
                qo4Var.g0 = qo4Var.f0;
                qo4Var.V = null;
                ao.release(qo4Var, qo4Var.U);
            } else {
                z3 = r4;
                CharSequence charSequence5 = qo4Var.b.b;
                int M2 = an.M(400.0f);
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                StaticLayout staticLayout3 = new StaticLayout(charSequence5, textPaint, M2, alignment4, 1.0f, 0.0f, false);
                qo4Var.T = staticLayout3;
                if (qo4Var.p0) {
                    int i25 = qo4Var.b.g ? 26 : z3 ? 1 : 0;
                    wn wnVar3 = qo4Var.S;
                    Layout[] layoutArr3 = new Layout[i8];
                    layoutArr3[z3 ? 1 : 0] = staticLayout3;
                    qo4Var.S = ao.update(i25, qo4Var, wnVar3, layoutArr3);
                }
                StaticLayout staticLayout4 = new StaticLayout(qo4Var.R, textPaint, an.M(400.0f), alignment4, 1.0f, 0.0f, false);
                qo4Var.V = staticLayout4;
                if (qo4Var.p0) {
                    int i26 = qo4Var.b.g ? 26 : z3 ? 1 : 0;
                    wn wnVar4 = qo4Var.U;
                    Layout[] layoutArr4 = new Layout[i8];
                    layoutArr4[z3 ? 1 : 0] = staticLayout4;
                    qo4Var.U = ao.update(i26, qo4Var, wnVar4, layoutArr4);
                }
                qo4Var.a0 = null;
                ao.release(qo4Var, qo4Var.W);
                qo4Var.b0 = i8;
                qo4Var.e0 = 0.0f;
                qo4Var.g0 = qo4Var.f0;
            }
            z4 = i8;
        }
        if (i22 == qo4Var.l0) {
            z5 = z4;
        }
        qo4Var.d0 = i8;
        qo4Var.m0 = qo4Var.l0;
        z5 = i8;
        if (z5) {
            qo4Var.y = 0.0f;
            qo4Var.x = i8;
            so4 so4Var2 = this.F;
            so4Var2.J.invalidate();
            so4Var2.invalidate();
        }
        if (i7 == 0 && i14 == 0 && !z5) {
            v(pp9Var);
            return z3;
        }
        boolean z10 = i8;
        this.r.add(new kh3(pp9Var, i5, i6, i3, i4));
        return z10;
    }

    @Override // g5b
    public final void x(pp9 pp9Var) {
        pp9Var.a.setTranslationX(0.0f);
        View view = pp9Var.a;
        if (view instanceof qo4) {
            ((qo4) view).a();
        }
    }
}
