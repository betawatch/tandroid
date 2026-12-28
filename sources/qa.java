// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ra b;
    public final /* synthetic */ j73 c;

    public /* synthetic */ qa(ra raVar, j73 j73Var, byte b) {
        this.a = b;
        this.b = raVar;
        this.c = j73Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j73 j73Var = this.c;
        ra raVar = this.b;
        switch (b) {
            case 0:
                raVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                j73Var.invalidate();
                break;
            default:
                raVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                j73Var.invalidate();
                break;
        }
    }
}
