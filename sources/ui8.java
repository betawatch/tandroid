// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi8 b;

    public /* synthetic */ ui8(wi8 wi8Var, byte b) {
        this.a = b;
        this.b = wi8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wi8 wi8Var = this.b;
        switch (b) {
            case 0:
                wi8Var.getClass();
                wi8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wi8Var.invalidate();
                break;
            default:
                wi8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wi8Var.invalidate();
                break;
        }
    }
}
