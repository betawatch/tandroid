// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                vdb vdbVar = (vdb) obj2;
                vdbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vdbVar.invalidate();
                ((x3a) obj).invalidate();
                break;
            default:
                ((htc) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
