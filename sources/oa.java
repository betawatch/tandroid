// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
