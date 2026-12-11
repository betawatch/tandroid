// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa b;
    public final /* synthetic */ t73 c;

    public /* synthetic */ ra(sa saVar, t73 t73Var, byte b) {
        this.a = b;
        this.b = saVar;
        this.c = t73Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t73 t73Var = this.c;
        sa saVar = this.b;
        switch (b) {
            case 0:
                saVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                t73Var.invalidate();
                break;
            default:
                saVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                t73Var.invalidate();
                break;
        }
    }
}
