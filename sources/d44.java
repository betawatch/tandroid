// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class d44 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ f44 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d44(f44 f44Var, Context context, int i) {
        super(context);
        this.O1 = f44Var;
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
        f44 f44Var;
        View view;
        v86 v86Var;
        ?? r16;
        mc9 mc9Var;
        f44 f44Var2;
        int i2;
        boolean z;
        s34 s34Var;
        f44 f44Var3 = this.O1;
        r44 r44Var = f44Var3.H;
        d44 d44Var = f44Var3.d;
        if (!d44Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (r44Var.u1.z()) {
                i = 2;
            } else {
                mc9 mc9Var2 = r44Var.E0;
                mc9 mc9Var3 = r44Var.Q;
                w34 w34Var = r44Var.k0;
                mc9 mc9Var4 = r44Var.i0;
                AnimatorSet animatorSet = r44Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    r44Var.N0 = null;
                }
                boolean z2 = false;
                r44Var.J0 = false;
                r44Var.r0 = false;
                r44Var.d0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        f44Var = r44Var.W;
                        view = r44Var.J;
                        v86Var = r44Var.R;
                        r16 = z2;
                        mc9Var = mc9Var3;
                    } else if (i4 == 1) {
                        f44Var = r44Var.p0;
                        view = r44Var.q0;
                        v86Var = r44Var.j0;
                        r16 = z2;
                        mc9Var = mc9Var4;
                    } else {
                        f44Var = r44Var.H0;
                        view = r44Var.C0;
                        v86Var = r44Var.F0;
                        r16 = z2;
                        mc9Var = mc9Var2;
                    }
                    if (f44Var == null) {
                        f44Var2 = f44Var3;
                        i2 = i3;
                        z = r16;
                    } else if (f44Var3 == f44Var && (s34Var = r44Var.u1) != null && s34Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        r44Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            f44Var2 = f44Var3;
                            float f = i4 == i3 ? 0.0f : -ol.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mc9Var, (Property<mc9, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = ol.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(f44Var, (Property<f44, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            f44Var2 = f44Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -ol.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -ol.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(mc9Var, (Property<mc9, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = ol.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(f44Var, (Property<f44, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        r44Var.N0.setDuration(220L);
                        r44Var.N0.setInterpolator(j63.f);
                        r44Var.N0.addListener(new v5(r44Var, mc9Var, (byte) 20));
                        r44Var.N0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        f44Var2 = f44Var3;
                        f44Var.setTranslationY(ol.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-ol.M(40.0f));
                        }
                        if (mc9Var == mc9Var2) {
                            int i6 = r16;
                            mc9Var.setPadding(i6, i6, i6, r44Var.q2);
                        } else {
                            int i7 = r16;
                            if (mc9Var == mc9Var3) {
                                mc9Var.setPadding(ol.M(5.0f), i7, ol.M(5.0f), r44Var.q2);
                            } else if (mc9Var == mc9Var4) {
                                mc9Var.setPadding(i7, r44Var.c1, i7, r44Var.q2);
                            }
                        }
                        if (mc9Var == mc9Var4) {
                            boolean z3 = r44Var.o0.y.size() > 0;
                            w34Var.L = z3;
                            if (z3) {
                                w34Var.G("", true);
                                if (mc9Var4.getAdapter() != w34Var) {
                                    mc9Var4.setAdapter(w34Var);
                                }
                            }
                        }
                        z = false;
                        v86Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    f44Var3 = f44Var2;
                }
                i = i3;
                r44Var.M(z2);
            }
            r44Var.u1.j(this.N1 == 1 ? i : 1);
            d44Var.requestFocus();
            ol.F3(d44Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
