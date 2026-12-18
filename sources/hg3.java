// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hg3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg3 b;

    public /* synthetic */ hg3(pg3 pg3Var, co9 co9Var, byte b) {
        this.a = b;
        this.b = pg3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pg3 pg3Var = this.b;
        switch (b) {
            case 0:
                pg3Var.Q();
                break;
            default:
                pg3Var.M();
                break;
        }
    }
}
