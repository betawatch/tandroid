// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ty4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co0 b;

    public /* synthetic */ ty4(co0 co0Var, byte b) {
        this.a = b;
        this.b = co0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        co0 co0Var = this.b;
        switch (b) {
            case 0:
                ((dz4) co0Var.c).invalidate();
                break;
            default:
                ((dz4) co0Var.c).invalidate();
                break;
        }
    }
}
