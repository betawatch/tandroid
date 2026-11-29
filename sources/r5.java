// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
        r6 r6Var;
        byte b = this.a;
        a aVar = this.b;
        switch (b) {
            case 0:
                j89 j89Var = aVar.f1;
                if (j89Var != null) {
                    j89Var.run();
                    break;
                }
                break;
            case 1:
                j89 j89Var2 = aVar.f1;
                if (j89Var2 != null) {
                    j89Var2.run();
                    break;
                }
                break;
            case 2:
                aVar.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.S0) {
                    float L = hm.L(23.0f);
                    float U1 = hm.U1(aVar.p0, hm.L(18.33f), hm.L(23.0f));
                    aVar.a.t(U1, L, L, U1);
                    aVar.invalidate();
                }
                if (aVar.Q0 && (r6Var = aVar.F) != null) {
                    r6Var.setTranslationX(-hm.R1(hm.L(10.0f), hm.L(5.0f), aVar.p0));
                }
                j89 j89Var3 = aVar.f1;
                if (j89Var3 != null) {
                    j89Var3.run();
                    break;
                }
                break;
            case 3:
                aVar.F1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.k();
                break;
            default:
                aVar.F1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.k();
                break;
        }
    }
}
