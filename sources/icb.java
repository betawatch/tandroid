// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class icb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lcb b;

    public /* synthetic */ icb(lcb lcbVar, byte b) {
        this.a = b;
        this.b = lcbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lcb lcbVar = this.b;
        switch (b) {
            case 0:
                lcbVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lcbVar.d(lcbVar.f0);
                break;
            case 1:
                float y = y40.y((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                lcbVar.E0 = y;
                FrameLayout frameLayout = lcbVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(lcbVar.E0);
                lcbVar.invalidate();
                break;
            default:
                lcbVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lcbVar.d(lcbVar.f0);
                break;
        }
    }
}
