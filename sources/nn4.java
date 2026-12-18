// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ un4 b;

    public /* synthetic */ nn4(un4 un4Var, byte b) {
        this.a = b;
        this.b = un4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        un4 un4Var = this.b;
        switch (b) {
            case 0:
                un4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                un4Var.invalidate();
                break;
            default:
                un4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                un4Var.invalidate();
                break;
        }
    }
}
