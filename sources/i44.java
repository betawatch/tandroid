// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class i44 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ k44 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i44(k44 k44Var, Context context, int i) {
        super(context);
        this.O1 = k44Var;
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
        k44 k44Var;
        View view;
        l96 l96Var;
        ?? r16;
        ce9 ce9Var;
        k44 k44Var2;
        int i2;
        boolean z;
        x34 x34Var;
        k44 k44Var3 = this.O1;
        w44 w44Var = k44Var3.H;
        i44 i44Var = k44Var3.d;
        if (!i44Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (w44Var.u1.z()) {
                i = 2;
            } else {
                ce9 ce9Var2 = w44Var.E0;
                ce9 ce9Var3 = w44Var.Q;
                b44 b44Var = w44Var.k0;
                ce9 ce9Var4 = w44Var.i0;
                AnimatorSet animatorSet = w44Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    w44Var.N0 = null;
                }
                boolean z2 = false;
                w44Var.J0 = false;
                w44Var.r0 = false;
                w44Var.d0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        k44Var = w44Var.W;
                        view = w44Var.J;
                        l96Var = w44Var.R;
                        r16 = z2;
                        ce9Var = ce9Var3;
                    } else if (i4 == 1) {
                        k44Var = w44Var.p0;
                        view = w44Var.q0;
                        l96Var = w44Var.j0;
                        r16 = z2;
                        ce9Var = ce9Var4;
                    } else {
                        k44Var = w44Var.H0;
                        view = w44Var.C0;
                        l96Var = w44Var.F0;
                        r16 = z2;
                        ce9Var = ce9Var2;
                    }
                    if (k44Var == null) {
                        k44Var2 = k44Var3;
                        i2 = i3;
                        z = r16;
                    } else if (k44Var3 == k44Var && (x34Var = w44Var.u1) != null && x34Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        w44Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            k44Var2 = k44Var3;
                            float f = i4 == i3 ? 0.0f : -ul.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ce9Var, (Property<ce9, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = ul.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(k44Var, (Property<k44, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            k44Var2 = k44Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -ul.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -ul.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ce9Var, (Property<ce9, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = ul.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(k44Var, (Property<k44, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        w44Var.N0.setDuration(220L);
                        w44Var.N0.setInterpolator(n63.f);
                        w44Var.N0.addListener(new v5(w44Var, ce9Var, (byte) 21));
                        w44Var.N0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        k44Var2 = k44Var3;
                        k44Var.setTranslationY(ul.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-ul.M(40.0f));
                        }
                        if (ce9Var == ce9Var2) {
                            int i6 = r16;
                            ce9Var.setPadding(i6, i6, i6, w44Var.q2);
                        } else {
                            int i7 = r16;
                            if (ce9Var == ce9Var3) {
                                ce9Var.setPadding(ul.M(5.0f), i7, ul.M(5.0f), w44Var.q2);
                            } else if (ce9Var == ce9Var4) {
                                ce9Var.setPadding(i7, w44Var.c1, i7, w44Var.q2);
                            }
                        }
                        if (ce9Var == ce9Var4) {
                            boolean z3 = w44Var.o0.y.size() > 0;
                            b44Var.L = z3;
                            if (z3) {
                                b44Var.G("", true);
                                if (ce9Var4.getAdapter() != b44Var) {
                                    ce9Var4.setAdapter(b44Var);
                                }
                            }
                        }
                        z = false;
                        l96Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    k44Var3 = k44Var2;
                }
                i = i3;
                w44Var.M(z2);
            }
            w44Var.u1.j(this.N1 == 1 ? i : 1);
            i44Var.requestFocus();
            ul.G3(i44Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
