// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                pdb pdbVar = (pdb) obj2;
                pdbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pdbVar.invalidate();
                ((r3a) obj).invalidate();
                break;
            default:
                ((vsc) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
