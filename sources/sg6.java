// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg6 b;
    public final /* synthetic */ ug6 c;

    public /* synthetic */ sg6(vg6 vg6Var, ug6 ug6Var, byte b) {
        this.a = b;
        this.b = vg6Var;
        this.c = ug6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ug6 ug6Var = this.c;
        vg6 vg6Var = this.b;
        switch (b) {
            case 0:
                ug6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg6Var.invalidate();
                break;
            default:
                vg6Var.getClass();
                ug6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg6Var.invalidate();
                break;
        }
    }
}
