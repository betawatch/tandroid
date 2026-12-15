// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k4b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o4b b;

    public /* synthetic */ k4b(o4b o4bVar, byte b) {
        this.a = b;
        this.b = o4bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o4b o4bVar = this.b;
        switch (b) {
            case 0:
                o4bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o4bVar.d(o4bVar.c0);
                break;
            case 1:
                float y = o40.y((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                o4bVar.B0 = y;
                FrameLayout frameLayout = o4bVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(o4bVar.B0);
                o4bVar.invalidate();
                break;
            default:
                o4bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o4bVar.d(o4bVar.c0);
                break;
        }
    }
}
