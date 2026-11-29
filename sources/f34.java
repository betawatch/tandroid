// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f34 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ h34 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f34(h34 h34Var, Context context, int i) {
        super(context);
        this.O1 = h34Var;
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
        h34 h34Var;
        View view;
        v66 v66Var;
        ?? r16;
        u99 u99Var;
        h34 h34Var2;
        int i2;
        boolean z;
        u24 u24Var;
        h34 h34Var3 = this.O1;
        t34 t34Var = h34Var3.H;
        f34 f34Var = h34Var3.d;
        if (!f34Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (t34Var.u1.z()) {
                i = 2;
            } else {
                u99 u99Var2 = t34Var.E0;
                u99 u99Var3 = t34Var.Q;
                y24 y24Var = t34Var.k0;
                u99 u99Var4 = t34Var.i0;
                AnimatorSet animatorSet = t34Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    t34Var.N0 = null;
                }
                boolean z2 = false;
                t34Var.J0 = false;
                t34Var.r0 = false;
                t34Var.d0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        h34Var = t34Var.W;
                        view = t34Var.J;
                        v66Var = t34Var.R;
                        r16 = z2;
                        u99Var = u99Var3;
                    } else if (i4 == 1) {
                        h34Var = t34Var.p0;
                        view = t34Var.q0;
                        v66Var = t34Var.j0;
                        r16 = z2;
                        u99Var = u99Var4;
                    } else {
                        h34Var = t34Var.H0;
                        view = t34Var.C0;
                        v66Var = t34Var.F0;
                        r16 = z2;
                        u99Var = u99Var2;
                    }
                    if (h34Var == null) {
                        h34Var2 = h34Var3;
                        i2 = i3;
                        z = r16;
                    } else if (h34Var3 == h34Var && (u24Var = t34Var.u1) != null && u24Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        t34Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            h34Var2 = h34Var3;
                            float f = i4 == i3 ? 0.0f : -hm.L(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(u99Var, (Property<u99, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = hm.L(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(h34Var, (Property<h34, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            h34Var2 = h34Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -hm.L(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -hm.L(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(u99Var, (Property<u99, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = hm.L(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(h34Var, (Property<h34, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        t34Var.N0.setDuration(220L);
                        t34Var.N0.setInterpolator(r53.f);
                        t34Var.N0.addListener(new v5(t34Var, u99Var, (byte) 20));
                        t34Var.N0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        h34Var2 = h34Var3;
                        h34Var.setTranslationY(hm.L(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-hm.L(40.0f));
                        }
                        if (u99Var == u99Var2) {
                            int i6 = r16;
                            u99Var.setPadding(i6, i6, i6, t34Var.q2);
                        } else {
                            int i7 = r16;
                            if (u99Var == u99Var3) {
                                u99Var.setPadding(hm.L(5.0f), i7, hm.L(5.0f), t34Var.q2);
                            } else if (u99Var == u99Var4) {
                                u99Var.setPadding(i7, t34Var.c1, i7, t34Var.q2);
                            }
                        }
                        if (u99Var == u99Var4) {
                            boolean z3 = t34Var.o0.y.size() > 0;
                            y24Var.L = z3;
                            if (z3) {
                                y24Var.G("", true);
                                if (u99Var4.getAdapter() != y24Var) {
                                    u99Var4.setAdapter(y24Var);
                                }
                            }
                        }
                        z = false;
                        v66Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    h34Var3 = h34Var2;
                }
                i = i3;
                t34Var.L(z2);
            }
            t34Var.u1.j(this.N1 == 1 ? i : 1);
            f34Var.requestFocus();
            hm.E3(f34Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
