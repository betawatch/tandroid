// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh3 b;

    public /* synthetic */ ch3(mh3 mh3Var, byte b) {
        this.a = b;
        this.b = mh3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mh3 mh3Var = this.b;
        switch (b) {
            case 0:
                mh3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3Var.invalidate();
                break;
            case 1:
                mh3Var.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3Var.invalidate();
                break;
            default:
                mh3Var.z4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3Var.invalidate();
                break;
        }
    }
}
