// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ ph3(dk3 dk3Var, float f, byte b) {
        this.a = b;
        this.b = dk3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3Var.e4(f, valueAnimator);
                break;
            default:
                dk3Var.S3(f, valueAnimator);
                break;
        }
    }
}
