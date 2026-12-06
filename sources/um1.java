// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class um1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ km1 c;

    public /* synthetic */ um1(gw1 gw1Var, km1 km1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = km1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        km1 km1Var = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.Z9 = ul.M(30.0f) * floatValue;
                gw1Var.N7();
                km1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.Z9 = ul.M(30.0f) * floatValue2;
                gw1Var.N7();
                gw1Var.P7();
                km1Var.setAlpha(floatValue2);
                break;
        }
    }
}
