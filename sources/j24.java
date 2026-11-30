// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j24 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ l24 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j24(l24 l24Var, Context context, int i) {
        super(context);
        this.O1 = l24Var;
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
        l24 l24Var;
        View view;
        a66 a66Var;
        ?? r16;
        View view2;
        l24 l24Var2;
        int i2;
        boolean z;
        y14 y14Var;
        l24 l24Var3 = this.O1;
        x24 x24Var = l24Var3.H;
        j24 j24Var = l24Var3.d;
        if (!j24Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (x24Var.u1.z()) {
                i = 2;
            } else {
                View view3 = x24Var.E0;
                View view4 = x24Var.Q;
                c24 c24Var = x24Var.k0;
                a04 a04Var = x24Var.i0;
                AnimatorSet animatorSet = x24Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    x24Var.N0 = null;
                }
                boolean z2 = false;
                x24Var.J0 = false;
                x24Var.r0 = false;
                x24Var.d0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        l24Var = x24Var.W;
                        view = x24Var.J;
                        a66Var = x24Var.R;
                        r16 = z2;
                        view2 = view4;
                    } else if (i4 == 1) {
                        l24Var = x24Var.p0;
                        view = x24Var.q0;
                        a66Var = x24Var.j0;
                        r16 = z2;
                        view2 = a04Var;
                    } else {
                        l24Var = x24Var.H0;
                        view = x24Var.C0;
                        a66Var = x24Var.F0;
                        r16 = z2;
                        view2 = view3;
                    }
                    if (l24Var == null) {
                        l24Var2 = l24Var3;
                        i2 = i3;
                        z = r16;
                    } else if (l24Var3 == l24Var && (y14Var = x24Var.u1) != null && y14Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        x24Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            l24Var2 = l24Var3;
                            float f = i4 == i3 ? 0.0f : -gl.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = gl.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(l24Var, (Property<l24, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            l24Var2 = l24Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -gl.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -gl.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = gl.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(l24Var, (Property<l24, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        x24Var.N0.setDuration(220L);
                        x24Var.N0.setInterpolator(t43.f);
                        x24Var.N0.addListener(new v5(x24Var, view2, (byte) 20));
                        x24Var.N0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        l24Var2 = l24Var3;
                        l24Var.setTranslationY(gl.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-gl.M(40.0f));
                        }
                        if (view2 == view3) {
                            int i6 = r16;
                            view2.setPadding(i6, i6, i6, x24Var.q2);
                        } else {
                            int i7 = r16;
                            if (view2 == view4) {
                                view2.setPadding(gl.M(5.0f), i7, gl.M(5.0f), x24Var.q2);
                            } else if (view2 == a04Var) {
                                view2.setPadding(i7, x24Var.c1, i7, x24Var.q2);
                            }
                        }
                        if (view2 == a04Var) {
                            boolean z3 = x24Var.o0.y.size() > 0;
                            c24Var.L = z3;
                            if (z3) {
                                c24Var.G("", true);
                                if (a04Var.getAdapter() != c24Var) {
                                    a04Var.setAdapter(c24Var);
                                }
                            }
                        }
                        z = false;
                        a66Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    l24Var3 = l24Var2;
                }
                i = i3;
                x24Var.L(z2);
            }
            x24Var.u1.j(this.N1 == 1 ? i : 1);
            j24Var.requestFocus();
            gl.F3(j24Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
