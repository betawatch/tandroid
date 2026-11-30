// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v3c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3c b;

    public /* synthetic */ v3c(x3c x3cVar, byte b) {
        this.a = b;
        this.b = x3cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x3c x3cVar = this.b;
        switch (b) {
            case 0:
                sm4 sm4Var = x3cVar.f;
                sm4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                sm4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                sm4Var.invalidate();
                break;
            default:
                x3cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x3cVar.h();
                break;
        }
    }
}
