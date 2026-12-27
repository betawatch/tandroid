// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og6 b;
    public final /* synthetic */ ng6 c;

    public /* synthetic */ lg6(og6 og6Var, ng6 ng6Var, byte b) {
        this.a = b;
        this.b = og6Var;
        this.c = ng6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ng6 ng6Var = this.c;
        og6 og6Var = this.b;
        switch (b) {
            case 0:
                ng6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                og6Var.invalidate();
                break;
            default:
                og6Var.getClass();
                ng6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                og6Var.invalidate();
                break;
        }
    }
}
