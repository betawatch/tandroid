// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class by0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny0 b;

    public /* synthetic */ by0(ny0 ny0Var, byte b) {
        this.a = b;
        this.b = ny0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                ny0Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ey0 ey0Var = ny0Var.c;
                if (ey0Var != null) {
                    ey0Var.invalidate();
                    break;
                }
                break;
            case 1:
                ny0Var.b0();
                break;
            case 2:
                ny0Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ey0 ey0Var2 = ny0Var.c;
                if (ey0Var2 != null) {
                    ey0Var2.invalidate();
                    break;
                }
                break;
            case 3:
                ny0Var.b0();
                break;
            case 4:
                ny0Var.b0();
                break;
            case 5:
                ny0Var.b0();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ny0Var.t0(ny0Var.a0.intValue(), intValue, intValue);
                break;
        }
    }
}
