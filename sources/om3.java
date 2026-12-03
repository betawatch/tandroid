// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class om3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm3 b;

    public /* synthetic */ om3(qm3 qm3Var, byte b) {
        this.a = b;
        this.b = qm3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qm3 qm3Var = this.b;
        switch (b) {
            case 0:
                qm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qm3Var.requestLayout();
                mv2 mv2Var = qm3Var.c;
                if (mv2Var != null) {
                    mv2Var.accept(Float.valueOf(qm3Var.a));
                    break;
                }
                break;
            default:
                qm3Var.getClass();
                qm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qm3Var.requestLayout();
                mv2 mv2Var2 = qm3Var.c;
                if (mv2Var2 != null) {
                    mv2Var2.accept(Float.valueOf(qm3Var.a));
                    break;
                }
                break;
        }
    }
}
