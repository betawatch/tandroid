// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ls5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r b;

    public /* synthetic */ ls5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() * rVar.getMeasuredHeight() * 0.5f;
                rVar.z0 = floatValue;
                rVar.w.setTranslationY(floatValue + rVar.y0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rVar.B0 = floatValue2;
                bs9 bs9Var = rVar.Q;
                if (bs9Var != null) {
                    bs9Var.y(floatValue2);
                    break;
                }
                break;
        }
    }
}
