// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ fj3(sl3 sl3Var, float f, byte b) {
        this.a = b;
        this.b = sl3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                sl3Var.f4(f, valueAnimator);
                break;
            default:
                sl3Var.T3(f, valueAnimator);
                break;
        }
    }
}
