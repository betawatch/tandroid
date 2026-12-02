// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi8 b;

    public /* synthetic */ ui8(wi8 wi8Var, byte b) {
        this.a = b;
        this.b = wi8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wi8 wi8Var = this.b;
        switch (b) {
            case 0:
                wi8Var.getClass();
                wi8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wi8Var.invalidate();
                break;
            default:
                wi8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wi8Var.invalidate();
                break;
        }
    }
}
