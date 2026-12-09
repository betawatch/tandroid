// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pb1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb1 b;

    public /* synthetic */ pb1(wb1 wb1Var, byte b) {
        this.a = b;
        this.b = wb1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wb1 wb1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wb1Var.a0 = floatValue;
                wb1Var.b.setAlpha(1.0f - floatValue);
                if (wb1Var.Y == 3) {
                    wb1Var.c.setAlpha(1.0f - wb1Var.a0);
                }
                wb1Var.w.setAlpha(1.0f - wb1Var.a0);
                wb1Var.y = (wb1Var.a0 * 0.25f) + 0.5f;
                wb1Var.fragmentView.invalidate();
                break;
            default:
                wb1Var.w.invalidate();
                break;
        }
    }
}
