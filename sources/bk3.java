// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bk3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ bk3(om3 om3Var, float f, byte b) {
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
