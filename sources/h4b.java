// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h4b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l4b b;

    public /* synthetic */ h4b(l4b l4bVar, byte b) {
        this.a = b;
        this.b = l4bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l4b l4bVar = this.b;
        switch (b) {
            case 0:
                l4bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l4bVar.d(l4bVar.c0);
                break;
            case 1:
                float y = o40.y((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                l4bVar.B0 = y;
                FrameLayout frameLayout = l4bVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(l4bVar.B0);
                l4bVar.invalidate();
                break;
            default:
                l4bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l4bVar.d(l4bVar.c0);
                break;
        }
    }
}
