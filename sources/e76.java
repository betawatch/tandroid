// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class e76 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h76 b;
    public final /* synthetic */ g76 c;

    public /* synthetic */ e76(h76 h76Var, g76 g76Var, byte b) {
        this.a = b;
        this.b = h76Var;
        this.c = g76Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g76 g76Var = this.c;
        h76 h76Var = this.b;
        switch (b) {
            case 0:
                g76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h76Var.invalidate();
                break;
            default:
                h76Var.getClass();
                g76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h76Var.invalidate();
                break;
        }
    }
}
