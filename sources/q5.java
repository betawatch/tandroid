// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class q5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a b;

    public /* synthetic */ q5(a aVar, byte b) {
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
                um9 um9Var = aVar.i1;
                if (um9Var != null) {
                    um9Var.run();
                    break;
                }
                break;
            case 1:
                um9 um9Var2 = aVar.i1;
                if (um9Var2 != null) {
                    um9Var2.run();
                    break;
                }
                break;
            case 2:
                aVar.s0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.V0) {
                    float M = nm.M(23.0f);
                    float Y1 = nm.Y1(aVar.s0, nm.M(18.33f), nm.M(23.0f));
                    aVar.a.t(Y1, M, M, Y1);
                    aVar.invalidate();
                }
                if (aVar.T0 && (r6Var = aVar.I) != null) {
                    r6Var.setTranslationX(-nm.V1(nm.M(10.0f), nm.M(5.0f), aVar.s0));
                }
                um9 um9Var3 = aVar.i1;
                if (um9Var3 != null) {
                    um9Var3.run();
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
