// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                hy9 hy9Var = aVar.i1;
                if (hy9Var != null) {
                    hy9Var.run();
                    break;
                }
                break;
            case 1:
                hy9 hy9Var2 = aVar.i1;
                if (hy9Var2 != null) {
                    hy9Var2.run();
                    break;
                }
                break;
            case 2:
                aVar.s0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.V0) {
                    float M = cn.M(23.0f);
                    float Y1 = cn.Y1(aVar.s0, cn.M(18.33f), cn.M(23.0f));
                    aVar.a.t(Y1, M, M, Y1);
                    aVar.invalidate();
                }
                if (aVar.T0 && (s6Var = aVar.I) != null) {
                    s6Var.setTranslationX(-cn.V1(cn.M(10.0f), cn.M(5.0f), aVar.s0));
                }
                hy9 hy9Var3 = aVar.i1;
                if (hy9Var3 != null) {
                    hy9Var3.run();
                    break;
                }
                break;
            case 3:
                aVar.J1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.n();
                break;
            default:
                aVar.J1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.n();
                break;
        }
    }
}
