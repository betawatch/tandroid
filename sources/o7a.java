// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class o7a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f8a b;

    public /* synthetic */ o7a(f8a f8aVar, byte b) {
        this.a = b;
        this.b = f8aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f8a f8aVar = this.b;
        switch (b) {
            case 0:
                f8aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                f8aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                f8aVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f8aVar.f.requestLayout();
                break;
            default:
                f8aVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v3b v3bVar = f8aVar.I;
                if (v3bVar.getTitleTextView() != null) {
                    v3bVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
