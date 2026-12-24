// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qm2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qm2(Object obj, Object obj2, byte b) {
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
                um2 um2Var = (um2) obj2;
                sm2 sm2Var = (sm2) obj;
                um2.b(floatValue, sm2Var);
                um2Var.a(floatValue, sm2Var, false);
                um2Var.invalidateSelf();
                break;
            case 1:
                lnb lnbVar = (lnb) obj2;
                lnbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lnbVar.invalidate();
                ((bda) obj).invalidate();
                break;
            default:
                ((z5d) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
