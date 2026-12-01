// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j6c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l6c b;

    public /* synthetic */ j6c(l6c l6cVar, byte b) {
        this.a = b;
        this.b = l6cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l6c l6cVar = this.b;
        switch (b) {
            case 0:
                un4 un4Var = l6cVar.f;
                un4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                un4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                un4Var.invalidate();
                break;
            default:
                l6cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l6cVar.h();
                break;
        }
    }
}
