// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i9b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k9b b;

    public /* synthetic */ i9b(k9b k9bVar, byte b) {
        this.a = b;
        this.b = k9bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k9b k9bVar = this.b;
        switch (b) {
            case 0:
                nh0 nh0Var = k9bVar.b;
                nh0Var.setVisibility(4);
                nh0Var.N = false;
                nh0 nh0Var2 = k9bVar.c;
                nh0Var2.N = true;
                nh0Var.C0 = (byte) 0;
                nh0Var2.C0 = (byte) 0;
                Window window = k9bVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    break;
                }
                break;
            case 1:
                nh0 nh0Var3 = k9bVar.c;
                nh0Var3.setVisibility(4);
                nh0 nh0Var4 = k9bVar.b;
                nh0Var4.C0 = (byte) 0;
                nh0Var3.C0 = (byte) 0;
                nh0Var4.N = true;
                nh0Var3.N = false;
                if (nh0Var4 instanceof lya) {
                    nh0Var4.y0 = false;
                    nh0Var4.d();
                } else {
                    nh0Var4.y0 = true;
                    nh0Var4.x((nh0Var4.K0 * nh0Var4.k0.k) - nh0.o1);
                    nh0Var4.c(true);
                    nh0Var4.invalidate();
                }
                Window window2 = k9bVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    break;
                }
                break;
            default:
                k9bVar.b.C0 = (byte) 0;
                k9bVar.e.setVisibility(8);
                break;
        }
    }
}
