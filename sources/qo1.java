// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;

    public /* synthetic */ qo1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1Var.id();
                break;
            case 1:
                wx1Var.mb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1Var.T7();
                break;
            case 2:
                wx1Var.mb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1Var.T7();
                break;
            case 3:
                wx1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1Var.id();
                break;
            default:
                wx1Var.i9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jw1 jw1Var = wx1Var.q1;
                if (jw1Var != null) {
                    jw1Var.invalidate();
                    wx1Var.E0.invalidate();
                    break;
                }
                break;
        }
    }
}
