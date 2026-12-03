// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class si4 extends zd3 {
    public final /* synthetic */ aj4 F;

    public si4(aj4 aj4Var) {
        this.F = aj4Var;
    }

    @Override // zd3
    public final void C(pd9 pd9Var, yd3 yd3Var) {
        super.C(pd9Var, yd3Var);
        View view = pd9Var.a;
        if (view instanceof yi4) {
            yi4 yi4Var = (yi4) view;
            if (yi4Var.x) {
                ValueAnimator valueAnimator = yi4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    yi4Var.a.removeAllUpdateListeners();
                    yi4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ri4(yi4Var, (byte) 0));
                ofFloat.addListener(new fi2(yi4Var, (byte) 23));
                yi4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // zd3, xc9
    public final void f(pd9 pd9Var) {
        super.f(pd9Var);
        View view = pd9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof yi4) {
            ((yi4) view).a();
        }
    }

    @Override // zd3, xc9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new yh4((Object) this, (byte) 2));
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
    @Override // zd3, sra
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(pd9 pd9Var, w59 w59Var, int i, int i2, int i3, int i4) {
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
        View view = pd9Var.a;
        if (!(view instanceof yi4)) {
            return super.r(pd9Var, w59Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(pd9Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        yi4 yi4Var = (yi4) view;
        aj4 aj4Var = yi4Var.n0;
        TextPaint textPaint = aj4Var.b;
        TextPaint textPaint2 = aj4Var.c;
        int i15 = yi4Var.b.d;
        int i16 = yi4Var.J;
        if (i15 != i16) {
            yi4Var.I = true;
            yi4Var.K = i16;
            yi4Var.g0 = yi4Var.e0;
            yi4Var.h0 = yi4Var.f0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z4 = true;
                z5 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(yi4Var.b.d);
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
                            spannableStringBuilder.setSpan(new d03((byte) 1), i17, i19, 0);
                            i12 = i13;
                            spannableStringBuilder2.setSpan(new d03((byte) 1), i17, i19, 0);
                        } else {
                            i11 = translationY;
                            i12 = i13;
                            spannableStringBuilder3.setSpan(new d03((byte) 1), i17, i17 + 1, 0);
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
                    int ceil = (int) Math.ceil(wtb.K0.measureText(valueOf));
                    TextPaint textPaint3 = aj4Var.c;
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    yi4Var.M = new StaticLayout(spannableStringBuilder, textPaint3, ceil, alignment, 1.0f, 0.0f, false);
                    yi4Var.N = new StaticLayout(spannableStringBuilder3, textPaint3, ceil, alignment, 1.0f, 0.0f, false);
                    yi4Var.L = new StaticLayout(spannableStringBuilder2, textPaint3, ceil, alignment, 1.0f, 0.0f, false);
                    z4 = true;
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z5 = false;
                    int ceil2 = (int) Math.ceil(wtb.K0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    z4 = true;
                    yi4Var.M = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    yi4Var.L = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(wtb.K0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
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
        int i20 = yi4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(pl.M(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + pl.M(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = yi4Var.b.c;
        if (i9 != 0) {
            i10 = pl.M((str != null ? 1.0f : aj4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (yi4Var.getMeasuredWidth() - i22) / 2;
        float f2 = yi4Var.F;
        if (measuredWidth != f2) {
            yi4Var.H = i8;
            yi4Var.G = f2;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = yi4Var.O;
        if (charSequence3 != null && !yi4Var.b.b.equals(charSequence3)) {
            if (yi4Var.O.length() > yi4Var.b.b.length()) {
                charSequence = yi4Var.O;
                charSequence2 = yi4Var.b.b;
                z3 = i8;
            } else {
                charSequence = yi4Var.b.b;
                charSequence2 = yi4Var.O;
                z3 = r4;
            }
            int t = pl.t(charSequence, charSequence2);
            if (t < 0) {
                CharSequence charSequence4 = yi4Var.b.b;
                int M = pl.M(400.0f);
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                f = 0.0f;
                StaticLayout staticLayout = new StaticLayout(charSequence4, textPaint, M, alignment3, 1.0f, 0.0f, false);
                yi4Var.Q = staticLayout;
                if (yi4Var.m0) {
                    int i23 = yi4Var.b.g ? 26 : r4;
                    lm lmVar = yi4Var.P;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[r4] = staticLayout;
                    yi4Var.P = pm.update(i23, yi4Var, lmVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(yi4Var.O, textPaint, pl.M(400.0f), alignment3, 1.0f, 0.0f, false);
                yi4Var.S = staticLayout2;
                if (yi4Var.m0) {
                    int i24 = yi4Var.b.g ? 26 : r4;
                    lm lmVar2 = yi4Var.R;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[r4] = staticLayout2;
                    yi4Var.R = pm.update(i24, yi4Var, lmVar2, layoutArr2);
                }
                yi4Var.U = null;
                pm.release(yi4Var, yi4Var.T);
                yi4Var.V = i8;
                yi4Var.b0 = 0.0f;
                yi4Var.d0 = yi4Var.c0;
                z2 = i8;
                if (i22 == yi4Var.i0 || yi4Var.getMeasuredWidth() != yi4Var.k0) {
                    yi4Var.a0 = i8;
                    yi4Var.j0 = yi4Var.i0;
                    z2 = i8;
                }
                if (z2) {
                    yi4Var.y = f;
                    yi4Var.x = i8;
                    aj4 aj4Var2 = this.F;
                    aj4Var2.G.invalidate();
                    aj4Var2.invalidate();
                }
                if (i7 != 0 && i14 == 0 && !z2) {
                    v(pd9Var);
                    return r4;
                }
                boolean z6 = i8;
                this.r.add(new yd3(pd9Var, i5, i6, i3, i4));
                return z6;
            }
            TextPaint textPaint4 = aj4Var.b;
            CharSequence m = tx3.m(charSequence, textPaint4.getFontMetricsInt(), r4, null, r4);
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(m);
            if (t != 0) {
                spannableStringBuilder5.setSpan(new d03(i8), r4, t, r4);
            }
            if (charSequence2.length() + t != charSequence.length()) {
                spannableStringBuilder5.setSpan(new d03(i8), charSequence2.length() + t, charSequence.length(), r4);
            }
            spannableStringBuilder4.setSpan(new d03(i8), t, charSequence2.length() + t, r4);
            int M2 = pl.M(400.0f);
            Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
            StaticLayout staticLayout3 = new StaticLayout(spannableStringBuilder4, textPaint4, M2, alignment4, 1.0f, 0.0f, false);
            yi4Var.Q = staticLayout3;
            if (yi4Var.m0) {
                int i25 = yi4Var.b.g ? 26 : r4;
                lm lmVar3 = yi4Var.P;
                Layout[] layoutArr3 = new Layout[i8];
                layoutArr3[r4] = staticLayout3;
                yi4Var.P = pm.update(i25, yi4Var, lmVar3, layoutArr3);
            }
            StaticLayout staticLayout4 = new StaticLayout(spannableStringBuilder5, textPaint4, pl.M(400.0f), alignment4, 1.0f, 0.0f, false);
            yi4Var.U = staticLayout4;
            if (yi4Var.m0) {
                int i26 = yi4Var.b.g ? 26 : r4;
                lm lmVar4 = yi4Var.T;
                Layout[] layoutArr4 = new Layout[i8];
                layoutArr4[r4] = staticLayout4;
                yi4Var.T = pm.update(i26, yi4Var, lmVar4, layoutArr4);
            }
            yi4Var.V = i8;
            yi4Var.W = z3;
            yi4Var.b0 = t == 0 ? 0.0f : -yi4Var.U.getPrimaryHorizontal(t);
            yi4Var.d0 = yi4Var.c0;
            yi4Var.S = null;
            pm.release(yi4Var, yi4Var.R);
            z2 = i8;
        }
        f = 0.0f;
        if (i22 == yi4Var.i0) {
        }
        yi4Var.a0 = i8;
        yi4Var.j0 = yi4Var.i0;
        z2 = i8;
        if (z2) {
        }
        if (i7 != 0) {
        }
        boolean z62 = i8;
        this.r.add(new yd3(pd9Var, i5, i6, i3, i4));
        return z62;
    }

    @Override // sra
    public final void x(pd9 pd9Var) {
        pd9Var.a.setTranslationX(0.0f);
        View view = pd9Var.a;
        if (view instanceof yi4) {
            ((yi4) view).a();
        }
    }
}
