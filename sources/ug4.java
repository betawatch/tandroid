// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ug4 extends ic3 {
    public final /* synthetic */ ch4 F;

    public ug4(ch4 ch4Var) {
        this.F = ch4Var;
    }

    @Override // ic3
    public final void C(na9 na9Var, hc3 hc3Var) {
        super.C(na9Var, hc3Var);
        View view = na9Var.a;
        if (view instanceof ah4) {
            ah4 ah4Var = (ah4) view;
            if (ah4Var.x) {
                ValueAnimator valueAnimator = ah4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ah4Var.a.removeAllUpdateListeners();
                    ah4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new tg4(ah4Var, (byte) 0));
                ofFloat.addListener(new ln2(ah4Var, (byte) 21));
                ah4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // ic3, w99
    public final void f(na9 na9Var) {
        super.f(na9Var);
        View view = na9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof ah4) {
            ((ah4) view).a();
        }
    }

    @Override // ic3, w99
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new dz1(this, (byte) 29));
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
    @Override // ic3, ooa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(na9 na9Var, u29 u29Var, int i, int i2, int i3, int i4) {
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
        View view = na9Var.a;
        if (!(view instanceof ah4)) {
            return super.r(na9Var, u29Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(na9Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        ah4 ah4Var = (ah4) view;
        ch4 ch4Var = ah4Var.n0;
        TextPaint textPaint = ch4Var.b;
        TextPaint textPaint2 = ch4Var.c;
        int i15 = ah4Var.b.d;
        int i16 = ah4Var.J;
        if (i15 != i16) {
            ah4Var.I = true;
            ah4Var.K = i16;
            ah4Var.g0 = ah4Var.e0;
            ah4Var.h0 = ah4Var.f0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z7 = true;
                z8 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(ah4Var.b.d);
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
                            spannableStringBuilder.setSpan(new oy2((byte) 1), i17, i19, 0);
                            i12 = i13;
                            spannableStringBuilder2.setSpan(new oy2((byte) 1), i17, i19, 0);
                        } else {
                            i11 = translationY;
                            i12 = i13;
                            spannableStringBuilder3.setSpan(new oy2((byte) 1), i17, i17 + 1, 0);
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
                    int ceil = (int) Math.ceil(pqb.K0.measureText(valueOf));
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    z7 = true;
                    ah4Var.M = new StaticLayout(spannableStringBuilder, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    ah4Var.N = new StaticLayout(spannableStringBuilder3, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    ah4Var.L = new StaticLayout(spannableStringBuilder2, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z7 = true;
                    z8 = false;
                    int ceil2 = (int) Math.ceil(pqb.K0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    ah4Var.M = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    ah4Var.L = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(pqb.K0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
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
        int i20 = ah4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(gl.M(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + gl.M(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = ah4Var.b.c;
        if (i9 != 0) {
            i10 = gl.M((str != null ? 1.0f : ch4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (ah4Var.getMeasuredWidth() - i22) / 2;
        float f = ah4Var.F;
        if (measuredWidth != f) {
            ah4Var.H = i8;
            ah4Var.G = f;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = ah4Var.O;
        if (charSequence3 == null || ah4Var.b.b.equals(charSequence3)) {
            z3 = r4;
            z4 = z2;
        } else {
            if (ah4Var.O.length() > ah4Var.b.b.length()) {
                charSequence = ah4Var.O;
                charSequence2 = ah4Var.b.b;
                z6 = i8;
            } else {
                charSequence = ah4Var.b.b;
                charSequence2 = ah4Var.O;
                z6 = r4;
            }
            int t = gl.t(charSequence, charSequence2);
            if (t >= 0) {
                CharSequence m = yv3.m(charSequence, textPaint.getFontMetricsInt(), r4, null, r4);
                CharSequence charSequence4 = charSequence2;
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m);
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(m);
                if (t != 0) {
                    spannableStringBuilder5.setSpan(new oy2(i8), r4, t, r4);
                }
                if (charSequence4.length() + t != charSequence.length()) {
                    spannableStringBuilder5.setSpan(new oy2(i8), charSequence4.length() + t, charSequence.length(), r4);
                }
                spannableStringBuilder4.setSpan(new oy2(i8), t, charSequence4.length() + t, r4);
                boolean z9 = z6;
                int M = gl.M(400.0f);
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                z3 = r4;
                StaticLayout staticLayout = new StaticLayout(spannableStringBuilder4, textPaint, M, alignment3, 1.0f, 0.0f, false);
                ah4Var.Q = staticLayout;
                if (ah4Var.m0) {
                    int i23 = ah4Var.b.g ? 26 : z3 ? 1 : 0;
                    cm cmVar = ah4Var.P;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[z3 ? 1 : 0] = staticLayout;
                    ah4Var.P = gm.update(i23, ah4Var, cmVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder5, textPaint, gl.M(400.0f), alignment3, 1.0f, 0.0f, false);
                ah4Var.U = staticLayout2;
                if (ah4Var.m0) {
                    int i24 = ah4Var.b.g ? 26 : z3 ? 1 : 0;
                    cm cmVar2 = ah4Var.T;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[z3 ? 1 : 0] = staticLayout2;
                    ah4Var.T = gm.update(i24, ah4Var, cmVar2, layoutArr2);
                }
                ah4Var.V = i8;
                ah4Var.W = z9;
                ah4Var.b0 = t == 0 ? 0.0f : -ah4Var.U.getPrimaryHorizontal(t);
                ah4Var.d0 = ah4Var.c0;
                ah4Var.S = null;
                gm.release(ah4Var, ah4Var.R);
            } else {
                z3 = r4;
                CharSequence charSequence5 = ah4Var.b.b;
                int M2 = gl.M(400.0f);
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                StaticLayout staticLayout3 = new StaticLayout(charSequence5, textPaint, M2, alignment4, 1.0f, 0.0f, false);
                ah4Var.Q = staticLayout3;
                if (ah4Var.m0) {
                    int i25 = ah4Var.b.g ? 26 : z3 ? 1 : 0;
                    cm cmVar3 = ah4Var.P;
                    Layout[] layoutArr3 = new Layout[i8];
                    layoutArr3[z3 ? 1 : 0] = staticLayout3;
                    ah4Var.P = gm.update(i25, ah4Var, cmVar3, layoutArr3);
                }
                StaticLayout staticLayout4 = new StaticLayout(ah4Var.O, textPaint, gl.M(400.0f), alignment4, 1.0f, 0.0f, false);
                ah4Var.S = staticLayout4;
                if (ah4Var.m0) {
                    int i26 = ah4Var.b.g ? 26 : z3 ? 1 : 0;
                    cm cmVar4 = ah4Var.R;
                    Layout[] layoutArr4 = new Layout[i8];
                    layoutArr4[z3 ? 1 : 0] = staticLayout4;
                    ah4Var.R = gm.update(i26, ah4Var, cmVar4, layoutArr4);
                }
                ah4Var.U = null;
                gm.release(ah4Var, ah4Var.T);
                ah4Var.V = i8;
                ah4Var.b0 = 0.0f;
                ah4Var.d0 = ah4Var.c0;
            }
            z4 = i8;
        }
        if (i22 == ah4Var.i0) {
            z5 = z4;
        }
        ah4Var.a0 = i8;
        ah4Var.j0 = ah4Var.i0;
        z5 = i8;
        if (z5) {
            ah4Var.y = 0.0f;
            ah4Var.x = i8;
            ch4 ch4Var2 = this.F;
            ch4Var2.G.invalidate();
            ch4Var2.invalidate();
        }
        if (i7 == 0 && i14 == 0 && !z5) {
            v(na9Var);
            return z3;
        }
        boolean z10 = i8;
        this.r.add(new hc3(na9Var, i5, i6, i3, i4));
        return z10;
    }

    @Override // ooa
    public final void x(na9 na9Var) {
        na9Var.a.setTranslationX(0.0f);
        View view = na9Var.a;
        if (view instanceof ah4) {
            ((ah4) view).a();
        }
    }
}
