// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fc0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ lc0 d;

    public fc0(lc0 lc0Var, float f, float f2, boolean z) {
        this.d = lc0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        a aVar;
        a aVar2;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        lc0 lc0Var = this.d;
        lc0Var.O = floatValue;
        float S1 = ol.S1(this.a, this.b, floatValue);
        aVar = ((e) lc0Var).actionBar;
        aVar.getTitleTextView().setAlpha(lc0Var.O);
        if (lc0Var.G && !this.c) {
            lc0Var.n0(false, 1.0f - lc0Var.O);
        }
        lc0Var.r.setTranslationY(S1);
        lc0Var.y.setTranslationY(S1);
        lc0Var.fragmentView.invalidate();
        aVar2 = ((e) lc0Var).actionBar;
        aVar2.invalidate();
    }
}
