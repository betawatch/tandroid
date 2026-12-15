// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kqa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kra b;
    public final /* synthetic */ qsa c;

    public /* synthetic */ kqa(qsa qsaVar, kra kraVar, byte b) {
        this.a = b;
        this.c = qsaVar;
        this.b = kraVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kra kraVar = this.b;
        qsa qsaVar = this.c;
        switch (b) {
            case 0:
                qsaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kraVar.h.invalidate();
                break;
            default:
                qsaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kraVar.h.invalidate();
                break;
        }
    }
}
