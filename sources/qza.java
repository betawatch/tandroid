// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qza implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tza b;

    public /* synthetic */ qza(tza tzaVar, byte b) {
        this.a = b;
        this.b = tzaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tza tzaVar = this.b;
        switch (b) {
            case 0:
                tzaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tzaVar.d(tzaVar.b0);
                break;
            case 1:
                float x = m00.x((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                tzaVar.A0 = x;
                FrameLayout frameLayout = tzaVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(tzaVar.A0);
                tzaVar.invalidate();
                break;
            default:
                tzaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tzaVar.d(tzaVar.b0);
                break;
        }
    }
}
