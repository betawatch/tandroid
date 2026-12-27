// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class im2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ im2(Object obj, Object obj2, byte b) {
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
                mm2 mm2Var = (mm2) obj2;
                km2 km2Var = (km2) obj;
                mm2.b(floatValue, km2Var);
                mm2Var.a(floatValue, km2Var, false);
                mm2Var.invalidateSelf();
                break;
            case 1:
                enb enbVar = (enb) obj2;
                enbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                enbVar.invalidate();
                ((tca) obj).invalidate();
                break;
            default:
                ((fpe) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
