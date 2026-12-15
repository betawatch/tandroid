// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n4b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r4b b;

    public /* synthetic */ n4b(r4b r4bVar, byte b) {
        this.a = b;
        this.b = r4bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r4b r4bVar = this.b;
        switch (b) {
            case 0:
                r4bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r4bVar.d(r4bVar.c0);
                break;
            case 1:
                float y = o40.y((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                r4bVar.B0 = y;
                FrameLayout frameLayout = r4bVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(r4bVar.B0);
                r4bVar.invalidate();
                break;
            default:
                r4bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r4bVar.d(r4bVar.c0);
                break;
        }
    }
}
