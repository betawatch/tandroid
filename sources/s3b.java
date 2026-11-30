// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s3b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u3b b;

    public /* synthetic */ s3b(u3b u3bVar, byte b) {
        this.a = b;
        this.b = u3bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u3b u3bVar = this.b;
        switch (b) {
            case 0:
                pf0 pf0Var = u3bVar.b;
                pf0Var.setVisibility(4);
                pf0Var.K = false;
                pf0 pf0Var2 = u3bVar.c;
                pf0Var2.K = true;
                pf0Var.z0 = (byte) 0;
                pf0Var2.z0 = (byte) 0;
                Window window = u3bVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    break;
                }
                break;
            case 1:
                pf0 pf0Var3 = u3bVar.c;
                pf0Var3.setVisibility(4);
                pf0 pf0Var4 = u3bVar.b;
                pf0Var4.z0 = (byte) 0;
                pf0Var3.z0 = (byte) 0;
                pf0Var4.K = true;
                pf0Var3.K = false;
                if (pf0Var4 instanceof vsa) {
                    pf0Var4.v0 = false;
                    pf0Var4.d();
                } else {
                    pf0Var4.v0 = true;
                    pf0Var4.x((pf0Var4.H0 * pf0Var4.h0.k) - pf0.l1);
                    pf0Var4.c(true);
                    pf0Var4.invalidate();
                }
                Window window2 = u3bVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    break;
                }
                break;
            default:
                u3bVar.b.z0 = (byte) 0;
                u3bVar.e.setVisibility(8);
                break;
        }
    }
}
