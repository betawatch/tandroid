// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b94 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final /* synthetic */ d94 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b94(d94 d94Var, Context context, int i) {
        super(context);
        this.R1 = d94Var;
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
        d94 d94Var;
        View view;
        di6 di6Var;
        ?? r16;
        View view2;
        d94 d94Var2;
        int i2;
        boolean z;
        q84 q84Var;
        d94 d94Var3 = this.R1;
        p94 p94Var = d94Var3.K;
        b94 b94Var = d94Var3.d;
        if (!b94Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (p94Var.x1.z()) {
                i = 2;
            } else {
                View view3 = p94Var.H0;
                View view4 = p94Var.T;
                u84 u84Var = p94Var.n0;
                u64 u64Var = p94Var.l0;
                AnimatorSet animatorSet = p94Var.Q0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    p94Var.Q0 = null;
                }
                boolean z2 = false;
                p94Var.M0 = false;
                p94Var.u0 = false;
                p94Var.g0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        d94Var = p94Var.c0;
                        view = p94Var.M;
                        di6Var = p94Var.U;
                        r16 = z2;
                        view2 = view4;
                    } else if (i4 == 1) {
                        d94Var = p94Var.s0;
                        view = p94Var.t0;
                        di6Var = p94Var.m0;
                        r16 = z2;
                        view2 = u64Var;
                    } else {
                        d94Var = p94Var.K0;
                        view = p94Var.F0;
                        di6Var = p94Var.I0;
                        r16 = z2;
                        view2 = view3;
                    }
                    if (d94Var == null) {
                        d94Var2 = d94Var3;
                        i2 = i3;
                        z = r16;
                    } else if (d94Var3 == d94Var && (q84Var = p94Var.x1) != null && q84Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        p94Var.Q0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            d94Var2 = d94Var3;
                            float f = i4 == i3 ? 0.0f : -cn.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = cn.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(d94Var, (Property<d94, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            d94Var2 = d94Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -cn.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -cn.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = cn.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(d94Var, (Property<d94, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        p94Var.Q0.setDuration(220L);
                        p94Var.Q0.setInterpolator(m93.f);
                        p94Var.Q0.addListener(new v5(p94Var, view2, (byte) 22));
                        p94Var.Q0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        d94Var2 = d94Var3;
                        d94Var.setTranslationY(cn.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-cn.M(40.0f));
                        }
                        if (view2 == view3) {
                            int i6 = r16;
                            view2.setPadding(i6, i6, i6, p94Var.s2);
                        } else {
                            int i7 = r16;
                            if (view2 == view4) {
                                view2.setPadding(cn.M(5.0f), i7, cn.M(5.0f), p94Var.s2);
                            } else if (view2 == u64Var) {
                                view2.setPadding(i7, p94Var.f1, i7, p94Var.s2);
                            }
                        }
                        if (view2 == u64Var) {
                            boolean z3 = p94Var.r0.y.size() > 0;
                            u84Var.O = z3;
                            if (z3) {
                                u84Var.G("", true);
                                if (u64Var.getAdapter() != u84Var) {
                                    u64Var.setAdapter(u84Var);
                                }
                            }
                        }
                        z = false;
                        di6Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    d94Var3 = d94Var2;
                }
                i = i3;
                p94Var.L(z2);
            }
            p94Var.x1.j(this.Q1 == 1 ? i : 1);
            b94Var.requestFocus();
            cn.I3(b94Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
