// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ pj3(bm3 bm3Var, float f, byte b) {
        this.a = b;
        this.b = bm3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                bm3Var.f4(f, valueAnimator);
                break;
            default:
                bm3Var.T3(f, valueAnimator);
                break;
        }
    }
}
