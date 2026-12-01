// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n6c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p6c b;

    public /* synthetic */ n6c(p6c p6cVar, byte b) {
        this.a = b;
        this.b = p6cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p6c p6cVar = this.b;
        switch (b) {
            case 0:
                p6cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p6cVar.h();
                p6cVar.g();
                break;
            default:
                p6cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                p6cVar.h.invalidate();
                break;
        }
    }
}
