// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz7 b;

    public /* synthetic */ sy7(pz7 pz7Var, byte b) {
        this.a = b;
        this.b = pz7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pz7 pz7Var = this.b;
        switch (b) {
            case 0:
                pz7Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pz7Var.m2();
                break;
            default:
                pz7Var.x1();
                break;
        }
    }
}
