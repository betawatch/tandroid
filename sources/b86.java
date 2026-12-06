// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class b86 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e86 b;
    public final /* synthetic */ d86 c;

    public /* synthetic */ b86(e86 e86Var, d86 d86Var, byte b) {
        this.a = b;
        this.b = e86Var;
        this.c = d86Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d86 d86Var = this.c;
        e86 e86Var = this.b;
        switch (b) {
            case 0:
                d86Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e86Var.invalidate();
                break;
            default:
                e86Var.getClass();
                d86Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e86Var.invalidate();
                break;
        }
    }
}
