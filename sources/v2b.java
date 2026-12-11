// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v2b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z2b b;

    public /* synthetic */ v2b(z2b z2bVar, byte b) {
        this.a = b;
        this.b = z2bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z2b z2bVar = this.b;
        switch (b) {
            case 0:
                z2bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z2bVar.d(z2bVar.c0);
                break;
            case 1:
                float x = j10.x((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                z2bVar.B0 = x;
                FrameLayout frameLayout = z2bVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(z2bVar.B0);
                z2bVar.invalidate();
                break;
            default:
                z2bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z2bVar.d(z2bVar.c0);
                break;
        }
    }
}
