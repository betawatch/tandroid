// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f0a b;

    public /* synthetic */ oz9(f0a f0aVar, byte b) {
        this.a = b;
        this.b = f0aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f0a f0aVar = this.b;
        switch (b) {
            case 0:
                f0aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                f0aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                f0aVar.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f0aVar.f.requestLayout();
                break;
            default:
                f0aVar.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eva evaVar = f0aVar.F;
                if (evaVar.getTitleTextView() != null) {
                    evaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
