// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ha6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ka6 b;
    public final /* synthetic */ ja6 c;

    public /* synthetic */ ha6(ka6 ka6Var, ja6 ja6Var, byte b) {
        this.a = b;
        this.b = ka6Var;
        this.c = ja6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ja6 ja6Var = this.c;
        ka6 ka6Var = this.b;
        switch (b) {
            case 0:
                ja6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ka6Var.invalidate();
                break;
            default:
                ka6Var.getClass();
                ja6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ka6Var.invalidate();
                break;
        }
    }
}
