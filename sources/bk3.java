// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bk3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ bk3(nm3 nm3Var, float f, byte b) {
        this.a = b;
        this.b = nm3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                nm3Var.g4(f, valueAnimator);
                break;
            default:
                nm3Var.U3(f, valueAnimator);
                break;
        }
    }
}
