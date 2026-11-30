// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn7 b;

    public /* synthetic */ gn7(zn7 zn7Var, byte b) {
        this.a = b;
        this.b = zn7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zn7 zn7Var = this.b;
        switch (b) {
            case 0:
                zn7Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn7Var.T0();
                break;
            default:
                zn7Var.z0();
                break;
        }
    }
}
