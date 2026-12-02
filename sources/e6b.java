// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class e6b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g6b b;

    public /* synthetic */ e6b(g6b g6bVar, byte b) {
        this.a = b;
        this.b = g6bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g6b g6bVar = this.b;
        switch (b) {
            case 0:
                zf0 zf0Var = g6bVar.b;
                zf0Var.setVisibility(4);
                zf0Var.K = false;
                zf0 zf0Var2 = g6bVar.c;
                zf0Var2.K = true;
                zf0Var.z0 = (byte) 0;
                zf0Var2.z0 = (byte) 0;
                Window window = g6bVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    break;
                }
                break;
            case 1:
                zf0 zf0Var3 = g6bVar.c;
                zf0Var3.setVisibility(4);
                zf0 zf0Var4 = g6bVar.b;
                zf0Var4.z0 = (byte) 0;
                zf0Var3.z0 = (byte) 0;
                zf0Var4.K = true;
                zf0Var3.K = false;
                if (zf0Var4 instanceof iva) {
                    zf0Var4.v0 = false;
                    zf0Var4.d();
                } else {
                    zf0Var4.v0 = true;
                    zf0Var4.x((zf0Var4.H0 * zf0Var4.h0.k) - zf0.l1);
                    zf0Var4.c(true);
                    zf0Var4.invalidate();
                }
                Window window2 = g6bVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    break;
                }
                break;
            default:
                g6bVar.b.z0 = (byte) 0;
                g6bVar.e.setVisibility(8);
                break;
        }
    }
}
