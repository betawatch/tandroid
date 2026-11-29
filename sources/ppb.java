// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ppb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qpb b;

    public /* synthetic */ ppb(qpb qpbVar, byte b) {
        this.a = b;
        this.b = qpbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qpb qpbVar = this.b;
        switch (b) {
            case 0:
                qpbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qpbVar.invalidate();
                break;
            case 1:
                qpbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qpbVar.invalidate();
                break;
            case 2:
                qpbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qpbVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qpbVar.s = floatValue;
                qpbVar.x = (int) ((qpbVar.h * floatValue) + 0.0f);
                qpbVar.invalidate();
                break;
            default:
                qpbVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qpbVar.y = qpbVar.r + ((int) Math.ceil((qpbVar.n - r0) * r4));
                qpbVar.invalidate();
                break;
        }
    }
}
