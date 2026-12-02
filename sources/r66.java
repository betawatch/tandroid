// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
