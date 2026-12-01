// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n7b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q7b b;

    public /* synthetic */ n7b(q7b q7bVar, byte b) {
        this.a = b;
        this.b = q7bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q7b q7bVar = this.b;
        switch (b) {
            case 0:
                q7bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q7bVar.invalidate();
                break;
            case 1:
                q7bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                q7bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q7bVar.invalidate();
                break;
        }
    }
}
