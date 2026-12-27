// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ mn3(yp3 yp3Var, float f, byte b) {
        this.a = b;
        this.b = yp3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        yp3 yp3Var = this.b;
        switch (b) {
            case 0:
                yp3Var.n4(f, valueAnimator);
                break;
            default:
                yp3Var.b4(f, valueAnimator);
                break;
        }
    }
}
