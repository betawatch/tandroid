// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gl3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ am3 d;

    public gl3(am3 am3Var, float f, boolean z, float f2) {
        this.d = am3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int U1 = (int) am.U1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = U1 - this.a;
        this.a = U1;
        am3 am3Var = this.d;
        am3Var.f0[0].a.scrollBy(0, i);
        View view = am3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
