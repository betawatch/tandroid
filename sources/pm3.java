// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ pm3(bp3 bp3Var, float f, byte b) {
        this.a = b;
        this.b = bp3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                bp3Var.n4(f, valueAnimator);
                break;
            default:
                bp3Var.b4(f, valueAnimator);
                break;
        }
    }
}
