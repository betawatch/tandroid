// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ek3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ yk3 d;

    public ek3(yk3 yk3Var, float f, boolean z, float f2) {
        this.d = yk3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int S1 = (int) gl.S1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = S1 - this.a;
        this.a = S1;
        yk3 yk3Var = this.d;
        yk3Var.f0[0].a.scrollBy(0, i);
        View view = yk3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
