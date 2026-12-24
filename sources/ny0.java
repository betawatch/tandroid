// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ny0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py0 b;

    public /* synthetic */ ny0(py0 py0Var, byte b) {
        this.a = b;
        this.b = py0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        py0 py0Var = this.b;
        switch (b) {
            case 0:
                ry0 ry0Var = py0Var.H;
                ry0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ry0Var.b0();
                ry0Var.j0(ry0Var.b.getTranslationY());
                py0Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                py0Var.E = floatValue;
                ry0 ry0Var2 = py0Var.H;
                ry0Var2.b.setTranslationX(floatValue);
                ry0Var2.c.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                py0Var.E = floatValue2;
                ry0 ry0Var3 = py0Var.H;
                ry0Var3.b.setTranslationX(floatValue2);
                ry0Var3.c.invalidate();
                break;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ry0 ry0Var4 = py0Var.H;
                ry0Var4.Y.setAlpha(ry0Var4.n0 ? (int) (ry0Var4.o0 * floatValue3) : 0);
                break;
            default:
                ry0 ry0Var5 = py0Var.H;
                iy0 iy0Var = ry0Var5.c;
                if (iy0Var != null) {
                    iy0Var.invalidate();
                }
                ry0Var5.b0();
                break;
        }
    }
}
