// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za1 b;

    public /* synthetic */ sa1(za1 za1Var, byte b) {
        this.a = b;
        this.b = za1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        za1 za1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                za1Var.a0 = floatValue;
                za1Var.b.setAlpha(1.0f - floatValue);
                if (za1Var.Y == 3) {
                    za1Var.c.setAlpha(1.0f - za1Var.a0);
                }
                za1Var.w.setAlpha(1.0f - za1Var.a0);
                za1Var.y = (za1Var.a0 * 0.25f) + 0.5f;
                za1Var.fragmentView.invalidate();
                break;
            default:
                za1Var.w.invalidate();
                break;
        }
    }
}
