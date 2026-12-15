// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mz9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d0a b;

    public /* synthetic */ mz9(d0a d0aVar, byte b) {
        this.a = b;
        this.b = d0aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d0a d0aVar = this.b;
        switch (b) {
            case 0:
                d0aVar.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                d0aVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                d0aVar.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d0aVar.f.requestLayout();
                break;
            default:
                d0aVar.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cva cvaVar = d0aVar.F;
                if (cvaVar.getTitleTextView() != null) {
                    cvaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
