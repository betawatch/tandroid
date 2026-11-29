// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lxa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oxa b;

    public /* synthetic */ lxa(oxa oxaVar, byte b) {
        this.a = b;
        this.b = oxaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        oxa oxaVar = this.b;
        switch (b) {
            case 0:
                oxaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oxaVar.d(oxaVar.b0);
                break;
            case 1:
                float x = b10.x((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                oxaVar.A0 = x;
                FrameLayout frameLayout = oxaVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(oxaVar.A0);
                oxaVar.invalidate();
                break;
            default:
                oxaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oxaVar.d(oxaVar.b0);
                break;
        }
    }
}
