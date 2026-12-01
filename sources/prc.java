// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class prc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qrc b;

    public /* synthetic */ prc(qrc qrcVar, byte b) {
        this.a = b;
        this.b = qrcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qrc qrcVar = this.b;
        switch (b) {
            case 0:
                qrcVar.getClass();
                qrcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qrcVar.a(qrcVar.S, qrcVar.T);
                break;
            default:
                qrcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qrcVar.invalidate();
                break;
        }
    }
}
