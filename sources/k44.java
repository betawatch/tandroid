// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k44 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ m44 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k44(m44 m44Var, Context context, int i) {
        super(context);
        this.O1 = m44Var;
        this.N1 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        m44 m44Var;
        View view;
        pa6 pa6Var;
        ?? r16;
        View view2;
        m44 m44Var2;
        int i2;
        boolean z;
        z34 z34Var;
        m44 m44Var3 = this.O1;
        y44 y44Var = m44Var3.H;
        k44 k44Var = m44Var3.d;
        if (!k44Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (y44Var.u1.z()) {
                i = 2;
            } else {
                View view3 = y44Var.E0;
                View view4 = y44Var.Q;
                d44 d44Var = y44Var.k0;
                c24 c24Var = y44Var.i0;
                AnimatorSet animatorSet = y44Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    y44Var.N0 = null;
                }
                boolean z2 = false;
                y44Var.J0 = false;
                y44Var.r0 = false;
                y44Var.d0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        m44Var = y44Var.W;
                        view = y44Var.J;
                        pa6Var = y44Var.R;
                        r16 = z2;
                        view2 = view4;
                    } else if (i4 == 1) {
                        m44Var = y44Var.p0;
                        view = y44Var.q0;
                        pa6Var = y44Var.j0;
                        r16 = z2;
                        view2 = c24Var;
                    } else {
                        m44Var = y44Var.H0;
                        view = y44Var.C0;
                        pa6Var = y44Var.F0;
                        r16 = z2;
                        view2 = view3;
                    }
                    if (m44Var == null) {
                        m44Var2 = m44Var3;
                        i2 = i3;
                        z = r16;
                    } else if (m44Var3 == m44Var && (z34Var = y44Var.u1) != null && z34Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        y44Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            m44Var2 = m44Var3;
                            float f = i4 == i3 ? 0.0f : -am.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = am.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(m44Var, (Property<m44, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            m44Var2 = m44Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -am.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -am.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = am.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(m44Var, (Property<m44, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        y44Var.N0.setDuration(220L);
                        y44Var.N0.setInterpolator(r63.f);
                        y44Var.N0.addListener(new v5(y44Var, view2, (byte) 21));
                        y44Var.N0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        m44Var2 = m44Var3;
                        m44Var.setTranslationY(am.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-am.M(40.0f));
                        }
                        if (view2 == view3) {
                            int i6 = r16;
                            view2.setPadding(i6, i6, i6, y44Var.q2);
                        } else {
                            int i7 = r16;
                            if (view2 == view4) {
                                view2.setPadding(am.M(5.0f), i7, am.M(5.0f), y44Var.q2);
                            } else if (view2 == c24Var) {
                                view2.setPadding(i7, y44Var.c1, i7, y44Var.q2);
                            }
                        }
                        if (view2 == c24Var) {
                            boolean z3 = y44Var.o0.y.size() > 0;
                            d44Var.L = z3;
                            if (z3) {
                                d44Var.G("", true);
                                if (c24Var.getAdapter() != d44Var) {
                                    c24Var.setAdapter(d44Var);
                                }
                            }
                        }
                        z = false;
                        pa6Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    m44Var3 = m44Var2;
                }
                i = i3;
                y44Var.M(z2);
            }
            y44Var.u1.j(this.N1 == 1 ? i : 1);
            k44Var.requestFocus();
            am.H3(k44Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
