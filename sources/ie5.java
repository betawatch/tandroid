// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ie5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ me5 b;

    public /* synthetic */ ie5(me5 me5Var, byte b) {
        this.a = b;
        this.b = me5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        me5 me5Var = this.b;
        switch (b) {
            case 0:
                me5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                me5Var.i();
                ke5 ke5Var = me5Var.a;
                if (ke5Var.getParent() != null) {
                    me5Var.n.updateViewLayout(ke5Var, me5Var.s);
                    break;
                }
                break;
            default:
                me5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ke5 ke5Var2 = me5Var.a;
                if (ke5Var2.getParent() != null) {
                    me5Var.n.updateViewLayout(ke5Var2, me5Var.s);
                    break;
                }
                break;
        }
    }
}
