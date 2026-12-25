// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class jbd implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ycd b;

    public /* synthetic */ jbd(ycd ycdVar, byte b) {
        this.a = b;
        this.b = ycdVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ycd ycdVar = this.b;
        switch (b) {
            case 0:
                ycdVar.c1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ycdVar.T0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ycdVar.m1();
                break;
        }
    }
}
