// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                o9b o9bVar = (o9b) obj2;
                o9bVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o9bVar.invalidate();
                ((g0a) obj).invalidate();
                break;
            default:
                ((voc) obj2).E((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
