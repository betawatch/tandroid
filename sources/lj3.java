// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lj3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ gk3 d;

    public lj3(gk3 gk3Var, float f, boolean z, float f2) {
        this.d = gk3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int S1 = (int) hl.S1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = S1 - this.a;
        this.a = S1;
        gk3 gk3Var = this.d;
        gk3Var.f0[0].a.scrollBy(0, i);
        View view = gk3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
