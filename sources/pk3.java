// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pk3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ pk3(zm3 zm3Var, float f, byte b) {
        this.a = b;
        this.b = zm3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                zm3Var.n4(f, valueAnimator);
                break;
            default:
                zm3Var.b4(f, valueAnimator);
                break;
        }
    }
}
