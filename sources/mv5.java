// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mv5 extends AnimatorListenerAdapter {
    public final /* synthetic */ mo8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ e21 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ di9 e;
    public final /* synthetic */ nv5 f;

    public mv5(nv5 nv5Var, mo8 mo8Var, float f, e21 e21Var, boolean z, di9 di9Var) {
        this.f = nv5Var;
        this.a = mo8Var;
        this.b = f;
        this.c = e21Var;
        this.d = z;
        this.e = di9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ii9 ii9Var;
        nv5 nv5Var = this.f;
        nv5Var.x = null;
        u88 u88Var = new u88(new mo8[]{this.a});
        ji9 ji9Var = nv5Var.a;
        int currentColor = ji9Var.getCurrentColor();
        float f = this.b * 1.0f;
        u88Var.c = currentColor;
        u88Var.d = f;
        e21 e21Var = this.c;
        u88Var.e = e21Var;
        e21Var.getClass();
        int currentColor2 = e21Var instanceof a21 ? -1 : ji9Var.getCurrentColor();
        x48 painting = ji9Var.getPainting();
        boolean z = this.d;
        painting.c(u88Var, currentColor2, z, null);
        if (z && (ii9Var = ji9Var.a) != null) {
            ii9Var.K();
        }
        di9 di9Var = this.e;
        if (di9Var != null) {
            di9Var.run();
        }
    }
}
