// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg6 b;
    public final /* synthetic */ wg6 c;

    public /* synthetic */ ug6(xg6 xg6Var, wg6 wg6Var, byte b) {
        this.a = b;
        this.b = xg6Var;
        this.c = wg6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wg6 wg6Var = this.c;
        xg6 xg6Var = this.b;
        switch (b) {
            case 0:
                wg6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg6Var.invalidate();
                break;
            default:
                xg6Var.getClass();
                wg6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg6Var.invalidate();
                break;
        }
    }
}
