// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fb1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mb1 b;

    public /* synthetic */ fb1(mb1 mb1Var, byte b) {
        this.a = b;
        this.b = mb1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mb1 mb1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mb1Var.a0 = floatValue;
                mb1Var.b.setAlpha(1.0f - floatValue);
                if (mb1Var.Y == 3) {
                    mb1Var.c.setAlpha(1.0f - mb1Var.a0);
                }
                mb1Var.w.setAlpha(1.0f - mb1Var.a0);
                mb1Var.y = (mb1Var.a0 * 0.25f) + 0.5f;
                mb1Var.fragmentView.invalidate();
                break;
            default:
                mb1Var.w.invalidate();
                break;
        }
    }
}
