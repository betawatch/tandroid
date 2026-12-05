// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fjb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ijb b;

    public /* synthetic */ fjb(ijb ijbVar, byte b) {
        this.a = b;
        this.b = ijbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ijb ijbVar = this.b;
        switch (b) {
            case 0:
                ujb ujbVar = ijbVar.C0;
                ujbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ujbVar.V();
                break;
            default:
                ujb ujbVar2 = ijbVar.C0;
                ujbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ujbVar2.V();
                break;
        }
    }
}
