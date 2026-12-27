// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u84 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final /* synthetic */ w84 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public u84(w84 w84Var, Context context, int i) {
        super(context);
        this.R1 = w84Var;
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
        w84 w84Var;
        View view;
        vh6 vh6Var;
        ?? r16;
        View view2;
        w84 w84Var2;
        int i2;
        boolean z;
        j84 j84Var;
        w84 w84Var3 = this.R1;
        i94 i94Var = w84Var3.K;
        u84 u84Var = w84Var3.d;
        if (!u84Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (i94Var.x1.z()) {
                i = 2;
            } else {
                View view3 = i94Var.H0;
                View view4 = i94Var.T;
                n84 n84Var = i94Var.n0;
                n64 n64Var = i94Var.l0;
                AnimatorSet animatorSet = i94Var.Q0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    i94Var.Q0 = null;
                }
                boolean z2 = false;
                i94Var.M0 = false;
                i94Var.u0 = false;
                i94Var.g0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        w84Var = i94Var.c0;
                        view = i94Var.M;
                        vh6Var = i94Var.U;
                        r16 = z2;
                        view2 = view4;
                    } else if (i4 == 1) {
                        w84Var = i94Var.s0;
                        view = i94Var.t0;
                        vh6Var = i94Var.m0;
                        r16 = z2;
                        view2 = n64Var;
                    } else {
                        w84Var = i94Var.K0;
                        view = i94Var.F0;
                        vh6Var = i94Var.I0;
                        r16 = z2;
                        view2 = view3;
                    }
                    if (w84Var == null) {
                        w84Var2 = w84Var3;
                        i2 = i3;
                        z = r16;
                    } else if (w84Var3 == w84Var && (j84Var = i94Var.x1) != null && j84Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        i94Var.Q0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            w84Var2 = w84Var3;
                            float f = i4 == i3 ? 0.0f : -an.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = an.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(w84Var, (Property<w84, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            w84Var2 = w84Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -an.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -an.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = an.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(w84Var, (Property<w84, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        i94Var.Q0.setDuration(220L);
                        i94Var.Q0.setInterpolator(c93.f);
                        i94Var.Q0.addListener(new v5(i94Var, view2, (byte) 22));
                        i94Var.Q0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        w84Var2 = w84Var3;
                        w84Var.setTranslationY(an.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-an.M(40.0f));
                        }
                        if (view2 == view3) {
                            int i6 = r16;
                            view2.setPadding(i6, i6, i6, i94Var.s2);
                        } else {
                            int i7 = r16;
                            if (view2 == view4) {
                                view2.setPadding(an.M(5.0f), i7, an.M(5.0f), i94Var.s2);
                            } else if (view2 == n64Var) {
                                view2.setPadding(i7, i94Var.f1, i7, i94Var.s2);
                            }
                        }
                        if (view2 == n64Var) {
                            boolean z3 = i94Var.r0.y.size() > 0;
                            n84Var.O = z3;
                            if (z3) {
                                n84Var.G("", true);
                                if (n64Var.getAdapter() != n84Var) {
                                    n64Var.setAdapter(n84Var);
                                }
                            }
                        }
                        z = false;
                        vh6Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    w84Var3 = w84Var2;
                }
                i = i3;
                i94Var.K(z2);
            }
            i94Var.x1.j(this.Q1 == 1 ? i : 1);
            u84Var.requestFocus();
            an.J3(u84Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
