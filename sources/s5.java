// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a b;

    public /* synthetic */ s5(a aVar, byte b) {
        this.a = b;
        this.b = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        t6 t6Var;
        byte b = this.a;
        a aVar = this.b;
        switch (b) {
            case 0:
                jj9 jj9Var = aVar.i1;
                if (jj9Var != null) {
                    jj9Var.run();
                    break;
                }
                break;
            case 1:
                jj9 jj9Var2 = aVar.i1;
                if (jj9Var2 != null) {
                    jj9Var2.run();
                    break;
                }
                break;
            case 2:
                aVar.s0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.V0) {
                    float M = pm.M(23.0f);
                    float Y1 = pm.Y1(aVar.s0, pm.M(18.33f), pm.M(23.0f));
                    aVar.a.t(Y1, M, M, Y1);
                    aVar.invalidate();
                }
                if (aVar.T0 && (t6Var = aVar.I) != null) {
                    t6Var.setTranslationX(-pm.V1(pm.M(10.0f), pm.M(5.0f), aVar.s0));
                }
                jj9 jj9Var3 = aVar.i1;
                if (jj9Var3 != null) {
                    jj9Var3.run();
                    break;
                }
                break;
            case 3:
                aVar.J1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.o();
                break;
            default:
                aVar.J1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.o();
                break;
        }
    }
}
