// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ sh3(gk3 gk3Var, float f, byte b) {
        this.a = b;
        this.b = gk3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                gk3Var.e4(f, valueAnimator);
                break;
            default:
                gk3Var.S3(f, valueAnimator);
                break;
        }
    }
}
