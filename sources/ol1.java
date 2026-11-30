// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ fl1 c;

    public /* synthetic */ ol1(cv1 cv1Var, fl1 fl1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = fl1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fl1 fl1Var = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.Z9 = hl.M(30.0f) * floatValue;
                cv1Var.M7();
                fl1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.Z9 = hl.M(30.0f) * floatValue2;
                cv1Var.M7();
                cv1Var.O7();
                fl1Var.setAlpha(floatValue2);
                break;
        }
    }
}
