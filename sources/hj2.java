// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hj2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hj2(Object obj, Object obj2, byte b) {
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
                lj2 lj2Var = (lj2) obj2;
                jj2 jj2Var = (jj2) obj;
                lj2.b(floatValue, jj2Var);
                lj2Var.a(floatValue, jj2Var, false);
                lj2Var.invalidateSelf();
                break;
            case 1:
                r6b r6bVar = (r6b) obj2;
                r6bVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r6bVar.invalidate();
                ((px9) obj).invalidate();
                break;
            default:
                ((xlc) obj2).G((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
