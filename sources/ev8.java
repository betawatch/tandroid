// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv8 b;

    public /* synthetic */ ev8(gv8 gv8Var, byte b) {
        this.a = b;
        this.b = gv8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gv8 gv8Var = this.b;
        switch (b) {
            case 0:
                gv8Var.getClass();
                gv8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gv8Var.invalidate();
                break;
            default:
                gv8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gv8Var.invalidate();
                break;
        }
    }
}
