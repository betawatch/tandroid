// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r46 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u46 b;
    public final /* synthetic */ t46 c;

    public /* synthetic */ r46(u46 u46Var, t46 t46Var, byte b) {
        this.a = b;
        this.b = u46Var;
        this.c = t46Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t46 t46Var = this.c;
        u46 u46Var = this.b;
        switch (b) {
            case 0:
                t46Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u46Var.invalidate();
                break;
            default:
                u46Var.getClass();
                t46Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u46Var.invalidate();
                break;
        }
    }
}
