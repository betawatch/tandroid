// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class clb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ flb b;

    public /* synthetic */ clb(flb flbVar, byte b) {
        this.a = b;
        this.b = flbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        flb flbVar = this.b;
        switch (b) {
            case 0:
                flbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                flbVar.invalidate();
                break;
            case 1:
                flbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                flbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                flbVar.invalidate();
                break;
        }
    }
}
