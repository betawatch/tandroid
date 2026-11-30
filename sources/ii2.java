// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ii2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ii2(Object obj, Object obj2, byte b) {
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
                mi2 mi2Var = (mi2) obj2;
                ki2 ki2Var = (ki2) obj;
                mi2.b(floatValue, ki2Var);
                mi2Var.a(floatValue, ki2Var, false);
                mi2Var.invalidateSelf();
                break;
            case 1:
                k6b k6bVar = (k6b) obj2;
                k6bVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k6bVar.invalidate();
                ((hx9) obj).invalidate();
                break;
            default:
                ((mlc) obj2).G((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
