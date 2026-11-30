// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dxa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gxa b;

    public /* synthetic */ dxa(gxa gxaVar, byte b) {
        this.a = b;
        this.b = gxaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gxa gxaVar = this.b;
        switch (b) {
            case 0:
                gxaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gxaVar.d(gxaVar.b0);
                break;
            case 1:
                float x = b00.x((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                gxaVar.A0 = x;
                FrameLayout frameLayout = gxaVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(gxaVar.A0);
                gxaVar.invalidate();
                break;
            default:
                gxaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gxaVar.d(gxaVar.b0);
                break;
        }
    }
}
