// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        v4b v4bVar;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ie0 ie0Var = this.d;
        ie0Var.Q = floatValue;
        float V1 = cn.V1(this.a, this.b, floatValue);
        v4bVar = ((e) ie0Var).simpleActionBar;
        v4bVar.setTitlesAlpha(ie0Var.Q);
        if (ie0Var.J && !this.c) {
            ie0Var.x0(false, 1.0f - ie0Var.Q);
        }
        ie0Var.r.setTranslationY(V1);
        ie0Var.y.setTranslationY(V1);
        ie0Var.fragmentView.invalidate();
    }
}
