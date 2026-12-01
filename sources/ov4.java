// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ov4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm0 b;

    public /* synthetic */ ov4(nm0 nm0Var, byte b) {
        this.a = b;
        this.b = nm0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nm0 nm0Var = this.b;
        switch (b) {
            case 0:
                ((yv4) nm0Var.c).invalidate();
                break;
            default:
                ((yv4) nm0Var.c).invalidate();
                break;
        }
    }
}
