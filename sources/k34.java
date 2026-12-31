// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class k34 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final /* synthetic */ o14 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k34(o14 o14Var, Context context, int i) {
        super(context);
        this.R1 = o14Var;
        this.Q1 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        o14 o14Var;
        View view;
        l86 l86Var;
        ?? r16;
        rb9 rb9Var;
        o14 o14Var2;
        int i2;
        boolean z;
        a34 a34Var;
        o14 o14Var3 = this.R1;
        w34 w34Var = o14Var3.K;
        k34 k34Var = o14Var3.d;
        if (!k34Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (w34Var.x1.y()) {
                i = 2;
            } else {
                rb9 rb9Var2 = w34Var.H0;
                rb9 rb9Var3 = w34Var.T;
                e34 e34Var = w34Var.n0;
                rb9 rb9Var4 = w34Var.l0;
                AnimatorSet animatorSet = w34Var.Q0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    w34Var.Q0 = null;
                }
                boolean z2 = false;
                w34Var.M0 = false;
                w34Var.u0 = false;
                w34Var.g0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        o14Var = w34Var.c0;
                        view = w34Var.M;
                        l86Var = w34Var.U;
                        r16 = z2;
                        rb9Var = rb9Var3;
                    } else if (i4 == 1) {
                        o14Var = w34Var.s0;
                        view = w34Var.t0;
                        l86Var = w34Var.m0;
                        r16 = z2;
                        rb9Var = rb9Var4;
                    } else {
                        o14Var = w34Var.K0;
                        view = w34Var.F0;
                        l86Var = w34Var.I0;
                        r16 = z2;
                        rb9Var = rb9Var2;
                    }
                    if (o14Var == null) {
                        o14Var2 = o14Var3;
                        i2 = i3;
                        z = r16;
                    } else if (o14Var3 == o14Var && (a34Var = w34Var.x1) != null && a34Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        w34Var.Q0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            o14Var2 = o14Var3;
                            float f = i4 == i3 ? 0.0f : -pm.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(rb9Var, (Property<rb9, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = pm.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(o14Var, (Property<o14, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            o14Var2 = o14Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -pm.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -pm.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(rb9Var, (Property<rb9, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = pm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(o14Var, (Property<o14, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        w34Var.Q0.setDuration(220L);
                        w34Var.Q0.setInterpolator(t43.f);
                        w34Var.Q0.addListener(new w5(w34Var, rb9Var, (byte) 22));
                        w34Var.Q0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        o14Var2 = o14Var3;
                        o14Var.setTranslationY(pm.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-pm.M(40.0f));
                        }
                        if (rb9Var == rb9Var2) {
                            int i6 = r16;
                            rb9Var.setPadding(i6, i6, i6, w34Var.s2);
                        } else {
                            int i7 = r16;
                            if (rb9Var == rb9Var3) {
                                rb9Var.setPadding(pm.M(5.0f), i7, pm.M(5.0f), w34Var.s2);
                            } else if (rb9Var == rb9Var4) {
                                rb9Var.setPadding(i7, w34Var.f1, i7, w34Var.s2);
                            }
                        }
                        if (rb9Var == rb9Var4) {
                            boolean z3 = w34Var.r0.y.size() > 0;
                            e34Var.O = z3;
                            if (z3) {
                                e34Var.G("", true);
                                if (rb9Var4.getAdapter() != e34Var) {
                                    rb9Var4.setAdapter(e34Var);
                                }
                            }
                        }
                        z = false;
                        l86Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    o14Var3 = o14Var2;
                }
                i = i3;
                w34Var.K(z2);
            }
            w34Var.x1.h(this.Q1 == 1 ? i : 1);
            k34Var.requestFocus();
            pm.J3(k34Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
