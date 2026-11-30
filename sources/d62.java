// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d62 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h62 b;

    public /* synthetic */ d62(h62 h62Var, byte b) {
        this.a = b;
        this.b = h62Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h62 h62Var = this.b;
        switch (b) {
            case 0:
                h62Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h62Var.invalidate();
                break;
            default:
                h62Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h62Var.invalidate();
                break;
        }
    }
}
