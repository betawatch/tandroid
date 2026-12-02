// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
