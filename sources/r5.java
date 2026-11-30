// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                d89 d89Var = aVar.f1;
                if (d89Var != null) {
                    d89Var.run();
                    break;
                }
                break;
            case 1:
                d89 d89Var2 = aVar.f1;
                if (d89Var2 != null) {
                    d89Var2.run();
                    break;
                }
                break;
            case 2:
                aVar.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.S0) {
                    float M = gl.M(23.0f);
                    float V1 = gl.V1(aVar.p0, gl.M(18.33f), gl.M(23.0f));
                    aVar.a.t(V1, M, M, V1);
                    aVar.invalidate();
                }
                if (aVar.Q0 && (r6Var = aVar.F) != null) {
                    r6Var.setTranslationX(-gl.S1(gl.M(10.0f), gl.M(5.0f), aVar.p0));
                }
                d89 d89Var3 = aVar.f1;
                if (d89Var3 != null) {
                    d89Var3.run();
                    break;
                }
                break;
            case 3:
                aVar.F1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.j();
                break;
            default:
                aVar.F1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.j();
                break;
        }
    }
}
