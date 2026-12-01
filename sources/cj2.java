// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class cj2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cj2(Object obj, Object obj2, byte b) {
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
                gj2 gj2Var = (gj2) obj2;
                ej2 ej2Var = (ej2) obj;
                gj2.b(floatValue, ej2Var);
                gj2Var.a(floatValue, ej2Var, false);
                gj2Var.invalidateSelf();
                break;
            case 1:
                w8b w8bVar = (w8b) obj2;
                w8bVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w8bVar.invalidate();
                ((rz9) obj).invalidate();
                break;
            default:
                ((boc) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
