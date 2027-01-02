// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nh2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nh2(Object obj, Object obj2, byte b) {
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
                rh2 rh2Var = (rh2) obj2;
                ph2 ph2Var = (ph2) obj;
                rh2.b(floatValue, ph2Var);
                rh2Var.a(floatValue, ph2Var, false);
                rh2Var.invalidateSelf();
                break;
            case 1:
                o1b o1bVar = (o1b) obj2;
                o1bVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o1bVar.invalidate();
                ((qu9) obj).invalidate();
                break;
            default:
                ((srf) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
