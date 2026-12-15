// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tl3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ nm3 d;

    public tl3(nm3 nm3Var, float f, boolean z, float f2) {
        this.d = nm3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int U1 = (int) bm.U1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = U1 - this.a;
        this.a = U1;
        nm3 nm3Var = this.d;
        nm3Var.f0[0].a.scrollBy(0, i);
        View view = nm3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
