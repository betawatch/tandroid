// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r14 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final /* synthetic */ yz3 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public r14(yz3 yz3Var, Context context, int i) {
        super(context);
        this.R1 = yz3Var;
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
        yz3 yz3Var;
        View view;
        h66 h66Var;
        ?? r16;
        a89 a89Var;
        yz3 yz3Var2;
        int i2;
        boolean z;
        i14 i14Var;
        yz3 yz3Var3 = this.R1;
        d24 d24Var = yz3Var3.K;
        r14 r14Var = yz3Var3.d;
        if (!r14Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (d24Var.x1.J2()) {
                i = 2;
            } else {
                a89 a89Var2 = d24Var.H0;
                a89 a89Var3 = d24Var.T;
                m14 m14Var = d24Var.n0;
                a89 a89Var4 = d24Var.l0;
                AnimatorSet animatorSet = d24Var.Q0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    d24Var.Q0 = null;
                }
                boolean z2 = false;
                d24Var.M0 = false;
                d24Var.u0 = false;
                d24Var.g0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        yz3Var = d24Var.c0;
                        view = d24Var.M;
                        h66Var = d24Var.U;
                        r16 = z2;
                        a89Var = a89Var3;
                    } else if (i4 == 1) {
                        yz3Var = d24Var.s0;
                        view = d24Var.t0;
                        h66Var = d24Var.m0;
                        r16 = z2;
                        a89Var = a89Var4;
                    } else {
                        yz3Var = d24Var.K0;
                        view = d24Var.F0;
                        h66Var = d24Var.I0;
                        r16 = z2;
                        a89Var = a89Var2;
                    }
                    if (yz3Var == null) {
                        yz3Var2 = yz3Var3;
                        i2 = i3;
                        z = r16;
                    } else if (yz3Var3 == yz3Var && (i14Var = d24Var.x1) != null && i14Var.P2()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        d24Var.Q0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            yz3Var2 = yz3Var3;
                            float f = i4 == i3 ? 0.0f : -pm.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a89Var, (Property<a89, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = pm.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(yz3Var, (Property<yz3, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            yz3Var2 = yz3Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -pm.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -pm.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(a89Var, (Property<a89, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = pm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(yz3Var, (Property<yz3, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        d24Var.Q0.setDuration(220L);
                        d24Var.Q0.setInterpolator(q33.f);
                        d24Var.Q0.addListener(new w5(d24Var, a89Var, (byte) 22));
                        d24Var.Q0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        yz3Var2 = yz3Var3;
                        yz3Var.setTranslationY(pm.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-pm.M(40.0f));
                        }
                        if (a89Var == a89Var2) {
                            int i6 = r16;
                            a89Var.setPadding(i6, i6, i6, d24Var.s2);
                        } else {
                            int i7 = r16;
                            if (a89Var == a89Var3) {
                                a89Var.setPadding(pm.M(5.0f), i7, pm.M(5.0f), d24Var.s2);
                            } else if (a89Var == a89Var4) {
                                a89Var.setPadding(i7, d24Var.f1, i7, d24Var.s2);
                            }
                        }
                        if (a89Var == a89Var4) {
                            boolean z3 = d24Var.r0.y.size() > 0;
                            m14Var.O = z3;
                            if (z3) {
                                m14Var.G("", true);
                                if (a89Var4.getAdapter() != m14Var) {
                                    a89Var4.setAdapter(m14Var);
                                }
                            }
                        }
                        z = false;
                        h66Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    yz3Var3 = yz3Var2;
                }
                i = i3;
                d24Var.L(z2);
            }
            d24Var.x1.m0(this.Q1 == 1 ? i : 1);
            r14Var.requestFocus();
            pm.J3(r14Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
