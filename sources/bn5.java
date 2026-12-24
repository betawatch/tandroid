// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bn5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn5 b;

    public /* synthetic */ bn5(fn5 fn5Var, byte b) {
        this.a = b;
        this.b = fn5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fn5 fn5Var = this.b;
        switch (b) {
            case 0:
                fn5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fn5Var.i();
                dn5 dn5Var = fn5Var.a;
                if (dn5Var.getParent() != null) {
                    fn5Var.n.updateViewLayout(dn5Var, fn5Var.s);
                    break;
                }
                break;
            default:
                fn5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dn5 dn5Var2 = fn5Var.a;
                if (dn5Var2.getParent() != null) {
                    fn5Var.n.updateViewLayout(dn5Var2, fn5Var.s);
                    break;
                }
                break;
        }
    }
}
