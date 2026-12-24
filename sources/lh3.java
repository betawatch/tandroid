// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class lh3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th3 b;

    public /* synthetic */ lh3(th3 th3Var, vp9 vp9Var, byte b) {
        this.a = b;
        this.b = th3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        th3 th3Var = this.b;
        switch (b) {
            case 0:
                th3Var.Q();
                break;
            default:
                th3Var.M();
                break;
        }
    }
}
