// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class g54 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final /* synthetic */ h34 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g54(h34 h34Var, Context context, int i) {
        super(context);
        this.R1 = h34Var;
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
        h34 h34Var;
        View view;
        tb6 tb6Var;
        ?? r16;
        View view2;
        h34 h34Var2;
        int i2;
        boolean z;
        v44 v44Var;
        h34 h34Var3 = this.R1;
        t54 t54Var = h34Var3.K;
        g54 g54Var = h34Var3.d;
        if (!g54Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (t54Var.x1.y()) {
                i = 2;
            } else {
                View view3 = t54Var.H0;
                View view4 = t54Var.T;
                z44 z44Var = t54Var.n0;
                j34 j34Var = t54Var.l0;
                AnimatorSet animatorSet = t54Var.Q0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    t54Var.Q0 = null;
                }
                boolean z2 = false;
                t54Var.M0 = false;
                t54Var.u0 = false;
                t54Var.g0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        h34Var = t54Var.c0;
                        view = t54Var.M;
                        tb6Var = t54Var.U;
                        r16 = z2;
                        view2 = view4;
                    } else if (i4 == 1) {
                        h34Var = t54Var.s0;
                        view = t54Var.t0;
                        tb6Var = t54Var.m0;
                        r16 = z2;
                        view2 = j34Var;
                    } else {
                        h34Var = t54Var.K0;
                        view = t54Var.F0;
                        tb6Var = t54Var.I0;
                        r16 = z2;
                        view2 = view3;
                    }
                    if (h34Var == null) {
                        h34Var2 = h34Var3;
                        i2 = i3;
                        z = r16;
                    } else if (h34Var3 == h34Var && (v44Var = t54Var.x1) != null && v44Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        t54Var.Q0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            h34Var2 = h34Var3;
                            float f = i4 == i3 ? 0.0f : -nm.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = nm.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(h34Var, (Property<h34, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            h34Var2 = h34Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -nm.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -nm.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = nm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(h34Var, (Property<h34, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        t54Var.Q0.setDuration(220L);
                        t54Var.Q0.setInterpolator(h63.f);
                        t54Var.Q0.addListener(new u5(t54Var, view2, (byte) 22));
                        t54Var.Q0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        h34Var2 = h34Var3;
                        h34Var.setTranslationY(nm.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-nm.M(40.0f));
                        }
                        if (view2 == view3) {
                            int i6 = r16;
                            view2.setPadding(i6, i6, i6, t54Var.s2);
                        } else {
                            int i7 = r16;
                            if (view2 == view4) {
                                view2.setPadding(nm.M(5.0f), i7, nm.M(5.0f), t54Var.s2);
                            } else if (view2 == j34Var) {
                                view2.setPadding(i7, t54Var.f1, i7, t54Var.s2);
                            }
                        }
                        if (view2 == j34Var) {
                            boolean z3 = t54Var.r0.y.size() > 0;
                            z44Var.O = z3;
                            if (z3) {
                                z44Var.G("", true);
                                if (j34Var.getAdapter() != z44Var) {
                                    j34Var.setAdapter(z44Var);
                                }
                            }
                        }
                        z = false;
                        tb6Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    h34Var3 = h34Var2;
                }
                i = i3;
                t54Var.L(z2);
            }
            t54Var.x1.h(this.Q1 == 1 ? i : 1);
            g54Var.requestFocus();
            nm.J3(g54Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
