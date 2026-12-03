// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i0b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l0b b;

    public /* synthetic */ i0b(l0b l0bVar, byte b) {
        this.a = b;
        this.b = l0bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l0b l0bVar = this.b;
        switch (b) {
            case 0:
                l0bVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l0bVar.d(l0bVar.b0);
                break;
            case 1:
                float x = z00.x((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                l0bVar.A0 = x;
                FrameLayout frameLayout = l0bVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(l0bVar.A0);
                l0bVar.invalidate();
                break;
            default:
                l0bVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l0bVar.d(l0bVar.b0);
                break;
        }
    }
}
