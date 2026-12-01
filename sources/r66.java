// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r66 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u66 b;
    public final /* synthetic */ t66 c;

    public /* synthetic */ r66(u66 u66Var, t66 t66Var, byte b) {
        this.a = b;
        this.b = u66Var;
        this.c = t66Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t66 t66Var = this.c;
        u66 u66Var = this.b;
        switch (b) {
            case 0:
                t66Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u66Var.invalidate();
                break;
            default:
                u66Var.getClass();
                t66Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u66Var.invalidate();
                break;
        }
    }
}
