// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj4 b;

    public /* synthetic */ ej4(lj4 lj4Var, byte b) {
        this.a = b;
        this.b = lj4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lj4 lj4Var = this.b;
        switch (b) {
            case 0:
                lj4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lj4Var.invalidate();
                break;
            default:
                lj4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lj4Var.invalidate();
                break;
        }
    }
}
