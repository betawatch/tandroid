// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class i34 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ k34 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i34(k34 k34Var, Context context, int i) {
        super(context);
        this.O1 = k34Var;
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
        k34 k34Var;
        View view;
        a86 a86Var;
        ?? r16;
        View view2;
        k34 k34Var2;
        int i2;
        boolean z;
        x24 x24Var;
        k34 k34Var3 = this.O1;
        w34 w34Var = k34Var3.H;
        i34 i34Var = k34Var3.d;
        if (!i34Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (w34Var.u1.z()) {
                i = 2;
            } else {
                View view3 = w34Var.E0;
                View view4 = w34Var.Q;
                b34 b34Var = w34Var.k0;
                z04 z04Var = w34Var.i0;
                AnimatorSet animatorSet = w34Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    w34Var.N0 = null;
                }
                boolean z2 = false;
                w34Var.J0 = false;
                w34Var.r0 = false;
                w34Var.d0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        k34Var = w34Var.W;
                        view = w34Var.J;
                        a86Var = w34Var.R;
                        r16 = z2;
                        view2 = view4;
                    } else if (i4 == 1) {
                        k34Var = w34Var.p0;
                        view = w34Var.q0;
                        a86Var = w34Var.j0;
                        r16 = z2;
                        view2 = z04Var;
                    } else {
                        k34Var = w34Var.H0;
                        view = w34Var.C0;
                        a86Var = w34Var.F0;
                        r16 = z2;
                        view2 = view3;
                    }
                    if (k34Var == null) {
                        k34Var2 = k34Var3;
                        i2 = i3;
                        z = r16;
                    } else if (k34Var3 == k34Var && (x24Var = w34Var.u1) != null && x24Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        w34Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            k34Var2 = k34Var3;
                            float f = i4 == i3 ? 0.0f : -gl.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = gl.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(k34Var, (Property<k34, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            k34Var2 = k34Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -gl.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -gl.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = gl.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(k34Var, (Property<k34, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        w34Var.N0.setDuration(220L);
                        w34Var.N0.setInterpolator(q53.f);
                        w34Var.N0.addListener(new v5(w34Var, view2, (byte) 20));
                        w34Var.N0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        k34Var2 = k34Var3;
                        k34Var.setTranslationY(gl.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-gl.M(40.0f));
                        }
                        if (view2 == view3) {
                            int i6 = r16;
                            view2.setPadding(i6, i6, i6, w34Var.q2);
                        } else {
                            int i7 = r16;
                            if (view2 == view4) {
                                view2.setPadding(gl.M(5.0f), i7, gl.M(5.0f), w34Var.q2);
                            } else if (view2 == z04Var) {
                                view2.setPadding(i7, w34Var.c1, i7, w34Var.q2);
                            }
                        }
                        if (view2 == z04Var) {
                            boolean z3 = w34Var.o0.y.size() > 0;
                            b34Var.L = z3;
                            if (z3) {
                                b34Var.G("", true);
                                if (z04Var.getAdapter() != b34Var) {
                                    z04Var.setAdapter(b34Var);
                                }
                            }
                        }
                        z = false;
                        a86Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    k34Var3 = k34Var2;
                }
                i = i3;
                w34Var.M(z2);
            }
            w34Var.u1.j(this.N1 == 1 ? i : 1);
            i34Var.requestFocus();
            gl.F3(i34Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
