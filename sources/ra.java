// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa b;
    public final /* synthetic */ p73 c;

    public /* synthetic */ ra(sa saVar, p73 p73Var, byte b) {
        this.a = b;
        this.b = saVar;
        this.c = p73Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p73 p73Var = this.c;
        sa saVar = this.b;
        switch (b) {
            case 0:
                saVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                p73Var.invalidate();
                break;
            default:
                saVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                p73Var.invalidate();
                break;
        }
    }
}
