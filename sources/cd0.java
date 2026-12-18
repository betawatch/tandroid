// default package

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cd0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ id0 d;

    public cd0(id0 id0Var, float f, float f2, boolean z) {
        this.d = id0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        z2b z2bVar;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        id0 id0Var = this.d;
        id0Var.Q = floatValue;
        float U1 = cm.U1(this.a, this.b, floatValue);
        z2bVar = ((e) id0Var).simpleActionBar;
        z2bVar.setTitlesAlpha(id0Var.Q);
        if (id0Var.J && !this.c) {
            id0Var.w0(false, 1.0f - id0Var.Q);
        }
        id0Var.r.setTranslationY(U1);
        id0Var.y.setTranslationY(U1);
        id0Var.fragmentView.invalidate();
    }
}
