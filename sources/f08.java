// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f08 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c18 b;

    public /* synthetic */ f08(c18 c18Var, byte b) {
        this.a = b;
        this.b = c18Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c18 c18Var = this.b;
        switch (b) {
            case 0:
                c18Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c18Var.m2();
                break;
            default:
                c18Var.v1();
                break;
        }
    }
}
