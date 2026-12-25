// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class om2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ om2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sm2 sm2Var = (sm2) obj2;
                qm2 qm2Var = (qm2) obj;
                sm2.b(floatValue, qm2Var);
                sm2Var.a(floatValue, qm2Var, false);
                sm2Var.invalidateSelf();
                break;
            case 1:
                mmb mmbVar = (mmb) obj2;
                mmbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mmbVar.invalidate();
                ((bca) obj).invalidate();
                break;
            default:
                ((o4d) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
