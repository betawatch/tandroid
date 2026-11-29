// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ic0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ oc0 d;

    public ic0(oc0 oc0Var, float f, float f2, boolean z) {
        this.d = oc0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        a aVar;
        a aVar2;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        oc0 oc0Var = this.d;
        oc0Var.O = floatValue;
        float R1 = hm.R1(this.a, this.b, floatValue);
        aVar = ((e) oc0Var).actionBar;
        aVar.getTitleTextView().setAlpha(oc0Var.O);
        if (oc0Var.G && !this.c) {
            oc0Var.n0(false, 1.0f - oc0Var.O);
        }
        oc0Var.r.setTranslationY(R1);
        oc0Var.y.setTranslationY(R1);
        oc0Var.fragmentView.invalidate();
        aVar2 = ((e) oc0Var).actionBar;
        aVar2.invalidate();
    }
}
