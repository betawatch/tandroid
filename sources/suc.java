// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class suc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vuc b;

    public /* synthetic */ suc(vuc vucVar, byte b) {
        this.a = b;
        this.b = vucVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vuc vucVar = this.b;
        switch (b) {
            case 0:
                vucVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vucVar.invalidate();
                break;
            case 1:
                vucVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vucVar.invalidate();
                break;
            case 2:
                vucVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vucVar.invalidate();
                break;
            default:
                vucVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vucVar.invalidate();
                break;
        }
    }
}
