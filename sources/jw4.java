// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jw4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an0 b;

    public /* synthetic */ jw4(an0 an0Var, byte b) {
        this.a = b;
        this.b = an0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        an0 an0Var = this.b;
        switch (b) {
            case 0:
                ((tw4) an0Var.c).invalidate();
                break;
            default:
                ((tw4) an0Var.c).invalidate();
                break;
        }
    }
}
