// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa6 b;
    public final /* synthetic */ ra6 c;

    public /* synthetic */ pa6(sa6 sa6Var, ra6 ra6Var, byte b) {
        this.a = b;
        this.b = sa6Var;
        this.c = ra6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ra6 ra6Var = this.c;
        sa6 sa6Var = this.b;
        switch (b) {
            case 0:
                ra6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sa6Var.invalidate();
                break;
            default:
                sa6Var.getClass();
                ra6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sa6Var.invalidate();
                break;
        }
    }
}
