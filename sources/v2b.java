// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class v2b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y2b b;

    public /* synthetic */ v2b(y2b y2bVar, byte b) {
        this.a = b;
        this.b = y2bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y2b y2bVar = this.b;
        switch (b) {
            case 0:
                y2bVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y2bVar.d(y2bVar.f0);
                break;
            case 1:
                float y = h50.y((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                y2bVar.E0 = y;
                FrameLayout frameLayout = y2bVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(y2bVar.E0);
                y2bVar.invalidate();
                break;
            default:
                y2bVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y2bVar.d(y2bVar.f0);
                break;
        }
    }
}
