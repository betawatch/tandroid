// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ac3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ic3 b;

    public /* synthetic */ ac3(ic3 ic3Var, na9 na9Var, byte b) {
        this.a = b;
        this.b = ic3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ic3 ic3Var = this.b;
        switch (b) {
            case 0:
                ic3Var.Q();
                break;
            default:
                ic3Var.M();
                break;
        }
    }
}
