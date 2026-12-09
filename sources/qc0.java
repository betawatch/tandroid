// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        a aVar;
        a aVar2;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        wc0 wc0Var = this.d;
        wc0Var.O = floatValue;
        float U1 = bm.U1(this.a, this.b, floatValue);
        aVar = ((e) wc0Var).actionBar;
        aVar.getTitleTextView().setAlpha(wc0Var.O);
        if (wc0Var.G && !this.c) {
            wc0Var.n0(false, 1.0f - wc0Var.O);
        }
        wc0Var.r.setTranslationY(U1);
        wc0Var.y.setTranslationY(U1);
        wc0Var.fragmentView.invalidate();
        aVar2 = ((e) wc0Var).actionBar;
        aVar2.invalidate();
    }
}
