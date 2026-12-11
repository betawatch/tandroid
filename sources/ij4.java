// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj4 b;

    public /* synthetic */ ij4(pj4 pj4Var, byte b) {
        this.a = b;
        this.b = pj4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pj4 pj4Var = this.b;
        switch (b) {
            case 0:
                pj4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pj4Var.invalidate();
                break;
            default:
                pj4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pj4Var.invalidate();
                break;
        }
    }
}
