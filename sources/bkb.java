// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bkb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ekb b;

    public /* synthetic */ bkb(ekb ekbVar, byte b) {
        this.a = b;
        this.b = ekbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ekb ekbVar = this.b;
        switch (b) {
            case 0:
                qkb qkbVar = ekbVar.m0;
                qkbVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qkbVar.V();
                break;
            default:
                qkb qkbVar2 = ekbVar.m0;
                qkbVar2.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qkbVar2.V();
                break;
        }
    }
}
