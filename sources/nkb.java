// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nkb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pkb b;

    public /* synthetic */ nkb(pkb pkbVar, byte b) {
        this.a = b;
        this.b = pkbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pkb pkbVar = this.b;
        switch (b) {
            case 0:
                gi0 gi0Var = pkbVar.b;
                gi0Var.setVisibility(4);
                gi0Var.N = false;
                gi0 gi0Var2 = pkbVar.c;
                gi0Var2.N = true;
                gi0Var.C0 = (byte) 0;
                gi0Var2.C0 = (byte) 0;
                Window window = pkbVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    break;
                }
                break;
            case 1:
                gi0 gi0Var3 = pkbVar.c;
                gi0Var3.setVisibility(4);
                gi0 gi0Var4 = pkbVar.b;
                gi0Var4.C0 = (byte) 0;
                gi0Var3.C0 = (byte) 0;
                gi0Var4.N = true;
                gi0Var3.N = false;
                if (gi0Var4 instanceof n9b) {
                    gi0Var4.y0 = false;
                    gi0Var4.d();
                } else {
                    gi0Var4.y0 = true;
                    gi0Var4.x((gi0Var4.K0 * gi0Var4.k0.k) - gi0.o1);
                    gi0Var4.c(true);
                    gi0Var4.invalidate();
                }
                Window window2 = pkbVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    break;
                }
                break;
            default:
                pkbVar.b.C0 = (byte) 0;
                pkbVar.e.setVisibility(8);
                break;
        }
    }
}
