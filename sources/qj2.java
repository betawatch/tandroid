// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qj2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qj2(Object obj, Object obj2, byte b) {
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
                uj2 uj2Var = (uj2) obj2;
                sj2 sj2Var = (sj2) obj;
                uj2.b(floatValue, sj2Var);
                uj2Var.a(floatValue, sj2Var, false);
                uj2Var.invalidateSelf();
                break;
            case 1:
                p9b p9bVar = (p9b) obj2;
                p9bVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p9bVar.invalidate();
                ((h0a) obj).invalidate();
                break;
            default:
                ((woc) obj2).E((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
