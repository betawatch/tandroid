// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                v8b v8bVar = (v8b) obj2;
                v8bVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v8bVar.invalidate();
                ((qz9) obj).invalidate();
                break;
            default:
                ((xnc) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
