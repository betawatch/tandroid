// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ojb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qjb b;

    public /* synthetic */ ojb(qjb qjbVar, byte b) {
        this.a = b;
        this.b = qjbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qjb qjbVar = this.b;
        switch (b) {
            case 0:
                gi0 gi0Var = qjbVar.b;
                gi0Var.setVisibility(4);
                gi0Var.N = false;
                gi0 gi0Var2 = qjbVar.c;
                gi0Var2.N = true;
                gi0Var.C0 = (byte) 0;
                gi0Var2.C0 = (byte) 0;
                Window window = qjbVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    break;
                }
                break;
            case 1:
                gi0 gi0Var3 = qjbVar.c;
                gi0Var3.setVisibility(4);
                gi0 gi0Var4 = qjbVar.b;
                gi0Var4.C0 = (byte) 0;
                gi0Var3.C0 = (byte) 0;
                gi0Var4.N = true;
                gi0Var3.N = false;
                if (gi0Var4 instanceof o8b) {
                    gi0Var4.y0 = false;
                    gi0Var4.d();
                } else {
                    gi0Var4.y0 = true;
                    gi0Var4.x((gi0Var4.K0 * gi0Var4.k0.k) - gi0.o1);
                    gi0Var4.c(true);
                    gi0Var4.invalidate();
                }
                Window window2 = qjbVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    break;
                }
                break;
            default:
                qjbVar.b.C0 = (byte) 0;
                qjbVar.e.setVisibility(8);
                break;
        }
    }
}
