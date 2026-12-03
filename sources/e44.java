// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class e44 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ g44 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e44(g44 g44Var, Context context, int i) {
        super(context);
        this.O1 = g44Var;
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
        g44 g44Var;
        View view;
        w86 w86Var;
        ?? r16;
        mc9 mc9Var;
        g44 g44Var2;
        int i2;
        boolean z;
        t34 t34Var;
        g44 g44Var3 = this.O1;
        s44 s44Var = g44Var3.H;
        e44 e44Var = g44Var3.d;
        if (!e44Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (s44Var.u1.z()) {
                i = 2;
            } else {
                mc9 mc9Var2 = s44Var.E0;
                mc9 mc9Var3 = s44Var.Q;
                x34 x34Var = s44Var.k0;
                mc9 mc9Var4 = s44Var.i0;
                AnimatorSet animatorSet = s44Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    s44Var.N0 = null;
                }
                boolean z2 = false;
                s44Var.J0 = false;
                s44Var.r0 = false;
                s44Var.d0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        g44Var = s44Var.W;
                        view = s44Var.J;
                        w86Var = s44Var.R;
                        r16 = z2;
                        mc9Var = mc9Var3;
                    } else if (i4 == 1) {
                        g44Var = s44Var.p0;
                        view = s44Var.q0;
                        w86Var = s44Var.j0;
                        r16 = z2;
                        mc9Var = mc9Var4;
                    } else {
                        g44Var = s44Var.H0;
                        view = s44Var.C0;
                        w86Var = s44Var.F0;
                        r16 = z2;
                        mc9Var = mc9Var2;
                    }
                    if (g44Var == null) {
                        g44Var2 = g44Var3;
                        i2 = i3;
                        z = r16;
                    } else if (g44Var3 == g44Var && (t34Var = s44Var.u1) != null && t34Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        s44Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            g44Var2 = g44Var3;
                            float f = i4 == i3 ? 0.0f : -pl.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mc9Var, (Property<mc9, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = pl.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(g44Var, (Property<g44, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            g44Var2 = g44Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -pl.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -pl.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(mc9Var, (Property<mc9, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = pl.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(g44Var, (Property<g44, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        s44Var.N0.setDuration(220L);
                        s44Var.N0.setInterpolator(k63.f);
                        s44Var.N0.addListener(new v5(s44Var, mc9Var, (byte) 20));
                        s44Var.N0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        g44Var2 = g44Var3;
                        g44Var.setTranslationY(pl.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-pl.M(40.0f));
                        }
                        if (mc9Var == mc9Var2) {
                            int i6 = r16;
                            mc9Var.setPadding(i6, i6, i6, s44Var.q2);
                        } else {
                            int i7 = r16;
                            if (mc9Var == mc9Var3) {
                                mc9Var.setPadding(pl.M(5.0f), i7, pl.M(5.0f), s44Var.q2);
                            } else if (mc9Var == mc9Var4) {
                                mc9Var.setPadding(i7, s44Var.c1, i7, s44Var.q2);
                            }
                        }
                        if (mc9Var == mc9Var4) {
                            boolean z3 = s44Var.o0.y.size() > 0;
                            x34Var.L = z3;
                            if (z3) {
                                x34Var.G("", true);
                                if (mc9Var4.getAdapter() != x34Var) {
                                    mc9Var4.setAdapter(x34Var);
                                }
                            }
                        }
                        z = false;
                        w86Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    g44Var3 = g44Var2;
                }
                i = i3;
                s44Var.M(z2);
            }
            s44Var.u1.j(this.N1 == 1 ? i : 1);
            e44Var.requestFocus();
            pl.G3(e44Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
