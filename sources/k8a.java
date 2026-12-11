// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k8a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n8a b;

    public /* synthetic */ k8a(n8a n8aVar, byte b) {
        this.a = b;
        this.b = n8aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n8a n8aVar = this.b;
        switch (b) {
            case 0:
                n8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n8aVar.W.i0.invalidate();
                break;
            case 1:
                n8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n8aVar.W.i0.invalidate();
                break;
            default:
                n8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n8aVar.W.i0.invalidate();
                break;
        }
    }
}
