// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qc1 b;

    public /* synthetic */ jc1(qc1 qc1Var, byte b) {
        this.a = b;
        this.b = qc1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qc1 qc1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qc1Var.d0 = floatValue;
                qc1Var.b.setAlpha(1.0f - floatValue);
                if (qc1Var.b0 == 3) {
                    qc1Var.c.setAlpha(1.0f - qc1Var.d0);
                }
                qc1Var.w.setAlpha(1.0f - qc1Var.d0);
                qc1Var.y = (qc1Var.d0 * 0.25f) + 0.5f;
                qc1Var.fragmentView.invalidate();
                break;
            default:
                qc1Var.w.invalidate();
                break;
        }
    }
}
