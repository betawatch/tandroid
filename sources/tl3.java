// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class tl3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ om3 d;

    public tl3(om3 om3Var, float f, boolean z, float f2) {
        this.d = om3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int V1 = (int) bm.V1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = V1 - this.a;
        this.a = V1;
        om3 om3Var = this.d;
        om3Var.f0[0].a.scrollBy(0, i);
        View view = om3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
