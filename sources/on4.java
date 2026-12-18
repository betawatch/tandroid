// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class on4 extends pg3 {
    public final /* synthetic */ wn4 F;

    public on4(wn4 wn4Var) {
        this.F = wn4Var;
    }

    @Override // pg3
    public final void C(co9 co9Var, og3 og3Var) {
        super.C(co9Var, og3Var);
        View view = co9Var.a;
        if (view instanceof un4) {
            un4 un4Var = (un4) view;
            if (un4Var.x) {
                ValueAnimator valueAnimator = un4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    un4Var.a.removeAllUpdateListeners();
                    un4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new nn4(un4Var, (byte) 0));
                ofFloat.addListener(new bk2(un4Var, (byte) 28));
                un4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // pg3, ln9
    public final void f(co9 co9Var) {
        super.f(co9Var);
        View view = co9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof un4) {
            ((un4) view).a();
        }
    }

    @Override // pg3, ln9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new kg4((Object) this, (byte) 6));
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
    @Override // pg3, r3b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(co9 co9Var, mg9 mg9Var, int i, int i2, int i3, int i4) {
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
        View view = co9Var.a;
        if (!(view instanceof un4)) {
            return super.r(co9Var, mg9Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(co9Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        un4 un4Var = (un4) view;
        wn4 wn4Var = un4Var.q0;
        TextPaint textPaint = wn4Var.b;
        TextPaint textPaint2 = wn4Var.c;
        int i15 = un4Var.b.d;
        int i16 = un4Var.M;
        if (i15 != i16) {
            un4Var.L = true;
            un4Var.N = i16;
            un4Var.j0 = un4Var.h0;
            un4Var.k0 = un4Var.i0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z7 = true;
                z8 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(un4Var.b.d);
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
                            spannableStringBuilder.setSpan(new b23((byte) 1), i17, i19, 0);
                            i12 = i13;
                            spannableStringBuilder2.setSpan(new b23((byte) 1), i17, i19, 0);
                        } else {
                            i11 = translationY;
                            i12 = i13;
                            spannableStringBuilder3.setSpan(new b23((byte) 1), i17, i17 + 1, 0);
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
                    int ceil = (int) Math.ceil(j6c.I0.measureText(valueOf));
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    z7 = true;
                    un4Var.P = new StaticLayout(spannableStringBuilder, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    un4Var.Q = new StaticLayout(spannableStringBuilder3, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    un4Var.O = new StaticLayout(spannableStringBuilder2, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z7 = true;
                    z8 = false;
                    int ceil2 = (int) Math.ceil(j6c.I0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    un4Var.P = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    un4Var.O = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(j6c.I0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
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
        int i20 = un4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(cm.M(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + cm.M(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = un4Var.b.c;
        if (i9 != 0) {
            i10 = cm.M((str != null ? 1.0f : wn4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (un4Var.getMeasuredWidth() - i22) / 2;
        float f = un4Var.I;
        if (measuredWidth != f) {
            un4Var.K = i8;
            un4Var.J = f;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = un4Var.R;
        if (charSequence3 == null || un4Var.b.b.equals(charSequence3)) {
            z3 = r4;
            z4 = z2;
        } else {
            if (un4Var.R.length() > un4Var.b.b.length()) {
                charSequence = un4Var.R;
                charSequence2 = un4Var.b.b;
                z6 = i8;
            } else {
                charSequence = un4Var.b.b;
                charSequence2 = un4Var.R;
                z6 = r4;
            }
            int t = cm.t(charSequence, charSequence2);
            if (t >= 0) {
                CharSequence m = m14.m(charSequence, textPaint.getFontMetricsInt(), r4, null, r4);
                CharSequence charSequence4 = charSequence2;
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m);
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(m);
                if (t != 0) {
                    spannableStringBuilder5.setSpan(new b23(i8), r4, t, r4);
                }
                if (charSequence4.length() + t != charSequence.length()) {
                    spannableStringBuilder5.setSpan(new b23(i8), charSequence4.length() + t, charSequence.length(), r4);
                }
                spannableStringBuilder4.setSpan(new b23(i8), t, charSequence4.length() + t, r4);
                boolean z9 = z6;
                int M = cm.M(400.0f);
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                z3 = r4;
                StaticLayout staticLayout = new StaticLayout(spannableStringBuilder4, textPaint, M, alignment3, 1.0f, 0.0f, false);
                un4Var.T = staticLayout;
                if (un4Var.p0) {
                    int i23 = un4Var.b.g ? 26 : z3 ? 1 : 0;
                    ym ymVar = un4Var.S;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[z3 ? 1 : 0] = staticLayout;
                    un4Var.S = cn.update(i23, un4Var, ymVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder5, textPaint, cm.M(400.0f), alignment3, 1.0f, 0.0f, false);
                un4Var.a0 = staticLayout2;
                if (un4Var.p0) {
                    int i24 = un4Var.b.g ? 26 : z3 ? 1 : 0;
                    ym ymVar2 = un4Var.W;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[z3 ? 1 : 0] = staticLayout2;
                    un4Var.W = cn.update(i24, un4Var, ymVar2, layoutArr2);
                }
                un4Var.b0 = i8;
                un4Var.c0 = z9;
                un4Var.e0 = t == 0 ? 0.0f : -un4Var.a0.getPrimaryHorizontal(t);
                un4Var.g0 = un4Var.f0;
                un4Var.V = null;
                cn.release(un4Var, un4Var.U);
            } else {
                z3 = r4;
                CharSequence charSequence5 = un4Var.b.b;
                int M2 = cm.M(400.0f);
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                StaticLayout staticLayout3 = new StaticLayout(charSequence5, textPaint, M2, alignment4, 1.0f, 0.0f, false);
                un4Var.T = staticLayout3;
                if (un4Var.p0) {
                    int i25 = un4Var.b.g ? 26 : z3 ? 1 : 0;
                    ym ymVar3 = un4Var.S;
                    Layout[] layoutArr3 = new Layout[i8];
                    layoutArr3[z3 ? 1 : 0] = staticLayout3;
                    un4Var.S = cn.update(i25, un4Var, ymVar3, layoutArr3);
                }
                StaticLayout staticLayout4 = new StaticLayout(un4Var.R, textPaint, cm.M(400.0f), alignment4, 1.0f, 0.0f, false);
                un4Var.V = staticLayout4;
                if (un4Var.p0) {
                    int i26 = un4Var.b.g ? 26 : z3 ? 1 : 0;
                    ym ymVar4 = un4Var.U;
                    Layout[] layoutArr4 = new Layout[i8];
                    layoutArr4[z3 ? 1 : 0] = staticLayout4;
                    un4Var.U = cn.update(i26, un4Var, ymVar4, layoutArr4);
                }
                un4Var.a0 = null;
                cn.release(un4Var, un4Var.W);
                un4Var.b0 = i8;
                un4Var.e0 = 0.0f;
                un4Var.g0 = un4Var.f0;
            }
            z4 = i8;
        }
        if (i22 == un4Var.l0) {
            z5 = z4;
        }
        un4Var.d0 = i8;
        un4Var.m0 = un4Var.l0;
        z5 = i8;
        if (z5) {
            un4Var.y = 0.0f;
            un4Var.x = i8;
            wn4 wn4Var2 = this.F;
            wn4Var2.J.invalidate();
            wn4Var2.invalidate();
        }
        if (i7 == 0 && i14 == 0 && !z5) {
            v(co9Var);
            return z3;
        }
        boolean z10 = i8;
        this.r.add(new og3(co9Var, i5, i6, i3, i4));
        return z10;
    }

    @Override // r3b
    public final void x(co9 co9Var) {
        co9Var.a.setTranslationX(0.0f);
        View view = co9Var.a;
        if (view instanceof un4) {
            ((un4) view).a();
        }
    }
}
