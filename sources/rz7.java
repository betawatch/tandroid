// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o08 b;

    public /* synthetic */ rz7(o08 o08Var, byte b) {
        this.a = b;
        this.b = o08Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o08 o08Var = this.b;
        switch (b) {
            case 0:
                o08Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o08Var.m2();
                break;
            default:
                o08Var.v1();
                break;
        }
    }
}
