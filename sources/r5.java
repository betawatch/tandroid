// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                jv9 jv9Var = aVar.f1;
                if (jv9Var != null) {
                    jv9Var.run();
                    break;
                }
                break;
            case 1:
                jv9 jv9Var2 = aVar.f1;
                if (jv9Var2 != null) {
                    jv9Var2.run();
                    break;
                }
                break;
            case 2:
                aVar.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.S0) {
                    float M = bm.M(23.0f);
                    float X1 = bm.X1(aVar.p0, bm.M(18.33f), bm.M(23.0f));
                    aVar.a.t(X1, M, M, X1);
                    aVar.invalidate();
                }
                if (aVar.Q0 && (s6Var = aVar.F) != null) {
                    s6Var.setTranslationX(-bm.U1(bm.M(10.0f), bm.M(5.0f), aVar.p0));
                }
                jv9 jv9Var3 = aVar.f1;
                if (jv9Var3 != null) {
                    jv9Var3.run();
                    break;
                }
                break;
            case 3:
                aVar.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.m();
                break;
            default:
                aVar.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.m();
                break;
        }
    }
}
