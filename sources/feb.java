// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class feb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ieb b;

    public /* synthetic */ feb(ieb iebVar, byte b) {
        this.a = b;
        this.b = iebVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ieb iebVar = this.b;
        switch (b) {
            case 0:
                iebVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iebVar.d(iebVar.f0);
                break;
            case 1:
                float y = y50.y((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                iebVar.E0 = y;
                FrameLayout frameLayout = iebVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(iebVar.E0);
                iebVar.invalidate();
                break;
            default:
                iebVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iebVar.d(iebVar.f0);
                break;
        }
    }
}
