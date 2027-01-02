// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ed0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ kd0 d;

    public ed0(kd0 kd0Var, float f, float f2, boolean z) {
        this.d = kd0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        sja sjaVar;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        kd0 kd0Var = this.d;
        kd0Var.Q = floatValue;
        float V1 = pm.V1(this.a, this.b, floatValue);
        sjaVar = ((e) kd0Var).simpleActionBar;
        sjaVar.setTitlesAlpha(kd0Var.Q);
        if (kd0Var.J && !this.c) {
            kd0Var.x0(false, 1.0f - kd0Var.Q);
        }
        kd0Var.r.setTranslationY(V1);
        kd0Var.y.setTranslationY(V1);
        kd0Var.fragmentView.invalidate();
    }
}
