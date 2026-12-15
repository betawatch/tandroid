// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rc0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ xc0 d;

    public rc0(xc0 xc0Var, float f, float f2, boolean z) {
        this.d = xc0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        yua yuaVar;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        xc0 xc0Var = this.d;
        xc0Var.N = floatValue;
        float U1 = bm.U1(this.a, this.b, floatValue);
        yuaVar = ((e) xc0Var).simpleActionBar;
        yuaVar.setTitlesAlpha(xc0Var.N);
        if (xc0Var.G && !this.c) {
            xc0Var.q0(false, 1.0f - xc0Var.N);
        }
        xc0Var.r.setTranslationY(U1);
        xc0Var.y.setTranslationY(U1);
        xc0Var.fragmentView.invalidate();
    }
}
