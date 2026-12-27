// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ae0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ge0 d;

    public ae0(ge0 ge0Var, float f, float f2, boolean z) {
        this.d = ge0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        o3b o3bVar;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ge0 ge0Var = this.d;
        ge0Var.Q = floatValue;
        float V1 = an.V1(this.a, this.b, floatValue);
        o3bVar = ((e) ge0Var).simpleActionBar;
        o3bVar.setTitlesAlpha(ge0Var.Q);
        if (ge0Var.J && !this.c) {
            ge0Var.x0(false, 1.0f - ge0Var.Q);
        }
        ge0Var.r.setTranslationY(V1);
        ge0Var.y.setTranslationY(V1);
        ge0Var.fragmentView.invalidate();
    }
}
