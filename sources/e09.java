// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e09 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h09 b;

    public /* synthetic */ e09(h09 h09Var, byte b) {
        this.a = b;
        this.b = h09Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h09 h09Var = this.b;
        switch (b) {
            case 0:
                h09Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h09Var.c(true);
                break;
            default:
                h09Var.getClass();
                h09Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h09Var.c(true);
                break;
        }
    }
}
