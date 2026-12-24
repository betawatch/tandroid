// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class to4 extends th3 {
    public final /* synthetic */ bp4 F;

    public to4(bp4 bp4Var) {
        this.F = bp4Var;
    }

    @Override // th3
    public final void C(vp9 vp9Var, sh3 sh3Var) {
        super.C(vp9Var, sh3Var);
        View view = vp9Var.a;
        if (view instanceof zo4) {
            zo4 zo4Var = (zo4) view;
            if (zo4Var.x) {
                ValueAnimator valueAnimator = zo4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    zo4Var.a.removeAllUpdateListeners();
                    zo4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ro4(zo4Var, (byte) 0));
                ofFloat.addListener(new so4(zo4Var, (byte) 0));
                zo4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // th3, ep9
    public final void f(vp9 vp9Var) {
        super.f(vp9Var);
        View view = vp9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof zo4) {
            ((zo4) view).a();
        }
    }

    @Override // th3, ep9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new nh4(this, (byte) 7));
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
    @Override // th3, n5b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(vp9 vp9Var, gi9 gi9Var, int i, int i2, int i3, int i4) {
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
        View view = vp9Var.a;
        if (!(view instanceof zo4)) {
            return super.r(vp9Var, gi9Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(vp9Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        zo4 zo4Var = (zo4) view;
        bp4 bp4Var = zo4Var.q0;
        TextPaint textPaint = bp4Var.b;
        TextPaint textPaint2 = bp4Var.c;
        int i15 = zo4Var.b.d;
        int i16 = zo4Var.M;
        if (i15 != i16) {
            zo4Var.L = true;
            zo4Var.N = i16;
            zo4Var.j0 = zo4Var.h0;
            zo4Var.k0 = zo4Var.i0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z4 = true;
                z5 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(zo4Var.b.d);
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
                            spannableStringBuilder.setSpan(new d33((byte) 1), i17, i19, 0);
                            i12 = i13;
                            spannableStringBuilder2.setSpan(new d33((byte) 1), i17, i19, 0);
                        } else {
                            i11 = translationY;
                            i12 = i13;
                            spannableStringBuilder3.setSpan(new d33((byte) 1), i17, i17 + 1, 0);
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
                    int ceil = (int) Math.ceil(l8c.I0.measureText(valueOf));
                    TextPaint textPaint3 = bp4Var.c;
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    zo4Var.P = new StaticLayout(spannableStringBuilder, textPaint3, ceil, alignment, 1.0f, 0.0f, false);
                    zo4Var.Q = new StaticLayout(spannableStringBuilder3, textPaint3, ceil, alignment, 1.0f, 0.0f, false);
                    zo4Var.O = new StaticLayout(spannableStringBuilder2, textPaint3, ceil, alignment, 1.0f, 0.0f, false);
                    z4 = true;
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z5 = false;
                    int ceil2 = (int) Math.ceil(l8c.I0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    z4 = true;
                    zo4Var.P = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    zo4Var.O = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(l8c.I0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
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
        int i20 = zo4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(cn.M(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + cn.M(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = zo4Var.b.c;
        if (i9 != 0) {
            i10 = cn.M((str != null ? 1.0f : bp4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (zo4Var.getMeasuredWidth() - i22) / 2;
        float f2 = zo4Var.I;
        if (measuredWidth != f2) {
            zo4Var.K = i8;
            zo4Var.J = f2;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = zo4Var.R;
        if (charSequence3 != null && !zo4Var.b.b.equals(charSequence3)) {
            if (zo4Var.R.length() > zo4Var.b.b.length()) {
                charSequence = zo4Var.R;
                charSequence2 = zo4Var.b.b;
                z3 = i8;
            } else {
                charSequence = zo4Var.b.b;
                charSequence2 = zo4Var.R;
                z3 = r4;
            }
            int t = cn.t(charSequence, charSequence2);
            if (t < 0) {
                CharSequence charSequence4 = zo4Var.b.b;
                int M = cn.M(400.0f);
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                f = 0.0f;
                StaticLayout staticLayout = new StaticLayout(charSequence4, textPaint, M, alignment3, 1.0f, 0.0f, false);
                zo4Var.T = staticLayout;
                if (zo4Var.p0) {
                    int i23 = zo4Var.b.g ? 26 : r4;
                    yn ynVar = zo4Var.S;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[r4] = staticLayout;
                    zo4Var.S = co.update(i23, zo4Var, ynVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(zo4Var.R, textPaint, cn.M(400.0f), alignment3, 1.0f, 0.0f, false);
                zo4Var.V = staticLayout2;
                if (zo4Var.p0) {
                    int i24 = zo4Var.b.g ? 26 : r4;
                    yn ynVar2 = zo4Var.U;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[r4] = staticLayout2;
                    zo4Var.U = co.update(i24, zo4Var, ynVar2, layoutArr2);
                }
                zo4Var.a0 = null;
                co.release(zo4Var, zo4Var.W);
                zo4Var.b0 = i8;
                zo4Var.e0 = 0.0f;
                zo4Var.g0 = zo4Var.f0;
                z2 = i8;
                if (i22 == zo4Var.l0 || zo4Var.getMeasuredWidth() != zo4Var.n0) {
                    zo4Var.d0 = i8;
                    zo4Var.m0 = zo4Var.l0;
                    z2 = i8;
                }
                if (z2) {
                    zo4Var.y = f;
                    zo4Var.x = i8;
                    bp4 bp4Var2 = this.F;
                    bp4Var2.J.invalidate();
                    bp4Var2.invalidate();
                }
                if (i7 != 0 && i14 == 0 && !z2) {
                    v(vp9Var);
                    return r4;
                }
                boolean z6 = i8;
                this.r.add(new sh3(vp9Var, i5, i6, i3, i4));
                return z6;
            }
            TextPaint textPaint4 = bp4Var.b;
            CharSequence m = u24.m(charSequence, textPaint4.getFontMetricsInt(), r4, null, r4);
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(m);
            if (t != 0) {
                spannableStringBuilder5.setSpan(new d33(i8), r4, t, r4);
            }
            if (charSequence2.length() + t != charSequence.length()) {
                spannableStringBuilder5.setSpan(new d33(i8), charSequence2.length() + t, charSequence.length(), r4);
            }
            spannableStringBuilder4.setSpan(new d33(i8), t, charSequence2.length() + t, r4);
            int M2 = cn.M(400.0f);
            Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
            StaticLayout staticLayout3 = new StaticLayout(spannableStringBuilder4, textPaint4, M2, alignment4, 1.0f, 0.0f, false);
            zo4Var.T = staticLayout3;
            if (zo4Var.p0) {
                int i25 = zo4Var.b.g ? 26 : r4;
                yn ynVar3 = zo4Var.S;
                Layout[] layoutArr3 = new Layout[i8];
                layoutArr3[r4] = staticLayout3;
                zo4Var.S = co.update(i25, zo4Var, ynVar3, layoutArr3);
            }
            StaticLayout staticLayout4 = new StaticLayout(spannableStringBuilder5, textPaint4, cn.M(400.0f), alignment4, 1.0f, 0.0f, false);
            zo4Var.a0 = staticLayout4;
            if (zo4Var.p0) {
                int i26 = zo4Var.b.g ? 26 : r4;
                yn ynVar4 = zo4Var.W;
                Layout[] layoutArr4 = new Layout[i8];
                layoutArr4[r4] = staticLayout4;
                zo4Var.W = co.update(i26, zo4Var, ynVar4, layoutArr4);
            }
            zo4Var.b0 = i8;
            zo4Var.c0 = z3;
            zo4Var.e0 = t == 0 ? 0.0f : -zo4Var.a0.getPrimaryHorizontal(t);
            zo4Var.g0 = zo4Var.f0;
            zo4Var.V = null;
            co.release(zo4Var, zo4Var.U);
            z2 = i8;
        }
        f = 0.0f;
        if (i22 == zo4Var.l0) {
        }
        zo4Var.d0 = i8;
        zo4Var.m0 = zo4Var.l0;
        z2 = i8;
        if (z2) {
        }
        if (i7 != 0) {
        }
        boolean z62 = i8;
        this.r.add(new sh3(vp9Var, i5, i6, i3, i4));
        return z62;
    }

    @Override // n5b
    public final void x(vp9 vp9Var) {
        vp9Var.a.setTranslationX(0.0f);
        View view = vp9Var.a;
        if (view instanceof zo4) {
            ((zo4) view).a();
        }
    }
}
