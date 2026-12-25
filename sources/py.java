// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class py implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy b;

    public /* synthetic */ py(sy syVar, byte b) {
        this.a = b;
        this.b = syVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sy syVar = this.b;
        switch (b) {
            case 0:
                syVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                syVar.c.invalidate();
                syVar.u();
                syVar.r();
                break;
            case 1:
                syVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                syVar.A();
                syVar.u();
                syVar.r();
                break;
            default:
                syVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!syVar.n) {
                    syVar.A();
                }
                syVar.u();
                syVar.r();
                break;
        }
    }
}
