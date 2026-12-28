// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sk4 extends qe3 {
    public final /* synthetic */ bl4 F;

    public sk4(bl4 bl4Var) {
        this.F = bl4Var;
    }

    @Override // qe3
    public final void C(kg9 kg9Var, pe3 pe3Var) {
        super.C(kg9Var, pe3Var);
        View view = kg9Var.a;
        if (view instanceof yk4) {
            yk4 yk4Var = (yk4) view;
            if (yk4Var.x) {
                ValueAnimator valueAnimator = yk4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    yk4Var.a.removeAllUpdateListeners();
                    yk4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new rk4(yk4Var, (byte) 0));
                ofFloat.addListener(new ti4((Object) yk4Var, (byte) 1));
                yk4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // qe3, tf9
    public final void f(kg9 kg9Var) {
        super.f(kg9Var);
        View view = kg9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof yk4) {
            ((yk4) view).a();
        }
    }

    @Override // qe3, tf9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new nd4((Object) this, (byte) 7));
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
    @Override // qe3, fua
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(kg9 kg9Var, b99 b99Var, int i, int i2, int i3, int i4) {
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
        View view = kg9Var.a;
        if (!(view instanceof yk4)) {
            return super.r(kg9Var, b99Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(kg9Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        yk4 yk4Var = (yk4) view;
        bl4 bl4Var = yk4Var.q0;
        TextPaint textPaint = bl4Var.b;
        TextPaint textPaint2 = bl4Var.c;
        int i15 = yk4Var.b.d;
        int i16 = yk4Var.M;
        if (i15 != i16) {
            yk4Var.L = true;
            yk4Var.N = i16;
            yk4Var.j0 = yk4Var.h0;
            yk4Var.k0 = yk4Var.i0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z4 = true;
                z5 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(yk4Var.b.d);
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
                            spannableStringBuilder.setSpan(new a03((byte) 1), i17, i19, 0);
                            i12 = i13;
                            spannableStringBuilder2.setSpan(new a03((byte) 1), i17, i19, 0);
                        } else {
                            i11 = translationY;
                            i12 = i13;
                            spannableStringBuilder3.setSpan(new a03((byte) 1), i17, i17 + 1, 0);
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
                    int ceil = (int) Math.ceil(aje.I0.measureText(valueOf));
                    TextPaint textPaint3 = bl4Var.c;
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    yk4Var.P = new StaticLayout(spannableStringBuilder, textPaint3, ceil, alignment, 1.0f, 0.0f, false);
                    yk4Var.Q = new StaticLayout(spannableStringBuilder3, textPaint3, ceil, alignment, 1.0f, 0.0f, false);
                    yk4Var.O = new StaticLayout(spannableStringBuilder2, textPaint3, ceil, alignment, 1.0f, 0.0f, false);
                    z4 = true;
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z5 = false;
                    int ceil2 = (int) Math.ceil(aje.I0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    z4 = true;
                    yk4Var.P = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    yk4Var.O = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(aje.I0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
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
        int i20 = yk4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(nm.M(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + nm.M(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = yk4Var.b.c;
        if (i9 != 0) {
            i10 = nm.M((str != null ? 1.0f : bl4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (yk4Var.getMeasuredWidth() - i22) / 2;
        float f2 = yk4Var.I;
        if (measuredWidth != f2) {
            yk4Var.K = i8;
            yk4Var.J = f2;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = yk4Var.R;
        if (charSequence3 != null && !yk4Var.b.b.equals(charSequence3)) {
            if (yk4Var.R.length() > yk4Var.b.b.length()) {
                charSequence = yk4Var.R;
                charSequence2 = yk4Var.b.b;
                z3 = i8;
            } else {
                charSequence = yk4Var.b.b;
                charSequence2 = yk4Var.R;
                z3 = r4;
            }
            int t = nm.t(charSequence, charSequence2);
            if (t < 0) {
                CharSequence charSequence4 = yk4Var.b.b;
                int M = nm.M(400.0f);
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                f = 0.0f;
                StaticLayout staticLayout = new StaticLayout(charSequence4, textPaint, M, alignment3, 1.0f, 0.0f, false);
                yk4Var.T = staticLayout;
                if (yk4Var.p0) {
                    int i23 = yk4Var.b.g ? 26 : r4;
                    jn jnVar = yk4Var.S;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[r4] = staticLayout;
                    yk4Var.S = nn.update(i23, yk4Var, jnVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(yk4Var.R, textPaint, nm.M(400.0f), alignment3, 1.0f, 0.0f, false);
                yk4Var.V = staticLayout2;
                if (yk4Var.p0) {
                    int i24 = yk4Var.b.g ? 26 : r4;
                    jn jnVar2 = yk4Var.U;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[r4] = staticLayout2;
                    yk4Var.U = nn.update(i24, yk4Var, jnVar2, layoutArr2);
                }
                yk4Var.a0 = null;
                nn.release(yk4Var, yk4Var.W);
                yk4Var.b0 = i8;
                yk4Var.e0 = 0.0f;
                yk4Var.g0 = yk4Var.f0;
                z2 = i8;
                if (i22 == yk4Var.l0 || yk4Var.getMeasuredWidth() != yk4Var.n0) {
                    yk4Var.d0 = i8;
                    yk4Var.m0 = yk4Var.l0;
                    z2 = i8;
                }
                if (z2) {
                    yk4Var.y = f;
                    yk4Var.x = i8;
                    bl4 bl4Var2 = this.F;
                    bl4Var2.J.invalidate();
                    bl4Var2.invalidate();
                }
                if (i7 != 0 && i14 == 0 && !z2) {
                    v(kg9Var);
                    return r4;
                }
                boolean z6 = i8;
                this.r.add(new pe3(kg9Var, i5, i6, i3, i4));
                return z6;
            }
            TextPaint textPaint4 = bl4Var.b;
            CharSequence m = nz3.m(charSequence, textPaint4.getFontMetricsInt(), r4, null, r4);
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(m);
            if (t != 0) {
                spannableStringBuilder5.setSpan(new a03(i8), r4, t, r4);
            }
            if (charSequence2.length() + t != charSequence.length()) {
                spannableStringBuilder5.setSpan(new a03(i8), charSequence2.length() + t, charSequence.length(), r4);
            }
            spannableStringBuilder4.setSpan(new a03(i8), t, charSequence2.length() + t, r4);
            int M2 = nm.M(400.0f);
            Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
            StaticLayout staticLayout3 = new StaticLayout(spannableStringBuilder4, textPaint4, M2, alignment4, 1.0f, 0.0f, false);
            yk4Var.T = staticLayout3;
            if (yk4Var.p0) {
                int i25 = yk4Var.b.g ? 26 : r4;
                jn jnVar3 = yk4Var.S;
                Layout[] layoutArr3 = new Layout[i8];
                layoutArr3[r4] = staticLayout3;
                yk4Var.S = nn.update(i25, yk4Var, jnVar3, layoutArr3);
            }
            StaticLayout staticLayout4 = new StaticLayout(spannableStringBuilder5, textPaint4, nm.M(400.0f), alignment4, 1.0f, 0.0f, false);
            yk4Var.a0 = staticLayout4;
            if (yk4Var.p0) {
                int i26 = yk4Var.b.g ? 26 : r4;
                jn jnVar4 = yk4Var.W;
                Layout[] layoutArr4 = new Layout[i8];
                layoutArr4[r4] = staticLayout4;
                yk4Var.W = nn.update(i26, yk4Var, jnVar4, layoutArr4);
            }
            yk4Var.b0 = i8;
            yk4Var.c0 = z3;
            yk4Var.e0 = t == 0 ? 0.0f : -yk4Var.a0.getPrimaryHorizontal(t);
            yk4Var.g0 = yk4Var.f0;
            yk4Var.V = null;
            nn.release(yk4Var, yk4Var.U);
            z2 = i8;
        }
        f = 0.0f;
        if (i22 == yk4Var.l0) {
        }
        yk4Var.d0 = i8;
        yk4Var.m0 = yk4Var.l0;
        z2 = i8;
        if (z2) {
        }
        if (i7 != 0) {
        }
        boolean z62 = i8;
        this.r.add(new pe3(kg9Var, i5, i6, i3, i4));
        return z62;
    }

    @Override // fua
    public final void x(kg9 kg9Var) {
        kg9Var.a.setTranslationX(0.0f);
        View view = kg9Var.a;
        if (view instanceof yk4) {
            ((yk4) view).a();
        }
    }
}
