// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pa b;
    public final /* synthetic */ s63 c;

    public /* synthetic */ oa(pa paVar, s63 s63Var, byte b) {
        this.a = b;
        this.b = paVar;
        this.c = s63Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s63 s63Var = this.c;
        pa paVar = this.b;
        switch (b) {
            case 0:
                paVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                s63Var.invalidate();
                break;
            default:
                paVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                s63Var.invalidate();
                break;
        }
    }
}
