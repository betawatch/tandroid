// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l4b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;

    public /* synthetic */ l4b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                p4bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p4bVar.d(p4bVar.c0);
                break;
            case 1:
                float y = o40.y((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                p4bVar.B0 = y;
                FrameLayout frameLayout = p4bVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(p4bVar.B0);
                p4bVar.invalidate();
                break;
            default:
                p4bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p4bVar.d(p4bVar.c0);
                break;
        }
    }
}
