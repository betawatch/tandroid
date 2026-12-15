// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class b54 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ d54 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b54(d54 d54Var, Context context, int i) {
        super(context);
        this.O1 = d54Var;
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
        d54 d54Var;
        View view;
        qb6 qb6Var;
        ?? r16;
        gg9 gg9Var;
        d54 d54Var2;
        int i2;
        boolean z;
        q44 q44Var;
        d54 d54Var3 = this.O1;
        p54 p54Var = d54Var3.H;
        b54 b54Var = d54Var3.d;
        if (!b54Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (p54Var.u1.z()) {
                i = 2;
            } else {
                gg9 gg9Var2 = p54Var.E0;
                gg9 gg9Var3 = p54Var.Q;
                u44 u44Var = p54Var.k0;
                gg9 gg9Var4 = p54Var.i0;
                AnimatorSet animatorSet = p54Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    p54Var.N0 = null;
                }
                boolean z2 = false;
                p54Var.J0 = false;
                p54Var.r0 = false;
                p54Var.d0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        d54Var = p54Var.W;
                        view = p54Var.J;
                        qb6Var = p54Var.R;
                        r16 = z2;
                        gg9Var = gg9Var3;
                    } else if (i4 == 1) {
                        d54Var = p54Var.p0;
                        view = p54Var.q0;
                        qb6Var = p54Var.j0;
                        r16 = z2;
                        gg9Var = gg9Var4;
                    } else {
                        d54Var = p54Var.H0;
                        view = p54Var.C0;
                        qb6Var = p54Var.F0;
                        r16 = z2;
                        gg9Var = gg9Var2;
                    }
                    if (d54Var == null) {
                        d54Var2 = d54Var3;
                        i2 = i3;
                        z = r16;
                    } else if (d54Var3 == d54Var && (q44Var = p54Var.u1) != null && q44Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        p54Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            d54Var2 = d54Var3;
                            float f = i4 == i3 ? 0.0f : -bm.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(gg9Var, (Property<gg9, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(d54Var, (Property<d54, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            d54Var2 = d54Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -bm.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -bm.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(gg9Var, (Property<gg9, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(d54Var, (Property<d54, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        p54Var.N0.setDuration(220L);
                        p54Var.N0.setInterpolator(f73.f);
                        p54Var.N0.addListener(new v5(p54Var, gg9Var, (byte) 22));
                        p54Var.N0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        d54Var2 = d54Var3;
                        d54Var.setTranslationY(bm.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-bm.M(40.0f));
                        }
                        if (gg9Var == gg9Var2) {
                            int i6 = r16;
                            gg9Var.setPadding(i6, i6, i6, p54Var.q2);
                        } else {
                            int i7 = r16;
                            if (gg9Var == gg9Var3) {
                                gg9Var.setPadding(bm.M(5.0f), i7, bm.M(5.0f), p54Var.q2);
                            } else if (gg9Var == gg9Var4) {
                                gg9Var.setPadding(i7, p54Var.c1, i7, p54Var.q2);
                            }
                        }
                        if (gg9Var == gg9Var4) {
                            boolean z3 = p54Var.o0.y.size() > 0;
                            u44Var.L = z3;
                            if (z3) {
                                u44Var.G("", true);
                                if (gg9Var4.getAdapter() != u44Var) {
                                    gg9Var4.setAdapter(u44Var);
                                }
                            }
                        }
                        z = false;
                        qb6Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    d54Var3 = d54Var2;
                }
                i = i3;
                p54Var.M(z2);
            }
            p54Var.u1.j(this.N1 == 1 ? i : 1);
            b54Var.requestFocus();
            bm.H3(b54Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
