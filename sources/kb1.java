// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class kb1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rb1 b;

    public /* synthetic */ kb1(rb1 rb1Var, byte b) {
        this.a = b;
        this.b = rb1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rb1 rb1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rb1Var.a0 = floatValue;
                rb1Var.b.setAlpha(1.0f - floatValue);
                if (rb1Var.Y == 3) {
                    rb1Var.c.setAlpha(1.0f - rb1Var.a0);
                }
                rb1Var.w.setAlpha(1.0f - rb1Var.a0);
                rb1Var.y = (rb1Var.a0 * 0.25f) + 0.5f;
                rb1Var.fragmentView.invalidate();
                break;
            default:
                rb1Var.w.invalidate();
                break;
        }
    }
}
