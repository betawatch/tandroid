// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class eb1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb1 b;

    public /* synthetic */ eb1(lb1 lb1Var, byte b) {
        this.a = b;
        this.b = lb1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lb1 lb1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lb1Var.a0 = floatValue;
                lb1Var.b.setAlpha(1.0f - floatValue);
                if (lb1Var.Y == 3) {
                    lb1Var.c.setAlpha(1.0f - lb1Var.a0);
                }
                lb1Var.w.setAlpha(1.0f - lb1Var.a0);
                lb1Var.y = (lb1Var.a0 * 0.25f) + 0.5f;
                lb1Var.fragmentView.invalidate();
                break;
            default:
                lb1Var.w.invalidate();
                break;
        }
    }
}
