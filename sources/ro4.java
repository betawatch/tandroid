// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zo4 b;

    public /* synthetic */ ro4(zo4 zo4Var, byte b) {
        this.a = b;
        this.b = zo4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zo4 zo4Var = this.b;
        switch (b) {
            case 0:
                zo4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zo4Var.invalidate();
                break;
            default:
                zo4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zo4Var.invalidate();
                break;
        }
    }
}
