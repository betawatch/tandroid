// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s66 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v66 b;
    public final /* synthetic */ u66 c;

    public /* synthetic */ s66(v66 v66Var, u66 u66Var, byte b) {
        this.a = b;
        this.b = v66Var;
        this.c = u66Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u66 u66Var = this.c;
        v66 v66Var = this.b;
        switch (b) {
            case 0:
                u66Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v66Var.invalidate();
                break;
            default:
                v66Var.getClass();
                u66Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v66Var.invalidate();
                break;
        }
    }
}
