// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class i00 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a52 b;

    public /* synthetic */ i00(a52 a52Var, byte b) {
        this.a = b;
        this.b = a52Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = a52Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    a52Var.y = null;
                    a52Var.H = (byte) 0;
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                AnimatorSet animatorSet2 = a52Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    a52Var.y = null;
                    a52Var.H = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        g9b g9bVar;
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = a52Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    a52Var.y = null;
                    a52Var.H = (byte) 0;
                    cn.g3(new h00(this, (byte) 1));
                }
                j38.e().k(j38.m1, 512);
                break;
            case 1:
                if (a52Var.D3 == animator) {
                    a52Var.D3 = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = a52Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (g9bVar = a52Var.U3) != null && !g9bVar.f) {
                    jr1 jr1Var = a52Var.W3;
                    a52Var.W3 = null;
                    if (jr1Var != null) {
                        jr1Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
