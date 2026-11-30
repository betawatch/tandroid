// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                j99 j99Var = aVar.f1;
                if (j99Var != null) {
                    j99Var.run();
                    break;
                }
                break;
            case 1:
                j99 j99Var2 = aVar.f1;
                if (j99Var2 != null) {
                    j99Var2.run();
                    break;
                }
                break;
            case 2:
                aVar.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.S0) {
                    float M = hl.M(23.0f);
                    float V1 = hl.V1(aVar.p0, hl.M(18.33f), hl.M(23.0f));
                    aVar.a.t(V1, M, M, V1);
                    aVar.invalidate();
                }
                if (aVar.Q0 && (r6Var = aVar.F) != null) {
                    r6Var.setTranslationX(-hl.S1(hl.M(10.0f), hl.M(5.0f), aVar.p0));
                }
                j99 j99Var3 = aVar.f1;
                if (j99Var3 != null) {
                    j99Var3.run();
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
