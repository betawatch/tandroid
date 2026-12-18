// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ho3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ bp3 d;

    public ho3(bp3 bp3Var, float f, boolean z, float f2) {
        this.d = bp3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int U1 = (int) cm.U1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = U1 - this.a;
        this.a = U1;
        bp3 bp3Var = this.d;
        bp3Var.i0[0].a.scrollBy(0, i);
        View view = bp3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
