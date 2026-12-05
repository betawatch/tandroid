// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k8b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m8b b;

    public /* synthetic */ k8b(m8b m8bVar, byte b) {
        this.a = b;
        this.b = m8bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m8b m8bVar = this.b;
        switch (b) {
            case 0:
                ng0 ng0Var = m8bVar.b;
                ng0Var.setVisibility(4);
                ng0Var.K = false;
                ng0 ng0Var2 = m8bVar.c;
                ng0Var2.K = true;
                ng0Var.z0 = (byte) 0;
                ng0Var2.z0 = (byte) 0;
                Window window = m8bVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    break;
                }
                break;
            case 1:
                ng0 ng0Var3 = m8bVar.c;
                ng0Var3.setVisibility(4);
                ng0 ng0Var4 = m8bVar.b;
                ng0Var4.z0 = (byte) 0;
                ng0Var3.z0 = (byte) 0;
                ng0Var4.K = true;
                ng0Var3.K = false;
                if (ng0Var4 instanceof oxa) {
                    ng0Var4.v0 = false;
                    ng0Var4.d();
                } else {
                    ng0Var4.v0 = true;
                    ng0Var4.x((ng0Var4.H0 * ng0Var4.h0.k) - ng0.l1);
                    ng0Var4.c(true);
                    ng0Var4.invalidate();
                }
                Window window2 = m8bVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    break;
                }
                break;
            default:
                m8bVar.b.z0 = (byte) 0;
                m8bVar.e.setVisibility(8);
                break;
        }
    }
}
