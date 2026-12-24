// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        dxa dxaVar;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        xc0 xc0Var = this.d;
        xc0Var.N = floatValue;
        float V1 = bm.V1(this.a, this.b, floatValue);
        dxaVar = ((e) xc0Var).simpleActionBar;
        dxaVar.setTitlesAlpha(xc0Var.N);
        if (xc0Var.G && !this.c) {
            xc0Var.q0(false, 1.0f - xc0Var.N);
        }
        xc0Var.r.setTranslationY(V1);
        xc0Var.y.setTranslationY(V1);
        xc0Var.fragmentView.invalidate();
    }
}
