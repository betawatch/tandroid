// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
