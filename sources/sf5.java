// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf5 b;

    public /* synthetic */ sf5(vf5 vf5Var, byte b) {
        this.a = b;
        this.b = vf5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vf5 vf5Var = this.b;
        switch (b) {
            case 0:
                vf5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf5Var.invalidate();
                break;
            default:
                vf5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf5Var.c = floatValue;
                td5 td5Var = vf5Var.k0;
                td5Var.q3.setAlpha(1.0f - floatValue);
                mc5 mc5Var = td5Var.D1;
                mc5Var.setAlpha((1.0f - td5Var.P3.c) * (mc5Var.getTag() != null ? 1.0f : 0.0f));
                td5Var.t1(td5Var.o2);
                vf5Var.j();
                break;
        }
    }
}
