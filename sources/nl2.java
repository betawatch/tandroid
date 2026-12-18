// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nl2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nl2(Object obj, Object obj2, byte b) {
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
                rl2 rl2Var = (rl2) obj2;
                pl2 pl2Var = (pl2) obj;
                rl2.b(floatValue, pl2Var);
                rl2Var.a(floatValue, pl2Var, false);
                rl2Var.invalidateSelf();
                break;
            case 1:
                nlb nlbVar = (nlb) obj2;
                nlbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nlbVar.invalidate();
                ((nba) obj).invalidate();
                break;
            default:
                ((p3d) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
