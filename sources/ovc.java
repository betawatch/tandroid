// default package

import android.animation.ValueAnimator;
import android.view.WindowManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ovc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rvc b;

    public /* synthetic */ ovc(rvc rvcVar, byte b) {
        this.a = b;
        this.b = rvcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rvc rvcVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = rvcVar.d;
                layoutParams.x = (int) floatValue;
                bm.Q3(rvcVar.c, rvcVar.a, layoutParams);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = rvcVar.d;
                layoutParams2.y = (int) floatValue2;
                bm.Q3(rvcVar.c, rvcVar.a, layoutParams2);
                break;
        }
    }
}
