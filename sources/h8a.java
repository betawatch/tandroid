// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h8a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y8a b;

    public /* synthetic */ h8a(y8a y8aVar, byte b) {
        this.a = b;
        this.b = y8aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y8a y8aVar = this.b;
        switch (b) {
            case 0:
                y8aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                y8aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                y8aVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y8aVar.f.requestLayout();
                break;
            default:
                y8aVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n4b n4bVar = y8aVar.I;
                if (n4bVar.getTitleTextView() != null) {
                    n4bVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
