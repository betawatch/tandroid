// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q9c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s9c b;

    public /* synthetic */ q9c(s9c s9cVar, byte b) {
        this.a = b;
        this.b = s9cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s9c s9cVar = this.b;
        switch (b) {
            case 0:
                ep4 ep4Var = s9cVar.f;
                ep4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ep4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ep4Var.invalidate();
                break;
            default:
                s9cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s9cVar.h();
                break;
        }
    }
}
