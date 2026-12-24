// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz0 b;

    public /* synthetic */ qy0(sz0 sz0Var, byte b) {
        this.a = b;
        this.b = sz0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sz0 sz0Var = this.b;
        switch (b) {
            case 0:
                sz0Var.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sz0Var.h();
                break;
            default:
                sz0Var.I.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
