// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g96 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j96 b;
    public final /* synthetic */ i96 c;

    public /* synthetic */ g96(j96 j96Var, i96 i96Var, byte b) {
        this.a = b;
        this.b = j96Var;
        this.c = i96Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i96 i96Var = this.c;
        j96 j96Var = this.b;
        switch (b) {
            case 0:
                i96Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j96Var.invalidate();
                break;
            default:
                j96Var.getClass();
                i96Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j96Var.invalidate();
                break;
        }
    }
}
