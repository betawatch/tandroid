// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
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
                q7b q7bVar = (q7b) obj2;
                q7bVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q7bVar.invalidate();
                ((oy9) obj).invalidate();
                break;
            default:
                ((umc) obj2).G((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
