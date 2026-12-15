// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ ck3(om3 om3Var, float f, byte b) {
        this.a = b;
        this.b = om3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.g4(f, valueAnimator);
                break;
            default:
                om3Var.U3(f, valueAnimator);
                break;
        }
    }
}
