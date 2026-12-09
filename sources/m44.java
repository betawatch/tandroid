// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m44 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ o44 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m44(o44 o44Var, Context context, int i) {
        super(context);
        this.O1 = o44Var;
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
        o44 o44Var;
        View view;
        ra6 ra6Var;
        ?? r16;
        View view2;
        o44 o44Var2;
        int i2;
        boolean z;
        b44 b44Var;
        o44 o44Var3 = this.O1;
        a54 a54Var = o44Var3.H;
        m44 m44Var = o44Var3.d;
        if (!m44Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (a54Var.u1.z()) {
                i = 2;
            } else {
                View view3 = a54Var.E0;
                View view4 = a54Var.Q;
                f44 f44Var = a54Var.k0;
                e24 e24Var = a54Var.i0;
                AnimatorSet animatorSet = a54Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    a54Var.N0 = null;
                }
                boolean z2 = false;
                a54Var.J0 = false;
                a54Var.r0 = false;
                a54Var.d0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        o44Var = a54Var.W;
                        view = a54Var.J;
                        ra6Var = a54Var.R;
                        r16 = z2;
                        view2 = view4;
                    } else if (i4 == 1) {
                        o44Var = a54Var.p0;
                        view = a54Var.q0;
                        ra6Var = a54Var.j0;
                        r16 = z2;
                        view2 = e24Var;
                    } else {
                        o44Var = a54Var.H0;
                        view = a54Var.C0;
                        ra6Var = a54Var.F0;
                        r16 = z2;
                        view2 = view3;
                    }
                    if (o44Var == null) {
                        o44Var2 = o44Var3;
                        i2 = i3;
                        z = r16;
                    } else if (o44Var3 == o44Var && (b44Var = a54Var.u1) != null && b44Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        a54Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            o44Var2 = o44Var3;
                            float f = i4 == i3 ? 0.0f : -bm.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(o44Var, (Property<o44, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            o44Var2 = o44Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -bm.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -bm.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(o44Var, (Property<o44, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        a54Var.N0.setDuration(220L);
                        a54Var.N0.setInterpolator(t63.f);
                        a54Var.N0.addListener(new v5(a54Var, view2, (byte) 21));
                        a54Var.N0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        o44Var2 = o44Var3;
                        o44Var.setTranslationY(bm.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-bm.M(40.0f));
                        }
                        if (view2 == view3) {
                            int i6 = r16;
                            view2.setPadding(i6, i6, i6, a54Var.q2);
                        } else {
                            int i7 = r16;
                            if (view2 == view4) {
                                view2.setPadding(bm.M(5.0f), i7, bm.M(5.0f), a54Var.q2);
                            } else if (view2 == e24Var) {
                                view2.setPadding(i7, a54Var.c1, i7, a54Var.q2);
                            }
                        }
                        if (view2 == e24Var) {
                            boolean z3 = a54Var.o0.y.size() > 0;
                            f44Var.L = z3;
                            if (z3) {
                                f44Var.G("", true);
                                if (e24Var.getAdapter() != f44Var) {
                                    e24Var.setAdapter(f44Var);
                                }
                            }
                        }
                        z = false;
                        ra6Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    o44Var3 = o44Var2;
                }
                i = i3;
                a54Var.M(z2);
            }
            a54Var.u1.j(this.N1 == 1 ? i : 1);
            m44Var.requestFocus();
            bm.H3(m44Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
