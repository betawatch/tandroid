// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;
    public final /* synthetic */ do1 c;

    public /* synthetic */ mo1(wx1 wx1Var, do1 do1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = do1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        do1 do1Var = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1Var.ia = cn.M(30.0f) * floatValue;
                wx1Var.T7();
                do1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx1Var.ia = cn.M(30.0f) * floatValue2;
                wx1Var.T7();
                wx1Var.V7();
                do1Var.setAlpha(floatValue2);
                break;
        }
    }
}
