// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hm2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hm2(Object obj, Object obj2, byte b) {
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
                lm2 lm2Var = (lm2) obj2;
                jm2 jm2Var = (jm2) obj;
                lm2.b(floatValue, jm2Var);
                lm2Var.a(floatValue, jm2Var, false);
                lm2Var.invalidateSelf();
                break;
            case 1:
                fmb fmbVar = (fmb) obj2;
                fmbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fmbVar.invalidate();
                ((uba) obj).invalidate();
                break;
            default:
                ((qne) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
