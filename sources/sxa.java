// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class sxa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vxa b;

    public /* synthetic */ sxa(vxa vxaVar, byte b) {
        this.a = b;
        this.b = vxaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vxa vxaVar = this.b;
        switch (b) {
            case 0:
                vxaVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vxaVar.d(vxaVar.f0);
                break;
            case 1:
                float y = c50.y((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                vxaVar.E0 = y;
                FrameLayout frameLayout = vxaVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(vxaVar.E0);
                vxaVar.invalidate();
                break;
            default:
                vxaVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vxaVar.d(vxaVar.f0);
                break;
        }
    }
}
