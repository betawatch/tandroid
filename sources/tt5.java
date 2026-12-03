// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tt5 extends AnimatorListenerAdapter {
    public final /* synthetic */ am8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ t11 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ sf9 e;
    public final /* synthetic */ ut5 f;

    public tt5(ut5 ut5Var, am8 am8Var, float f, t11 t11Var, boolean z, sf9 sf9Var) {
        this.f = ut5Var;
        this.a = am8Var;
        this.b = f;
        this.c = t11Var;
        this.d = z;
        this.e = sf9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        xf9 xf9Var;
        ut5 ut5Var = this.f;
        ut5Var.x = null;
        i68 i68Var = new i68(new am8[]{this.a});
        yf9 yf9Var = ut5Var.a;
        int currentColor = yf9Var.getCurrentColor();
        float f = this.b * 1.0f;
        i68Var.c = currentColor;
        i68Var.d = f;
        t11 t11Var = this.c;
        i68Var.e = t11Var;
        t11Var.getClass();
        int currentColor2 = t11Var instanceof p11 ? -1 : yf9Var.getCurrentColor();
        l28 painting = yf9Var.getPainting();
        boolean z = this.d;
        painting.c(i68Var, currentColor2, z, null);
        if (z && (xf9Var = yf9Var.a) != null) {
            xf9Var.B();
        }
        sf9 sf9Var = this.e;
        if (sf9Var != null) {
            sf9Var.run();
        }
    }
}
