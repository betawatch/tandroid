// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h6c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j6c b;

    public /* synthetic */ h6c(j6c j6cVar, byte b) {
        this.a = b;
        this.b = j6cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j6c j6cVar = this.b;
        switch (b) {
            case 0:
                vn4 vn4Var = j6cVar.f;
                vn4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                vn4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                vn4Var.invalidate();
                break;
            default:
                j6cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j6cVar.h();
                break;
        }
    }
}
