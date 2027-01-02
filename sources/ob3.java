// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ob3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb3 b;

    public /* synthetic */ ob3(wb3 wb3Var, z89 z89Var, byte b) {
        this.a = b;
        this.b = wb3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wb3 wb3Var = this.b;
        switch (b) {
            case 0:
                wb3Var.Q();
                break;
            default:
                wb3Var.M();
                break;
        }
    }
}
