// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class dw4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn0 b;

    public /* synthetic */ dw4(wn0 wn0Var, byte b) {
        this.a = b;
        this.b = wn0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wn0 wn0Var = this.b;
        switch (b) {
            case 0:
                ((nw4) wn0Var.c).invalidate();
                break;
            default:
                ((nw4) wn0Var.c).invalidate();
                break;
        }
    }
}
