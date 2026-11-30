// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class m24 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ o24 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m24(o24 o24Var, Context context, int i) {
        super(context);
        this.O1 = o24Var;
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
        o24 o24Var;
        View view;
        e76 e76Var;
        ?? r16;
        View view2;
        o24 o24Var2;
        int i2;
        boolean z;
        b24 b24Var;
        o24 o24Var3 = this.O1;
        a34 a34Var = o24Var3.H;
        m24 m24Var = o24Var3.d;
        if (!m24Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (a34Var.u1.z()) {
                i = 2;
            } else {
                View view3 = a34Var.E0;
                View view4 = a34Var.Q;
                f24 f24Var = a34Var.k0;
                d04 d04Var = a34Var.i0;
                AnimatorSet animatorSet = a34Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    a34Var.N0 = null;
                }
                boolean z2 = false;
                a34Var.J0 = false;
                a34Var.r0 = false;
                a34Var.d0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        o24Var = a34Var.W;
                        view = a34Var.J;
                        e76Var = a34Var.R;
                        r16 = z2;
                        view2 = view4;
                    } else if (i4 == 1) {
                        o24Var = a34Var.p0;
                        view = a34Var.q0;
                        e76Var = a34Var.j0;
                        r16 = z2;
                        view2 = d04Var;
                    } else {
                        o24Var = a34Var.H0;
                        view = a34Var.C0;
                        e76Var = a34Var.F0;
                        r16 = z2;
                        view2 = view3;
                    }
                    if (o24Var == null) {
                        o24Var2 = o24Var3;
                        i2 = i3;
                        z = r16;
                    } else if (o24Var3 == o24Var && (b24Var = a34Var.u1) != null && b24Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        a34Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            o24Var2 = o24Var3;
                            float f = i4 == i3 ? 0.0f : -hl.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = hl.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(o24Var, (Property<o24, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            o24Var2 = o24Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -hl.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -hl.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = hl.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(o24Var, (Property<o24, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        a34Var.N0.setDuration(220L);
                        a34Var.N0.setInterpolator(v43.f);
                        a34Var.N0.addListener(new v5(a34Var, view2, (byte) 20));
                        a34Var.N0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        o24Var2 = o24Var3;
                        o24Var.setTranslationY(hl.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-hl.M(40.0f));
                        }
                        if (view2 == view3) {
                            int i6 = r16;
                            view2.setPadding(i6, i6, i6, a34Var.q2);
                        } else {
                            int i7 = r16;
                            if (view2 == view4) {
                                view2.setPadding(hl.M(5.0f), i7, hl.M(5.0f), a34Var.q2);
                            } else if (view2 == d04Var) {
                                view2.setPadding(i7, a34Var.c1, i7, a34Var.q2);
                            }
                        }
                        if (view2 == d04Var) {
                            boolean z3 = a34Var.o0.y.size() > 0;
                            f24Var.L = z3;
                            if (z3) {
                                f24Var.G("", true);
                                if (d04Var.getAdapter() != f24Var) {
                                    d04Var.setAdapter(f24Var);
                                }
                            }
                        }
                        z = false;
                        e76Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    o24Var3 = o24Var2;
                }
                i = i3;
                a34Var.L(z2);
            }
            a34Var.u1.j(this.N1 == 1 ? i : 1);
            m24Var.requestFocus();
            hl.F3(m24Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
