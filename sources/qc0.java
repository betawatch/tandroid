// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qc0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ wc0 d;

    public qc0(wc0 wc0Var, float f, float f2, boolean z) {
        this.d = wc0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        qta qtaVar;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        wc0 wc0Var = this.d;
        wc0Var.N = floatValue;
        float U1 = am.U1(this.a, this.b, floatValue);
        qtaVar = ((e) wc0Var).simpleActionBar;
        qtaVar.setTitlesAlpha(wc0Var.N);
        if (wc0Var.G && !this.c) {
            wc0Var.q0(false, 1.0f - wc0Var.N);
        }
        wc0Var.r.setTranslationY(U1);
        wc0Var.y.setTranslationY(U1);
        wc0Var.fragmentView.invalidate();
    }
}
