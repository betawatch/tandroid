// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c7c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e7c b;

    public /* synthetic */ c7c(e7c e7cVar, byte b) {
        this.a = b;
        this.b = e7cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e7c e7cVar = this.b;
        switch (b) {
            case 0:
                oo4 oo4Var = e7cVar.f;
                oo4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                oo4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                oo4Var.invalidate();
                break;
            default:
                e7cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e7cVar.h();
                break;
        }
    }
}
