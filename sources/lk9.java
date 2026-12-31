// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class lk9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk9 b;

    public /* synthetic */ lk9(zk9 zk9Var, byte b) {
        this.a = b;
        this.b = zk9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zk9 zk9Var = this.b;
        switch (b) {
            case 0:
                zk9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zk9Var.I0();
                zk9Var.T.setTranslationX(pm.Y1(zk9Var.M, zk9Var.K[0] - zk9Var.L[0], 0));
                zk9Var.T.setTranslationY(pm.Y1(zk9Var.M, zk9Var.K[1] - zk9Var.L[1], 0));
                zk9Var.S.invalidate();
                break;
            default:
                zk9Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zk9Var.j0();
                break;
        }
    }
}
