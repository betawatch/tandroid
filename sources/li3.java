// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ li3(yk3 yk3Var, float f, byte b) {
        this.a = b;
        this.b = yk3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.f4(f, valueAnimator);
                break;
            default:
                yk3Var.T3(f, valueAnimator);
                break;
        }
    }
}
