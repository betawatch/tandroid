// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hqa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gra b;
    public final /* synthetic */ nsa c;

    public /* synthetic */ hqa(nsa nsaVar, gra graVar, byte b) {
        this.a = b;
        this.c = nsaVar;
        this.b = graVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gra graVar = this.b;
        nsa nsaVar = this.c;
        switch (b) {
            case 0:
                nsaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                graVar.h.invalidate();
                break;
            default:
                nsaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                graVar.h.invalidate();
                break;
        }
    }
}
