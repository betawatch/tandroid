// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class adb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ddb b;

    public /* synthetic */ adb(ddb ddbVar, byte b) {
        this.a = b;
        this.b = ddbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ddb ddbVar = this.b;
        switch (b) {
            case 0:
                ddbVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ddbVar.d(ddbVar.f0);
                break;
            case 1:
                float y = w50.y((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                ddbVar.E0 = y;
                FrameLayout frameLayout = ddbVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(ddbVar.E0);
                ddbVar.invalidate();
                break;
            default:
                ddbVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ddbVar.d(ddbVar.f0);
                break;
        }
    }
}
