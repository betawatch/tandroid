// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h6b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k6b b;

    public /* synthetic */ h6b(k6b k6bVar, byte b) {
        this.a = b;
        this.b = k6bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k6b k6bVar = this.b;
        switch (b) {
            case 0:
                k6bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k6bVar.d(k6bVar.c0);
                break;
            case 1:
                float y = o40.y((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                k6bVar.B0 = y;
                FrameLayout frameLayout = k6bVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(k6bVar.B0);
                k6bVar.invalidate();
                break;
            default:
                k6bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k6bVar.d(k6bVar.c0);
                break;
        }
    }
}
