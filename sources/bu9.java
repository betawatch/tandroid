// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu9 b;

    public /* synthetic */ bu9(eu9 eu9Var, byte b) {
        this.a = b;
        this.b = eu9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eu9 eu9Var = this.b;
        switch (b) {
            case 0:
                eu9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eu9Var.g();
                break;
            default:
                eu9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eu9Var.g();
                break;
        }
    }
}
