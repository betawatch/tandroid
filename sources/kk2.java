// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kk2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kk2(Object obj, Object obj2, byte b) {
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
                ok2 ok2Var = (ok2) obj2;
                mk2 mk2Var = (mk2) obj;
                ok2.b(floatValue, mk2Var);
                ok2Var.a(floatValue, mk2Var, false);
                ok2Var.invalidateSelf();
                break;
            case 1:
                qfb qfbVar = (qfb) obj2;
                qfbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qfbVar.invalidate();
                ((r5a) obj).invalidate();
                break;
            default:
                ((owc) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
