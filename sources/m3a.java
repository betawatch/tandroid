// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m3a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p3a b;

    public /* synthetic */ m3a(p3a p3aVar, byte b) {
        this.a = b;
        this.b = p3aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p3a p3aVar = this.b;
        switch (b) {
            case 0:
                p3aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p3aVar.W.i0.invalidate();
                break;
            case 1:
                p3aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p3aVar.W.i0.invalidate();
                break;
            default:
                p3aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p3aVar.W.i0.invalidate();
                break;
        }
    }
}
