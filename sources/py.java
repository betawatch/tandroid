// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class py implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy b;

    public /* synthetic */ py(sy syVar, byte b) {
        this.a = b;
        this.b = syVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sy syVar = this.b;
        switch (b) {
            case 0:
                syVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                syVar.c.invalidate();
                syVar.u();
                syVar.r();
                break;
            case 1:
                syVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                syVar.A();
                syVar.u();
                syVar.r();
                break;
            default:
                syVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!syVar.n) {
                    syVar.A();
                }
                syVar.u();
                syVar.r();
                break;
        }
    }
}
