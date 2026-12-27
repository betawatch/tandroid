// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qg6 b;
    public final /* synthetic */ pg6 c;

    public /* synthetic */ ng6(qg6 qg6Var, pg6 pg6Var, byte b) {
        this.a = b;
        this.b = qg6Var;
        this.c = pg6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pg6 pg6Var = this.c;
        qg6 qg6Var = this.b;
        switch (b) {
            case 0:
                pg6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qg6Var.invalidate();
                break;
            default:
                qg6Var.getClass();
                pg6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qg6Var.invalidate();
                break;
        }
    }
}
