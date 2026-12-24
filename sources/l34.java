// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class l34 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ n54 c;

    public /* synthetic */ l34(n54 n54Var, boolean z, byte b) {
        this.a = b;
        this.c = n54Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n54 n54Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    n54Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    n54Var.E.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
