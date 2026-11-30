// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class oja implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nka b;
    public final /* synthetic */ sla c;

    public /* synthetic */ oja(sla slaVar, nka nkaVar, byte b) {
        this.a = b;
        this.c = slaVar;
        this.b = nkaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nka nkaVar = this.b;
        sla slaVar = this.c;
        switch (b) {
            case 0:
                slaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nkaVar.h.invalidate();
                break;
            default:
                slaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nkaVar.h.invalidate();
                break;
        }
    }
}
