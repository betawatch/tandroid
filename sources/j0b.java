// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j0b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m0b b;

    public /* synthetic */ j0b(m0b m0bVar, byte b) {
        this.a = b;
        this.b = m0bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m0b m0bVar = this.b;
        switch (b) {
            case 0:
                m0bVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m0bVar.d(m0bVar.b0);
                break;
            case 1:
                float x = a10.x((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                m0bVar.A0 = x;
                FrameLayout frameLayout = m0bVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(m0bVar.A0);
                m0bVar.invalidate();
                break;
            default:
                m0bVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m0bVar.d(m0bVar.b0);
                break;
        }
    }
}
