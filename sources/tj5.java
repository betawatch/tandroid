// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tj5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xj5 b;

    public /* synthetic */ tj5(xj5 xj5Var, byte b) {
        this.a = b;
        this.b = xj5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xj5 xj5Var = this.b;
        switch (b) {
            case 0:
                xj5Var.d = null;
                u65 u65Var = new u65(this, (byte) 19);
                xj5Var.e = u65Var;
                pm.i3(u65Var, xj5Var.w);
                break;
            default:
                xj5Var.setVisibility(4);
                xj5Var.c = null;
                xj5Var.d = null;
                break;
        }
    }
}
