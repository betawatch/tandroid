// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ sn3(eq3 eq3Var, float f, byte b) {
        this.a = b;
        this.b = eq3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                eq3Var.n4(f, valueAnimator);
                break;
            default:
                eq3Var.b4(f, valueAnimator);
                break;
        }
    }
}
