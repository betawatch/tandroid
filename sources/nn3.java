// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ nn3(zp3 zp3Var, float f, byte b) {
        this.a = b;
        this.b = zp3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3Var.n4(f, valueAnimator);
                break;
            default:
                zp3Var.b4(f, valueAnimator);
                break;
        }
    }
}
