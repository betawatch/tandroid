// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ib0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ob0 d;

    public ib0(ob0 ob0Var, float f, float f2, boolean z) {
        this.d = ob0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        a aVar;
        a aVar2;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ob0 ob0Var = this.d;
        ob0Var.O = floatValue;
        float S1 = hl.S1(this.a, this.b, floatValue);
        aVar = ((e) ob0Var).actionBar;
        aVar.getTitleTextView().setAlpha(ob0Var.O);
        if (ob0Var.G && !this.c) {
            ob0Var.m0(false, 1.0f - ob0Var.O);
        }
        ob0Var.r.setTranslationY(S1);
        ob0Var.y.setTranslationY(S1);
        ob0Var.fragmentView.invalidate();
        aVar2 = ((e) ob0Var).actionBar;
        aVar2.invalidate();
    }
}
