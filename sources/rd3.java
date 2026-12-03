// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class rd3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd3 b;

    public /* synthetic */ rd3(zd3 zd3Var, pd9 pd9Var, byte b) {
        this.a = b;
        this.b = zd3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zd3 zd3Var = this.b;
        switch (b) {
            case 0:
                zd3Var.Q();
                break;
            default:
                zd3Var.M();
                break;
        }
    }
}
