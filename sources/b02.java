// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b02 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s12 b;

    public /* synthetic */ b02(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                s12Var.M1();
                break;
            case 1:
                s12Var.A2.invalidate();
                break;
            case 2:
                k12 k12Var = s12Var.v2;
                m42 m42Var = s12Var.q2;
                if (k12Var == m42Var && m42Var != null) {
                    m42Var.invalidate();
                    break;
                }
                break;
            case 3:
                s12Var.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ex0 ex0Var = s12Var.c;
                if (ex0Var != null) {
                    ex0Var.invalidate();
                    break;
                }
                break;
            case 4:
                s12Var.v1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                s12Var.M1();
                break;
        }
    }
}
