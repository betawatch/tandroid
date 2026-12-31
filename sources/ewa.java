// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ewa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xw7 b;
    public final /* synthetic */ zxa c;

    /* JADX WARN: Multi-variable type inference failed */
    public ewa(zxa zxaVar, int i, xw7 xw7Var) {
        this.c = zxaVar;
        this.a = i;
        this.b = xw7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        zxa zxaVar = this.c;
        zxaVar.P1();
        kwa kwaVar = zxaVar.a2;
        byte b = this.a;
        kwaVar.setVisibility(b == 0 ? 0 : 8);
        zxaVar.p2.setVisibility(b == 1 ? 0 : 8);
        zxaVar.y2.setVisibility(b == 2 ? 0 : 8);
        zxaVar.A2.setVisibility(b == 3 ? 0 : 8);
        zxaVar.G2();
        zxaVar.d3 = null;
        xw7 xw7Var = this.b;
        if (xw7Var != null) {
            xw7Var.run();
        }
    }
}
