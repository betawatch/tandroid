// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx0 b;

    public /* synthetic */ ux0(wx0 wx0Var, byte b) {
        this.a = b;
        this.b = wx0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wx0 wx0Var = this.b;
        switch (b) {
            case 0:
                yx0 yx0Var = wx0Var.H;
                yx0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                yx0Var.b0();
                yx0Var.j0(yx0Var.b.getTranslationY());
                wx0Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx0Var.E = floatValue;
                yx0 yx0Var2 = wx0Var.H;
                yx0Var2.b.setTranslationX(floatValue);
                yx0Var2.c.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx0Var.E = floatValue2;
                yx0 yx0Var3 = wx0Var.H;
                yx0Var3.b.setTranslationX(floatValue2);
                yx0Var3.c.invalidate();
                break;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx0 yx0Var4 = wx0Var.H;
                yx0Var4.Y.setAlpha(yx0Var4.n0 ? (int) (yx0Var4.o0 * floatValue3) : 0);
                break;
            default:
                yx0 yx0Var5 = wx0Var.H;
                px0 px0Var = yx0Var5.c;
                if (px0Var != null) {
                    px0Var.invalidate();
                }
                yx0Var5.b0();
                break;
        }
    }
}
