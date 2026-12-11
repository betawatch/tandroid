// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ oj3(am3 am3Var, float f, byte b) {
        this.a = b;
        this.b = am3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.g4(f, valueAnimator);
                break;
            default:
                am3Var.U3(f, valueAnimator);
                break;
        }
    }
}
