// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vm3 b;

    public /* synthetic */ tm3(vm3 vm3Var, byte b) {
        this.a = b;
        this.b = vm3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vm3 vm3Var = this.b;
        switch (b) {
            case 0:
                vm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vm3Var.requestLayout();
                pv2 pv2Var = vm3Var.c;
                if (pv2Var != null) {
                    pv2Var.accept(Float.valueOf(vm3Var.a));
                    break;
                }
                break;
            default:
                vm3Var.getClass();
                vm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vm3Var.requestLayout();
                pv2 pv2Var2 = vm3Var.c;
                if (pv2Var2 != null) {
                    pv2Var2.accept(Float.valueOf(vm3Var.a));
                    break;
                }
                break;
        }
    }
}
