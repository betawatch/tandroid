// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl7 b;

    public /* synthetic */ uv1(nl7 nl7Var, byte b) {
        this.a = b;
        this.b = nl7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nl7 nl7Var = this.b;
        switch (b) {
            case 0:
                nl7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                nl7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                nl7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
