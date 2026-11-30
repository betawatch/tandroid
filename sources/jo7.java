// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;

    public /* synthetic */ jo7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ep7Var.e1();
                break;
            default:
                ep7Var.G0();
                break;
        }
    }
}
