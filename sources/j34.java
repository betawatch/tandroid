// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class j34 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ l34 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j34(l34 l34Var, Context context, int i) {
        super(context);
        this.O1 = l34Var;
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
        l34 l34Var;
        View view;
        b86 b86Var;
        ?? r16;
        View view2;
        l34 l34Var2;
        int i2;
        boolean z;
        y24 y24Var;
        l34 l34Var3 = this.O1;
        x34 x34Var = l34Var3.H;
        j34 j34Var = l34Var3.d;
        if (!j34Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (x34Var.u1.z()) {
                i = 2;
            } else {
                View view3 = x34Var.E0;
                View view4 = x34Var.Q;
                c34 c34Var = x34Var.k0;
                a14 a14Var = x34Var.i0;
                AnimatorSet animatorSet = x34Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    x34Var.N0 = null;
                }
                boolean z2 = false;
                x34Var.J0 = false;
                x34Var.r0 = false;
                x34Var.d0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        l34Var = x34Var.W;
                        view = x34Var.J;
                        b86Var = x34Var.R;
                        r16 = z2;
                        view2 = view4;
                    } else if (i4 == 1) {
                        l34Var = x34Var.p0;
                        view = x34Var.q0;
                        b86Var = x34Var.j0;
                        r16 = z2;
                        view2 = a14Var;
                    } else {
                        l34Var = x34Var.H0;
                        view = x34Var.C0;
                        b86Var = x34Var.F0;
                        r16 = z2;
                        view2 = view3;
                    }
                    if (l34Var == null) {
                        l34Var2 = l34Var3;
                        i2 = i3;
                        z = r16;
                    } else if (l34Var3 == l34Var && (y24Var = x34Var.u1) != null && y24Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        x34Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            l34Var2 = l34Var3;
                            float f = i4 == i3 ? 0.0f : -gl.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = gl.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(l34Var, (Property<l34, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            l34Var2 = l34Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -gl.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -gl.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = gl.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(l34Var, (Property<l34, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        x34Var.N0.setDuration(220L);
                        x34Var.N0.setInterpolator(q53.f);
                        x34Var.N0.addListener(new v5(x34Var, view2, (byte) 20));
                        x34Var.N0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        l34Var2 = l34Var3;
                        l34Var.setTranslationY(gl.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-gl.M(40.0f));
                        }
                        if (view2 == view3) {
                            int i6 = r16;
                            view2.setPadding(i6, i6, i6, x34Var.q2);
                        } else {
                            int i7 = r16;
                            if (view2 == view4) {
                                view2.setPadding(gl.M(5.0f), i7, gl.M(5.0f), x34Var.q2);
                            } else if (view2 == a14Var) {
                                view2.setPadding(i7, x34Var.c1, i7, x34Var.q2);
                            }
                        }
                        if (view2 == a14Var) {
                            boolean z3 = x34Var.o0.y.size() > 0;
                            c34Var.L = z3;
                            if (z3) {
                                c34Var.G("", true);
                                if (a14Var.getAdapter() != c34Var) {
                                    a14Var.setAdapter(c34Var);
                                }
                            }
                        }
                        z = false;
                        b86Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    l34Var3 = l34Var2;
                }
                i = i3;
                x34Var.M(z2);
            }
            x34Var.u1.j(this.N1 == 1 ? i : 1);
            j34Var.requestFocus();
            gl.F3(j34Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
