// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ch4 extends hd3 {
    public final /* synthetic */ kh4 F;

    public ch4(kh4 kh4Var) {
        this.F = kh4Var;
    }

    @Override // hd3
    public final void C(xa9 xa9Var, gd3 gd3Var) {
        super.C(xa9Var, gd3Var);
        View view = xa9Var.a;
        if (view instanceof ih4) {
            ih4 ih4Var = (ih4) view;
            if (ih4Var.x) {
                ValueAnimator valueAnimator = ih4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ih4Var.a.removeAllUpdateListeners();
                    ih4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new bh4(ih4Var, (byte) 0));
                ofFloat.addListener(new wh2(ih4Var, (byte) 23));
                ih4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // hd3, fa9
    public final void f(xa9 xa9Var) {
        super.f(xa9Var);
        View view = xa9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof ih4) {
            ((ih4) view).a();
        }
    }

    @Override // hd3, fa9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new ah4(this, (byte) 0));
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
    @Override // hd3, woa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(xa9 xa9Var, b39 b39Var, int i, int i2, int i3, int i4) {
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
        View view = xa9Var.a;
        if (!(view instanceof ih4)) {
            return super.r(xa9Var, b39Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(xa9Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        ih4 ih4Var = (ih4) view;
        kh4 kh4Var = ih4Var.n0;
        TextPaint textPaint = kh4Var.b;
        TextPaint textPaint2 = kh4Var.c;
        int i15 = ih4Var.b.d;
        int i16 = ih4Var.J;
        if (i15 != i16) {
            ih4Var.I = true;
            ih4Var.K = i16;
            ih4Var.g0 = ih4Var.e0;
            ih4Var.h0 = ih4Var.f0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z7 = true;
                z8 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(ih4Var.b.d);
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
                            spannableStringBuilder.setSpan(new lz2((byte) 1), i17, i19, 0);
                            i12 = i13;
                            spannableStringBuilder2.setSpan(new lz2((byte) 1), i17, i19, 0);
                        } else {
                            i11 = translationY;
                            i12 = i13;
                            spannableStringBuilder3.setSpan(new lz2((byte) 1), i17, i17 + 1, 0);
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
                    int ceil = (int) Math.ceil(brb.K0.measureText(valueOf));
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    z7 = true;
                    ih4Var.M = new StaticLayout(spannableStringBuilder, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    ih4Var.N = new StaticLayout(spannableStringBuilder3, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    ih4Var.L = new StaticLayout(spannableStringBuilder2, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z7 = true;
                    z8 = false;
                    int ceil2 = (int) Math.ceil(brb.K0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    ih4Var.M = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    ih4Var.L = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(brb.K0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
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
        int i20 = ih4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(hm.L(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + hm.L(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = ih4Var.b.c;
        if (i9 != 0) {
            i10 = hm.L((str != null ? 1.0f : kh4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (ih4Var.getMeasuredWidth() - i22) / 2;
        float f = ih4Var.F;
        if (measuredWidth != f) {
            ih4Var.H = i8;
            ih4Var.G = f;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = ih4Var.O;
        if (charSequence3 == null || ih4Var.b.b.equals(charSequence3)) {
            z3 = r4;
            z4 = z2;
        } else {
            if (ih4Var.O.length() > ih4Var.b.b.length()) {
                charSequence = ih4Var.O;
                charSequence2 = ih4Var.b.b;
                z6 = i8;
            } else {
                charSequence = ih4Var.b.b;
                charSequence2 = ih4Var.O;
                z6 = r4;
            }
            int t = hm.t(charSequence, charSequence2);
            if (t >= 0) {
                CharSequence m = uw3.m(charSequence, textPaint.getFontMetricsInt(), r4, null, r4);
                CharSequence charSequence4 = charSequence2;
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m);
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(m);
                if (t != 0) {
                    spannableStringBuilder5.setSpan(new lz2(i8), r4, t, r4);
                }
                if (charSequence4.length() + t != charSequence.length()) {
                    spannableStringBuilder5.setSpan(new lz2(i8), charSequence4.length() + t, charSequence.length(), r4);
                }
                spannableStringBuilder4.setSpan(new lz2(i8), t, charSequence4.length() + t, r4);
                boolean z9 = z6;
                int L = hm.L(400.0f);
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                z3 = r4;
                StaticLayout staticLayout = new StaticLayout(spannableStringBuilder4, textPaint, L, alignment3, 1.0f, 0.0f, false);
                ih4Var.Q = staticLayout;
                if (ih4Var.m0) {
                    int i23 = ih4Var.b.g ? 26 : z3 ? 1 : 0;
                    dn dnVar = ih4Var.P;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[z3 ? 1 : 0] = staticLayout;
                    ih4Var.P = hn.update(i23, ih4Var, dnVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder5, textPaint, hm.L(400.0f), alignment3, 1.0f, 0.0f, false);
                ih4Var.U = staticLayout2;
                if (ih4Var.m0) {
                    int i24 = ih4Var.b.g ? 26 : z3 ? 1 : 0;
                    dn dnVar2 = ih4Var.T;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[z3 ? 1 : 0] = staticLayout2;
                    ih4Var.T = hn.update(i24, ih4Var, dnVar2, layoutArr2);
                }
                ih4Var.V = i8;
                ih4Var.W = z9;
                ih4Var.b0 = t == 0 ? 0.0f : -ih4Var.U.getPrimaryHorizontal(t);
                ih4Var.d0 = ih4Var.c0;
                ih4Var.S = null;
                hn.release(ih4Var, ih4Var.R);
            } else {
                z3 = r4;
                CharSequence charSequence5 = ih4Var.b.b;
                int L2 = hm.L(400.0f);
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                StaticLayout staticLayout3 = new StaticLayout(charSequence5, textPaint, L2, alignment4, 1.0f, 0.0f, false);
                ih4Var.Q = staticLayout3;
                if (ih4Var.m0) {
                    int i25 = ih4Var.b.g ? 26 : z3 ? 1 : 0;
                    dn dnVar3 = ih4Var.P;
                    Layout[] layoutArr3 = new Layout[i8];
                    layoutArr3[z3 ? 1 : 0] = staticLayout3;
                    ih4Var.P = hn.update(i25, ih4Var, dnVar3, layoutArr3);
                }
                StaticLayout staticLayout4 = new StaticLayout(ih4Var.O, textPaint, hm.L(400.0f), alignment4, 1.0f, 0.0f, false);
                ih4Var.S = staticLayout4;
                if (ih4Var.m0) {
                    int i26 = ih4Var.b.g ? 26 : z3 ? 1 : 0;
                    dn dnVar4 = ih4Var.R;
                    Layout[] layoutArr4 = new Layout[i8];
                    layoutArr4[z3 ? 1 : 0] = staticLayout4;
                    ih4Var.R = hn.update(i26, ih4Var, dnVar4, layoutArr4);
                }
                ih4Var.U = null;
                hn.release(ih4Var, ih4Var.T);
                ih4Var.V = i8;
                ih4Var.b0 = 0.0f;
                ih4Var.d0 = ih4Var.c0;
            }
            z4 = i8;
        }
        if (i22 == ih4Var.i0) {
            z5 = z4;
        }
        ih4Var.a0 = i8;
        ih4Var.j0 = ih4Var.i0;
        z5 = i8;
        if (z5) {
            ih4Var.y = 0.0f;
            ih4Var.x = i8;
            kh4 kh4Var2 = this.F;
            kh4Var2.G.invalidate();
            kh4Var2.invalidate();
        }
        if (i7 == 0 && i14 == 0 && !z5) {
            v(xa9Var);
            return z3;
        }
        boolean z10 = i8;
        this.r.add(new gd3(xa9Var, i5, i6, i3, i4));
        return z10;
    }

    @Override // woa
    public final void x(xa9 xa9Var) {
        xa9Var.a.setTranslationX(0.0f);
        View view = xa9Var.a;
        if (view instanceof ih4) {
            ((ih4) view).a();
        }
    }
}
