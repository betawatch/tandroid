// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ji2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ji2(Object obj, Object obj2, byte b) {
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
                ni2 ni2Var = (ni2) obj2;
                li2 li2Var = (li2) obj;
                ni2.b(floatValue, li2Var);
                ni2Var.a(floatValue, li2Var, false);
                ni2Var.invalidateSelf();
                break;
            case 1:
                o6b o6bVar = (o6b) obj2;
                o6bVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o6bVar.invalidate();
                ((yy9) obj).invalidate();
                break;
            default:
                ((urf) obj2).D((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
