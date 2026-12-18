// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u15 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co0 b;

    public /* synthetic */ u15(co0 co0Var, byte b) {
        this.a = b;
        this.b = co0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        co0 co0Var = this.b;
        switch (b) {
            case 0:
                ((e25) co0Var.c).invalidate();
                break;
            default:
                ((e25) co0Var.c).invalidate();
                break;
        }
    }
}
