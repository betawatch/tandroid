// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a b;

    public /* synthetic */ r5(a aVar, byte b) {
        this.a = b;
        this.b = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        s6 s6Var;
        byte b = this.a;
        a aVar = this.b;
        switch (b) {
            case 0:
                w0a w0aVar = aVar.i1;
                if (w0aVar != null) {
                    w0aVar.run();
                    break;
                }
                break;
            case 1:
                w0a w0aVar2 = aVar.i1;
                if (w0aVar2 != null) {
                    w0aVar2.run();
                    break;
                }
                break;
            case 2:
                aVar.s0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.V0) {
                    float M = cm.M(23.0f);
                    float X1 = cm.X1(aVar.s0, cm.M(18.33f), cm.M(23.0f));
                    aVar.a.t(X1, M, M, X1);
                    aVar.invalidate();
                }
                if (aVar.T0 && (s6Var = aVar.I) != null) {
                    s6Var.setTranslationX(-cm.U1(cm.M(10.0f), cm.M(5.0f), aVar.s0));
                }
                w0a w0aVar3 = aVar.i1;
                if (w0aVar3 != null) {
                    w0aVar3.run();
                    break;
                }
                break;
            case 3:
                aVar.J1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.m();
                break;
            default:
                aVar.J1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.m();
                break;
        }
    }
}
