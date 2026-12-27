// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on5 b;

    public /* synthetic */ ln5(on5 on5Var, byte b) {
        this.a = b;
        this.b = on5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        on5 on5Var = this.b;
        switch (b) {
            case 0:
                on5Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                on5Var.invalidate();
                break;
            default:
                on5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                on5Var.c = floatValue;
                nl5 nl5Var = on5Var.n0;
                nl5Var.t3.setAlpha(1.0f - floatValue);
                gk5 gk5Var = nl5Var.G1;
                gk5Var.setAlpha((1.0f - nl5Var.S3.c) * (gk5Var.getTag() != null ? 1.0f : 0.0f));
                nl5Var.u1(nl5Var.r2);
                on5Var.j();
                break;
        }
    }
}
