// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fj4 extends ee3 {
    public final /* synthetic */ nj4 F;

    public fj4(nj4 nj4Var) {
        this.F = nj4Var;
    }

    @Override // ee3
    public final void C(ef9 ef9Var, de3 de3Var) {
        super.C(ef9Var, de3Var);
        View view = ef9Var.a;
        if (view instanceof lj4) {
            lj4 lj4Var = (lj4) view;
            if (lj4Var.x) {
                ValueAnimator valueAnimator = lj4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    lj4Var.a.removeAllUpdateListeners();
                    lj4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ej4(lj4Var, (byte) 0));
                ofFloat.addListener(new ji2(lj4Var, (byte) 27));
                lj4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // ee3, ne9
    public final void f(ef9 ef9Var) {
        super.f(ef9Var);
        View view = ef9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof lj4) {
            ((lj4) view).a();
        }
    }

    @Override // ee3, ne9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new dc4((Object) this, (byte) 6));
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
    @Override // ee3, rta
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(ef9 ef9Var, n79 n79Var, int i, int i2, int i3, int i4) {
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
        View view = ef9Var.a;
        if (!(view instanceof lj4)) {
            return super.r(ef9Var, n79Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(ef9Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        lj4 lj4Var = (lj4) view;
        nj4 nj4Var = lj4Var.n0;
        TextPaint textPaint = nj4Var.b;
        TextPaint textPaint2 = nj4Var.c;
        int i15 = lj4Var.b.d;
        int i16 = lj4Var.J;
        if (i15 != i16) {
            lj4Var.I = true;
            lj4Var.K = i16;
            lj4Var.g0 = lj4Var.e0;
            lj4Var.h0 = lj4Var.f0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z7 = true;
                z8 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(lj4Var.b.d);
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
                            spannableStringBuilder.setSpan(new h03((byte) 1), i17, i19, 0);
                            i12 = i13;
                            spannableStringBuilder2.setSpan(new h03((byte) 1), i17, i19, 0);
                        } else {
                            i11 = translationY;
                            i12 = i13;
                            spannableStringBuilder3.setSpan(new h03((byte) 1), i17, i17 + 1, 0);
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
                    int ceil = (int) Math.ceil(svb.K0.measureText(valueOf));
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    z7 = true;
                    lj4Var.M = new StaticLayout(spannableStringBuilder, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    lj4Var.N = new StaticLayout(spannableStringBuilder3, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    lj4Var.L = new StaticLayout(spannableStringBuilder2, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z7 = true;
                    z8 = false;
                    int ceil2 = (int) Math.ceil(svb.K0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    lj4Var.M = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    lj4Var.L = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(svb.K0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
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
        int i20 = lj4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(ul.M(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + ul.M(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = lj4Var.b.c;
        if (i9 != 0) {
            i10 = ul.M((str != null ? 1.0f : nj4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (lj4Var.getMeasuredWidth() - i22) / 2;
        float f = lj4Var.F;
        if (measuredWidth != f) {
            lj4Var.H = i8;
            lj4Var.G = f;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = lj4Var.O;
        if (charSequence3 == null || lj4Var.b.b.equals(charSequence3)) {
            z3 = r4;
            z4 = z2;
        } else {
            if (lj4Var.O.length() > lj4Var.b.b.length()) {
                charSequence = lj4Var.O;
                charSequence2 = lj4Var.b.b;
                z6 = i8;
            } else {
                charSequence = lj4Var.b.b;
                charSequence2 = lj4Var.O;
                z6 = r4;
            }
            int t = ul.t(charSequence, charSequence2);
            if (t >= 0) {
                CharSequence m = yx3.m(charSequence, textPaint.getFontMetricsInt(), r4, null, r4);
                CharSequence charSequence4 = charSequence2;
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m);
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(m);
                if (t != 0) {
                    spannableStringBuilder5.setSpan(new h03(i8), r4, t, r4);
                }
                if (charSequence4.length() + t != charSequence.length()) {
                    spannableStringBuilder5.setSpan(new h03(i8), charSequence4.length() + t, charSequence.length(), r4);
                }
                spannableStringBuilder4.setSpan(new h03(i8), t, charSequence4.length() + t, r4);
                boolean z9 = z6;
                int M = ul.M(400.0f);
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                z3 = r4;
                StaticLayout staticLayout = new StaticLayout(spannableStringBuilder4, textPaint, M, alignment3, 1.0f, 0.0f, false);
                lj4Var.Q = staticLayout;
                if (lj4Var.m0) {
                    int i23 = lj4Var.b.g ? 26 : z3 ? 1 : 0;
                    qm qmVar = lj4Var.P;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[z3 ? 1 : 0] = staticLayout;
                    lj4Var.P = um.update(i23, lj4Var, qmVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder5, textPaint, ul.M(400.0f), alignment3, 1.0f, 0.0f, false);
                lj4Var.U = staticLayout2;
                if (lj4Var.m0) {
                    int i24 = lj4Var.b.g ? 26 : z3 ? 1 : 0;
                    qm qmVar2 = lj4Var.T;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[z3 ? 1 : 0] = staticLayout2;
                    lj4Var.T = um.update(i24, lj4Var, qmVar2, layoutArr2);
                }
                lj4Var.V = i8;
                lj4Var.W = z9;
                lj4Var.b0 = t == 0 ? 0.0f : -lj4Var.U.getPrimaryHorizontal(t);
                lj4Var.d0 = lj4Var.c0;
                lj4Var.S = null;
                um.release(lj4Var, lj4Var.R);
            } else {
                z3 = r4;
                CharSequence charSequence5 = lj4Var.b.b;
                int M2 = ul.M(400.0f);
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                StaticLayout staticLayout3 = new StaticLayout(charSequence5, textPaint, M2, alignment4, 1.0f, 0.0f, false);
                lj4Var.Q = staticLayout3;
                if (lj4Var.m0) {
                    int i25 = lj4Var.b.g ? 26 : z3 ? 1 : 0;
                    qm qmVar3 = lj4Var.P;
                    Layout[] layoutArr3 = new Layout[i8];
                    layoutArr3[z3 ? 1 : 0] = staticLayout3;
                    lj4Var.P = um.update(i25, lj4Var, qmVar3, layoutArr3);
                }
                StaticLayout staticLayout4 = new StaticLayout(lj4Var.O, textPaint, ul.M(400.0f), alignment4, 1.0f, 0.0f, false);
                lj4Var.S = staticLayout4;
                if (lj4Var.m0) {
                    int i26 = lj4Var.b.g ? 26 : z3 ? 1 : 0;
                    qm qmVar4 = lj4Var.R;
                    Layout[] layoutArr4 = new Layout[i8];
                    layoutArr4[z3 ? 1 : 0] = staticLayout4;
                    lj4Var.R = um.update(i26, lj4Var, qmVar4, layoutArr4);
                }
                lj4Var.U = null;
                um.release(lj4Var, lj4Var.T);
                lj4Var.V = i8;
                lj4Var.b0 = 0.0f;
                lj4Var.d0 = lj4Var.c0;
            }
            z4 = i8;
        }
        if (i22 == lj4Var.i0) {
            z5 = z4;
        }
        lj4Var.a0 = i8;
        lj4Var.j0 = lj4Var.i0;
        z5 = i8;
        if (z5) {
            lj4Var.y = 0.0f;
            lj4Var.x = i8;
            nj4 nj4Var2 = this.F;
            nj4Var2.G.invalidate();
            nj4Var2.invalidate();
        }
        if (i7 == 0 && i14 == 0 && !z5) {
            v(ef9Var);
            return z3;
        }
        boolean z10 = i8;
        this.r.add(new de3(ef9Var, i5, i6, i3, i4));
        return z10;
    }

    @Override // rta
    public final void x(ef9 ef9Var) {
        ef9Var.a.setTranslationX(0.0f);
        View view = ef9Var.a;
        if (view instanceof lj4) {
            ((lj4) view).a();
        }
    }
}
