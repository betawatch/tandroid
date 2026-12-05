// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pj2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pj2(Object obj, Object obj2, byte b) {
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
                tj2 tj2Var = (tj2) obj2;
                rj2 rj2Var = (rj2) obj;
                tj2.b(floatValue, rj2Var);
                tj2Var.a(floatValue, rj2Var, false);
                tj2Var.invalidateSelf();
                break;
            case 1:
                cbb cbbVar = (cbb) obj2;
                cbbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cbbVar.invalidate();
                ((o1a) obj).invalidate();
                break;
            default:
                ((mqc) obj2).E((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
