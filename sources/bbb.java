// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bbb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dbb b;

    public /* synthetic */ bbb(dbb dbbVar, byte b) {
        this.a = b;
        this.b = dbbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dbb dbbVar = this.b;
        switch (b) {
            case 0:
                nh0 nh0Var = dbbVar.b;
                nh0Var.setVisibility(4);
                nh0Var.N = false;
                nh0 nh0Var2 = dbbVar.c;
                nh0Var2.N = true;
                nh0Var.C0 = (byte) 0;
                nh0Var2.C0 = (byte) 0;
                Window window = dbbVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    break;
                }
                break;
            case 1:
                nh0 nh0Var3 = dbbVar.c;
                nh0Var3.setVisibility(4);
                nh0 nh0Var4 = dbbVar.b;
                nh0Var4.C0 = (byte) 0;
                nh0Var3.C0 = (byte) 0;
                nh0Var4.N = true;
                nh0Var3.N = false;
                if (nh0Var4 instanceof g0b) {
                    nh0Var4.y0 = false;
                    nh0Var4.d();
                } else {
                    nh0Var4.y0 = true;
                    nh0Var4.x((nh0Var4.K0 * nh0Var4.k0.k) - nh0.o1);
                    nh0Var4.c(true);
                    nh0Var4.invalidate();
                }
                Window window2 = dbbVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    break;
                }
                break;
            default:
                dbbVar.b.C0 = (byte) 0;
                dbbVar.e.setVisibility(8);
                break;
        }
    }
}
