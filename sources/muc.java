// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class muc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ouc b;

    public /* synthetic */ muc(ouc oucVar, byte b) {
        this.a = b;
        this.b = oucVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ouc oucVar = this.b;
        switch (b) {
            case 0:
                oucVar.getClass();
                oucVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                oucVar.invalidate();
                oucVar.U.c();
                break;
            case 1:
                oucVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oucVar.invalidate();
                oucVar.U.c();
                break;
            case 2:
                oucVar.getClass();
                oucVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                oucVar.invalidate();
                oucVar.U.c();
                break;
            case 3:
                oucVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                oucVar.invalidate();
                break;
            case 4:
                oucVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                oucVar.invalidate();
                break;
            default:
                oucVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                oucVar.invalidate();
                break;
        }
    }
}
