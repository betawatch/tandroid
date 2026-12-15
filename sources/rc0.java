// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        cva cvaVar;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        xc0 xc0Var = this.d;
        xc0Var.N = floatValue;
        float U1 = bm.U1(this.a, this.b, floatValue);
        cvaVar = ((e) xc0Var).simpleActionBar;
        cvaVar.setTitlesAlpha(xc0Var.N);
        if (xc0Var.G && !this.c) {
            xc0Var.q0(false, 1.0f - xc0Var.N);
        }
        xc0Var.r.setTranslationY(U1);
        xc0Var.y.setTranslationY(U1);
        xc0Var.fragmentView.invalidate();
    }
}
