// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bd1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id1 b;

    public /* synthetic */ bd1(id1 id1Var, byte b) {
        this.a = b;
        this.b = id1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        id1 id1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                id1Var.d0 = floatValue;
                id1Var.b.setAlpha(1.0f - floatValue);
                if (id1Var.b0 == 3) {
                    id1Var.c.setAlpha(1.0f - id1Var.d0);
                }
                id1Var.w.setAlpha(1.0f - id1Var.d0);
                id1Var.y = (id1Var.d0 * 0.25f) + 0.5f;
                id1Var.fragmentView.invalidate();
                break;
            default:
                id1Var.w.invalidate();
                break;
        }
    }
}
