// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nqa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nra b;
    public final /* synthetic */ tsa c;

    public /* synthetic */ nqa(tsa tsaVar, nra nraVar, byte b) {
        this.a = b;
        this.c = tsaVar;
        this.b = nraVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nra nraVar = this.b;
        tsa tsaVar = this.c;
        switch (b) {
            case 0:
                tsaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nraVar.h.invalidate();
                break;
            default:
                tsaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nraVar.h.invalidate();
                break;
        }
    }
}
