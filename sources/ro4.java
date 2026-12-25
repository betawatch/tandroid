// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ro4 extends rh3 {
    public final /* synthetic */ ap4 F;

    public ro4(ap4 ap4Var) {
        this.F = ap4Var;
    }

    @Override // rh3
    public final void C(vo9 vo9Var, qh3 qh3Var) {
        super.C(vo9Var, qh3Var);
        View view = vo9Var.a;
        if (view instanceof xo4) {
            xo4 xo4Var = (xo4) view;
            if (xo4Var.x) {
                ValueAnimator valueAnimator = xo4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    xo4Var.a.removeAllUpdateListeners();
                    xo4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new po4(xo4Var, (byte) 0));
                ofFloat.addListener(new qo4((Object) xo4Var, (byte) 0));
                xo4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // rh3, eo9
    public final void f(vo9 vo9Var) {
        super.f(vo9Var);
        View view = vo9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof xo4) {
            ((xo4) view).a();
        }
    }

    @Override // rh3, eo9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new lh4((Object) this, (byte) 7));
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
    @Override // rh3, o4b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(vo9 vo9Var, gh9 gh9Var, int i, int i2, int i3, int i4) {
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
        View view = vo9Var.a;
        if (!(view instanceof xo4)) {
            return super.r(vo9Var, gh9Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(vo9Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        xo4 xo4Var = (xo4) view;
        ap4 ap4Var = xo4Var.q0;
        TextPaint textPaint = ap4Var.b;
        TextPaint textPaint2 = ap4Var.c;
        int i15 = xo4Var.b.d;
        int i16 = xo4Var.M;
        if (i15 != i16) {
            xo4Var.L = true;
            xo4Var.N = i16;
            xo4Var.j0 = xo4Var.h0;
            xo4Var.k0 = xo4Var.i0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z7 = true;
                z8 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(xo4Var.b.d);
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
                            spannableStringBuilder.setSpan(new b33((byte) 1), i17, i19, 0);
                            i12 = i13;
                            spannableStringBuilder2.setSpan(new b33((byte) 1), i17, i19, 0);
                        } else {
                            i11 = translationY;
                            i12 = i13;
                            spannableStringBuilder3.setSpan(new b33((byte) 1), i17, i17 + 1, 0);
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
                    int ceil = (int) Math.ceil(d7c.I0.measureText(valueOf));
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    z7 = true;
                    xo4Var.P = new StaticLayout(spannableStringBuilder, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    xo4Var.Q = new StaticLayout(spannableStringBuilder3, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    xo4Var.O = new StaticLayout(spannableStringBuilder2, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z7 = true;
                    z8 = false;
                    int ceil2 = (int) Math.ceil(d7c.I0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    xo4Var.P = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    xo4Var.O = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(d7c.I0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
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
        int i20 = xo4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(cn.M(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + cn.M(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = xo4Var.b.c;
        if (i9 != 0) {
            i10 = cn.M((str != null ? 1.0f : ap4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (xo4Var.getMeasuredWidth() - i22) / 2;
        float f = xo4Var.I;
        if (measuredWidth != f) {
            xo4Var.K = i8;
            xo4Var.J = f;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = xo4Var.R;
        if (charSequence3 == null || xo4Var.b.b.equals(charSequence3)) {
            z3 = r4;
            z4 = z2;
        } else {
            if (xo4Var.R.length() > xo4Var.b.b.length()) {
                charSequence = xo4Var.R;
                charSequence2 = xo4Var.b.b;
                z6 = i8;
            } else {
                charSequence = xo4Var.b.b;
                charSequence2 = xo4Var.R;
                z6 = r4;
            }
            int t = cn.t(charSequence, charSequence2);
            if (t >= 0) {
                CharSequence m = s24.m(charSequence, textPaint.getFontMetricsInt(), r4, null, r4);
                CharSequence charSequence4 = charSequence2;
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m);
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(m);
                if (t != 0) {
                    spannableStringBuilder5.setSpan(new b33(i8), r4, t, r4);
                }
                if (charSequence4.length() + t != charSequence.length()) {
                    spannableStringBuilder5.setSpan(new b33(i8), charSequence4.length() + t, charSequence.length(), r4);
                }
                spannableStringBuilder4.setSpan(new b33(i8), t, charSequence4.length() + t, r4);
                boolean z9 = z6;
                int M = cn.M(400.0f);
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                z3 = r4;
                StaticLayout staticLayout = new StaticLayout(spannableStringBuilder4, textPaint, M, alignment3, 1.0f, 0.0f, false);
                xo4Var.T = staticLayout;
                if (xo4Var.p0) {
                    int i23 = xo4Var.b.g ? 26 : z3 ? 1 : 0;
                    yn ynVar = xo4Var.S;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[z3 ? 1 : 0] = staticLayout;
                    xo4Var.S = co.update(i23, xo4Var, ynVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder5, textPaint, cn.M(400.0f), alignment3, 1.0f, 0.0f, false);
                xo4Var.a0 = staticLayout2;
                if (xo4Var.p0) {
                    int i24 = xo4Var.b.g ? 26 : z3 ? 1 : 0;
                    yn ynVar2 = xo4Var.W;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[z3 ? 1 : 0] = staticLayout2;
                    xo4Var.W = co.update(i24, xo4Var, ynVar2, layoutArr2);
                }
                xo4Var.b0 = i8;
                xo4Var.c0 = z9;
                xo4Var.e0 = t == 0 ? 0.0f : -xo4Var.a0.getPrimaryHorizontal(t);
                xo4Var.g0 = xo4Var.f0;
                xo4Var.V = null;
                co.release(xo4Var, xo4Var.U);
            } else {
                z3 = r4;
                CharSequence charSequence5 = xo4Var.b.b;
                int M2 = cn.M(400.0f);
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                StaticLayout staticLayout3 = new StaticLayout(charSequence5, textPaint, M2, alignment4, 1.0f, 0.0f, false);
                xo4Var.T = staticLayout3;
                if (xo4Var.p0) {
                    int i25 = xo4Var.b.g ? 26 : z3 ? 1 : 0;
                    yn ynVar3 = xo4Var.S;
                    Layout[] layoutArr3 = new Layout[i8];
                    layoutArr3[z3 ? 1 : 0] = staticLayout3;
                    xo4Var.S = co.update(i25, xo4Var, ynVar3, layoutArr3);
                }
                StaticLayout staticLayout4 = new StaticLayout(xo4Var.R, textPaint, cn.M(400.0f), alignment4, 1.0f, 0.0f, false);
                xo4Var.V = staticLayout4;
                if (xo4Var.p0) {
                    int i26 = xo4Var.b.g ? 26 : z3 ? 1 : 0;
                    yn ynVar4 = xo4Var.U;
                    Layout[] layoutArr4 = new Layout[i8];
                    layoutArr4[z3 ? 1 : 0] = staticLayout4;
                    xo4Var.U = co.update(i26, xo4Var, ynVar4, layoutArr4);
                }
                xo4Var.a0 = null;
                co.release(xo4Var, xo4Var.W);
                xo4Var.b0 = i8;
                xo4Var.e0 = 0.0f;
                xo4Var.g0 = xo4Var.f0;
            }
            z4 = i8;
        }
        if (i22 == xo4Var.l0) {
            z5 = z4;
        }
        xo4Var.d0 = i8;
        xo4Var.m0 = xo4Var.l0;
        z5 = i8;
        if (z5) {
            xo4Var.y = 0.0f;
            xo4Var.x = i8;
            ap4 ap4Var2 = this.F;
            ap4Var2.J.invalidate();
            ap4Var2.invalidate();
        }
        if (i7 == 0 && i14 == 0 && !z5) {
            v(vo9Var);
            return z3;
        }
        boolean z10 = i8;
        this.r.add(new qh3(vo9Var, i5, i6, i3, i4));
        return z10;
    }

    @Override // o4b
    public final void x(vo9 vo9Var) {
        vo9Var.a.setTranslationX(0.0f);
        View view = vo9Var.a;
        if (view instanceof xo4) {
            ((xo4) view).a();
        }
    }
}
