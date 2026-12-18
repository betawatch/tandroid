// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gz extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d42 b;

    public /* synthetic */ gz(d42 d42Var, byte b) {
        this.a = b;
        this.b = d42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        d42 d42Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = d42Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d42Var.y = null;
                    d42Var.H = (byte) 0;
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                AnimatorSet animatorSet2 = d42Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    d42Var.y = null;
                    d42Var.H = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        j7b j7bVar;
        byte b = this.a;
        d42 d42Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = d42Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d42Var.y = null;
                    d42Var.H = (byte) 0;
                    cm.f3(new b1(this, (byte) 29));
                }
                v18.e().k(v18.m1, 512);
                break;
            case 1:
                if (d42Var.D3 == animator) {
                    d42Var.D3 = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = d42Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (j7bVar = d42Var.U3) != null && !j7bVar.f) {
                    hq1 hq1Var = d42Var.W3;
                    d42Var.W3 = null;
                    if (hq1Var != null) {
                        hq1Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
