// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pza implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sza b;

    public /* synthetic */ pza(sza szaVar, byte b) {
        this.a = b;
        this.b = szaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sza szaVar = this.b;
        switch (b) {
            case 0:
                szaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                szaVar.d(szaVar.b0);
                break;
            case 1:
                float x = m00.x((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                szaVar.A0 = x;
                FrameLayout frameLayout = szaVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(szaVar.A0);
                szaVar.invalidate();
                break;
            default:
                szaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                szaVar.d(szaVar.b0);
                break;
        }
    }
}
