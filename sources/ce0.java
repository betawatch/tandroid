// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ce0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ie0 d;

    public ce0(ie0 ie0Var, float f, float f2, boolean z) {
        this.d = ie0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        v3b v3bVar;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ie0 ie0Var = this.d;
        ie0Var.Q = floatValue;
        float V1 = cn.V1(this.a, this.b, floatValue);
        v3bVar = ((e) ie0Var).simpleActionBar;
        v3bVar.setTitlesAlpha(ie0Var.Q);
        if (ie0Var.J && !this.c) {
            ie0Var.x0(false, 1.0f - ie0Var.Q);
        }
        ie0Var.r.setTranslationY(V1);
        ie0Var.y.setTranslationY(V1);
        ie0Var.fragmentView.invalidate();
    }
}
