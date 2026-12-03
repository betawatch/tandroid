// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ri4 extends yd3 {
    public final /* synthetic */ zi4 F;

    public ri4(zi4 zi4Var) {
        this.F = zi4Var;
    }

    @Override // yd3
    public final void C(od9 od9Var, xd3 xd3Var) {
        super.C(od9Var, xd3Var);
        View view = od9Var.a;
        if (view instanceof xi4) {
            xi4 xi4Var = (xi4) view;
            if (xi4Var.x) {
                ValueAnimator valueAnimator = xi4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    xi4Var.a.removeAllUpdateListeners();
                    xi4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new qi4(xi4Var, (byte) 0));
                ofFloat.addListener(new ei2(xi4Var, (byte) 23));
                xi4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // yd3, wc9
    public final void f(od9 od9Var) {
        super.f(od9Var);
        View view = od9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof xi4) {
            ((xi4) view).a();
        }
    }

    @Override // yd3, wc9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new xh4((Object) this, (byte) 2));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0326, code lost:
    
        if (r1.getMeasuredWidth() != r1.k0) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    @Override // yd3, rra
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(od9 od9Var, v59 v59Var, int i, int i2, int i3, int i4) {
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
        View view = od9Var.a;
        if (!(view instanceof xi4)) {
            return super.r(od9Var, v59Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(od9Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        xi4 xi4Var = (xi4) view;
        zi4 zi4Var = xi4Var.n0;
        TextPaint textPaint = zi4Var.b;
        TextPaint textPaint2 = zi4Var.c;
        int i15 = xi4Var.b.d;
        int i16 = xi4Var.J;
        if (i15 != i16) {
            xi4Var.I = true;
            xi4Var.K = i16;
            xi4Var.g0 = xi4Var.e0;
            xi4Var.h0 = xi4Var.f0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z7 = true;
                z8 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(xi4Var.b.d);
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
                            spannableStringBuilder.setSpan(new c03((byte) 1), i17, i19, 0);
                            i12 = i13;
                            spannableStringBuilder2.setSpan(new c03((byte) 1), i17, i19, 0);
                        } else {
                            i11 = translationY;
                            i12 = i13;
                            spannableStringBuilder3.setSpan(new c03((byte) 1), i17, i17 + 1, 0);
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
                    int ceil = (int) Math.ceil(wtb.K0.measureText(valueOf));
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    z7 = true;
                    xi4Var.M = new StaticLayout(spannableStringBuilder, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    xi4Var.N = new StaticLayout(spannableStringBuilder3, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    xi4Var.L = new StaticLayout(spannableStringBuilder2, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z7 = true;
                    z8 = false;
                    int ceil2 = (int) Math.ceil(wtb.K0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    xi4Var.M = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    xi4Var.L = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(wtb.K0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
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
        int i20 = xi4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(ol.M(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + ol.M(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = xi4Var.b.c;
        if (i9 != 0) {
            i10 = ol.M((str != null ? 1.0f : zi4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (xi4Var.getMeasuredWidth() - i22) / 2;
        float f = xi4Var.F;
        if (measuredWidth != f) {
            xi4Var.H = i8;
            xi4Var.G = f;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = xi4Var.O;
        if (charSequence3 == null || xi4Var.b.b.equals(charSequence3)) {
            z3 = r4;
            z4 = z2;
        } else {
            if (xi4Var.O.length() > xi4Var.b.b.length()) {
                charSequence = xi4Var.O;
                charSequence2 = xi4Var.b.b;
                z6 = i8;
            } else {
                charSequence = xi4Var.b.b;
                charSequence2 = xi4Var.O;
                z6 = r4;
            }
            int t = ol.t(charSequence, charSequence2);
            if (t >= 0) {
                CharSequence m = sx3.m(charSequence, textPaint.getFontMetricsInt(), r4, null, r4);
                CharSequence charSequence4 = charSequence2;
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m);
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(m);
                if (t != 0) {
                    spannableStringBuilder5.setSpan(new c03(i8), r4, t, r4);
                }
                if (charSequence4.length() + t != charSequence.length()) {
                    spannableStringBuilder5.setSpan(new c03(i8), charSequence4.length() + t, charSequence.length(), r4);
                }
                spannableStringBuilder4.setSpan(new c03(i8), t, charSequence4.length() + t, r4);
                boolean z9 = z6;
                int M = ol.M(400.0f);
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                z3 = r4;
                StaticLayout staticLayout = new StaticLayout(spannableStringBuilder4, textPaint, M, alignment3, 1.0f, 0.0f, false);
                xi4Var.Q = staticLayout;
                if (xi4Var.m0) {
                    int i23 = xi4Var.b.g ? 26 : z3 ? 1 : 0;
                    km kmVar = xi4Var.P;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[z3 ? 1 : 0] = staticLayout;
                    xi4Var.P = om.update(i23, xi4Var, kmVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder5, textPaint, ol.M(400.0f), alignment3, 1.0f, 0.0f, false);
                xi4Var.U = staticLayout2;
                if (xi4Var.m0) {
                    int i24 = xi4Var.b.g ? 26 : z3 ? 1 : 0;
                    km kmVar2 = xi4Var.T;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[z3 ? 1 : 0] = staticLayout2;
                    xi4Var.T = om.update(i24, xi4Var, kmVar2, layoutArr2);
                }
                xi4Var.V = i8;
                xi4Var.W = z9;
                xi4Var.b0 = t == 0 ? 0.0f : -xi4Var.U.getPrimaryHorizontal(t);
                xi4Var.d0 = xi4Var.c0;
                xi4Var.S = null;
                om.release(xi4Var, xi4Var.R);
            } else {
                z3 = r4;
                CharSequence charSequence5 = xi4Var.b.b;
                int M2 = ol.M(400.0f);
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                StaticLayout staticLayout3 = new StaticLayout(charSequence5, textPaint, M2, alignment4, 1.0f, 0.0f, false);
                xi4Var.Q = staticLayout3;
                if (xi4Var.m0) {
                    int i25 = xi4Var.b.g ? 26 : z3 ? 1 : 0;
                    km kmVar3 = xi4Var.P;
                    Layout[] layoutArr3 = new Layout[i8];
                    layoutArr3[z3 ? 1 : 0] = staticLayout3;
                    xi4Var.P = om.update(i25, xi4Var, kmVar3, layoutArr3);
                }
                StaticLayout staticLayout4 = new StaticLayout(xi4Var.O, textPaint, ol.M(400.0f), alignment4, 1.0f, 0.0f, false);
                xi4Var.S = staticLayout4;
                if (xi4Var.m0) {
                    int i26 = xi4Var.b.g ? 26 : z3 ? 1 : 0;
                    km kmVar4 = xi4Var.R;
                    Layout[] layoutArr4 = new Layout[i8];
                    layoutArr4[z3 ? 1 : 0] = staticLayout4;
                    xi4Var.R = om.update(i26, xi4Var, kmVar4, layoutArr4);
                }
                xi4Var.U = null;
                om.release(xi4Var, xi4Var.T);
                xi4Var.V = i8;
                xi4Var.b0 = 0.0f;
                xi4Var.d0 = xi4Var.c0;
            }
            z4 = i8;
        }
        if (i22 == xi4Var.i0) {
            z5 = z4;
        }
        xi4Var.a0 = i8;
        xi4Var.j0 = xi4Var.i0;
        z5 = i8;
        if (z5) {
            xi4Var.y = 0.0f;
            xi4Var.x = i8;
            zi4 zi4Var2 = this.F;
            zi4Var2.G.invalidate();
            zi4Var2.invalidate();
        }
        if (i7 == 0 && i14 == 0 && !z5) {
            v(od9Var);
            return z3;
        }
        boolean z10 = i8;
        this.r.add(new xd3(od9Var, i5, i6, i3, i4));
        return z10;
    }

    @Override // rra
    public final void x(od9 od9Var) {
        od9Var.a.setTranslationX(0.0f);
        View view = od9Var.a;
        if (view instanceof xi4) {
            ((xi4) view).a();
        }
    }
}
