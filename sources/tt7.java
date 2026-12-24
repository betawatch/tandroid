// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su7 b;

    public /* synthetic */ tt7(su7 su7Var, byte b) {
        this.a = b;
        this.b = su7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        su7 su7Var = this.b;
        switch (b) {
            case 0:
                su7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                su7Var.f2();
                break;
            default:
                su7Var.o1();
                break;
        }
    }
}
