// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kd0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ qd0 d;

    public kd0(qd0 qd0Var, float f, float f2, boolean z) {
        this.d = qd0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        gva gvaVar;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        qd0 qd0Var = this.d;
        qd0Var.Q = floatValue;
        float V1 = nm.V1(this.a, this.b, floatValue);
        gvaVar = ((e) qd0Var).simpleActionBar;
        gvaVar.setTitlesAlpha(qd0Var.Q);
        if (qd0Var.J && !this.c) {
            qd0Var.x0(false, 1.0f - qd0Var.Q);
        }
        qd0Var.r.setTranslationY(V1);
        qd0Var.y.setTranslationY(V1);
        qd0Var.fragmentView.invalidate();
    }
}
