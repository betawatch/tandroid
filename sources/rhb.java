// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rhb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uhb b;

    public /* synthetic */ rhb(uhb uhbVar, byte b) {
        this.a = b;
        this.b = uhbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uhb uhbVar = this.b;
        switch (b) {
            case 0:
                gib gibVar = uhbVar.C0;
                gibVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gibVar.V();
                break;
            default:
                gib gibVar2 = uhbVar.C0;
                gibVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gibVar2.V();
                break;
        }
    }
}
