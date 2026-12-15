// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class a54 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ c54 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a54(c54 c54Var, Context context, int i) {
        super(context);
        this.O1 = c54Var;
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
        c54 c54Var;
        View view;
        nb6 nb6Var;
        ?? r16;
        dg9 dg9Var;
        c54 c54Var2;
        int i2;
        boolean z;
        p44 p44Var;
        c54 c54Var3 = this.O1;
        o54 o54Var = c54Var3.H;
        a54 a54Var = c54Var3.d;
        if (!a54Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (o54Var.u1.z()) {
                i = 2;
            } else {
                dg9 dg9Var2 = o54Var.E0;
                dg9 dg9Var3 = o54Var.Q;
                t44 t44Var = o54Var.k0;
                dg9 dg9Var4 = o54Var.i0;
                AnimatorSet animatorSet = o54Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    o54Var.N0 = null;
                }
                boolean z2 = false;
                o54Var.J0 = false;
                o54Var.r0 = false;
                o54Var.d0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        c54Var = o54Var.W;
                        view = o54Var.J;
                        nb6Var = o54Var.R;
                        r16 = z2;
                        dg9Var = dg9Var3;
                    } else if (i4 == 1) {
                        c54Var = o54Var.p0;
                        view = o54Var.q0;
                        nb6Var = o54Var.j0;
                        r16 = z2;
                        dg9Var = dg9Var4;
                    } else {
                        c54Var = o54Var.H0;
                        view = o54Var.C0;
                        nb6Var = o54Var.F0;
                        r16 = z2;
                        dg9Var = dg9Var2;
                    }
                    if (c54Var == null) {
                        c54Var2 = c54Var3;
                        i2 = i3;
                        z = r16;
                    } else if (c54Var3 == c54Var && (p44Var = o54Var.u1) != null && p44Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        o54Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            c54Var2 = c54Var3;
                            float f = i4 == i3 ? 0.0f : -bm.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(dg9Var, (Property<dg9, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(c54Var, (Property<c54, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            c54Var2 = c54Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -bm.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -bm.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(dg9Var, (Property<dg9, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(c54Var, (Property<c54, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        o54Var.N0.setDuration(220L);
                        o54Var.N0.setInterpolator(f73.f);
                        o54Var.N0.addListener(new v5(o54Var, dg9Var, (byte) 22));
                        o54Var.N0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        c54Var2 = c54Var3;
                        c54Var.setTranslationY(bm.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-bm.M(40.0f));
                        }
                        if (dg9Var == dg9Var2) {
                            int i6 = r16;
                            dg9Var.setPadding(i6, i6, i6, o54Var.q2);
                        } else {
                            int i7 = r16;
                            if (dg9Var == dg9Var3) {
                                dg9Var.setPadding(bm.M(5.0f), i7, bm.M(5.0f), o54Var.q2);
                            } else if (dg9Var == dg9Var4) {
                                dg9Var.setPadding(i7, o54Var.c1, i7, o54Var.q2);
                            }
                        }
                        if (dg9Var == dg9Var4) {
                            boolean z3 = o54Var.o0.y.size() > 0;
                            t44Var.L = z3;
                            if (z3) {
                                t44Var.G("", true);
                                if (dg9Var4.getAdapter() != t44Var) {
                                    dg9Var4.setAdapter(t44Var);
                                }
                            }
                        }
                        z = false;
                        nb6Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    c54Var3 = c54Var2;
                }
                i = i3;
                o54Var.M(z2);
            }
            o54Var.u1.j(this.N1 == 1 ? i : 1);
            a54Var.requestFocus();
            bm.H3(a54Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
