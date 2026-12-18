// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u74 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final /* synthetic */ w74 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public u74(w74 w74Var, Context context, int i) {
        super(context);
        this.R1 = w74Var;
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
        w74 w74Var;
        View view;
        ug6 ug6Var;
        ?? r16;
        View view2;
        w74 w74Var2;
        int i2;
        boolean z;
        j74 j74Var;
        w74 w74Var3 = this.R1;
        i84 i84Var = w74Var3.K;
        u74 u74Var = w74Var3.d;
        if (!u74Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (i84Var.x1.z()) {
                i = 2;
            } else {
                View view3 = i84Var.H0;
                View view4 = i84Var.T;
                n74 n74Var = i84Var.n0;
                n54 n54Var = i84Var.l0;
                AnimatorSet animatorSet = i84Var.Q0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    i84Var.Q0 = null;
                }
                boolean z2 = false;
                i84Var.M0 = false;
                i84Var.u0 = false;
                i84Var.g0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        w74Var = i84Var.c0;
                        view = i84Var.M;
                        ug6Var = i84Var.U;
                        r16 = z2;
                        view2 = view4;
                    } else if (i4 == 1) {
                        w74Var = i84Var.s0;
                        view = i84Var.t0;
                        ug6Var = i84Var.m0;
                        r16 = z2;
                        view2 = n54Var;
                    } else {
                        w74Var = i84Var.K0;
                        view = i84Var.F0;
                        ug6Var = i84Var.I0;
                        r16 = z2;
                        view2 = view3;
                    }
                    if (w74Var == null) {
                        w74Var2 = w74Var3;
                        i2 = i3;
                        z = r16;
                    } else if (w74Var3 == w74Var && (j74Var = i84Var.x1) != null && j74Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        i84Var.Q0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            w74Var2 = w74Var3;
                            float f = i4 == i3 ? 0.0f : -cm.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = cm.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(w74Var, (Property<w74, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            w74Var2 = w74Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -cm.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -cm.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = cm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(w74Var, (Property<w74, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        i84Var.Q0.setDuration(220L);
                        i84Var.Q0.setInterpolator(i83.f);
                        i84Var.Q0.addListener(new v5(i84Var, view2, (byte) 22));
                        i84Var.Q0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        w74Var2 = w74Var3;
                        w74Var.setTranslationY(cm.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-cm.M(40.0f));
                        }
                        if (view2 == view3) {
                            int i6 = r16;
                            view2.setPadding(i6, i6, i6, i84Var.s2);
                        } else {
                            int i7 = r16;
                            if (view2 == view4) {
                                view2.setPadding(cm.M(5.0f), i7, cm.M(5.0f), i84Var.s2);
                            } else if (view2 == n54Var) {
                                view2.setPadding(i7, i84Var.f1, i7, i84Var.s2);
                            }
                        }
                        if (view2 == n54Var) {
                            boolean z3 = i84Var.r0.y.size() > 0;
                            n74Var.O = z3;
                            if (z3) {
                                n74Var.G("", true);
                                if (n54Var.getAdapter() != n74Var) {
                                    n54Var.setAdapter(n74Var);
                                }
                            }
                        }
                        z = false;
                        ug6Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    w74Var3 = w74Var2;
                }
                i = i3;
                i84Var.K(z2);
            }
            i84Var.x1.j(this.Q1 == 1 ? i : 1);
            u74Var.requestFocus();
            cm.H3(u74Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
