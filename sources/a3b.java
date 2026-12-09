// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a3b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;

    public /* synthetic */ a3b(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d3bVar.d(d3bVar.c0);
                break;
            case 1:
                float x = k10.x((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                d3bVar.B0 = x;
                FrameLayout frameLayout = d3bVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(d3bVar.B0);
                d3bVar.invalidate();
                break;
            default:
                d3bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d3bVar.d(d3bVar.c0);
                break;
        }
    }
}
