// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class td8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf8 b;

    public /* synthetic */ td8(bf8 bf8Var, byte b) {
        this.a = b;
        this.b = bf8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        xd8 xd8Var;
        Runnable runnable;
        byte b = this.a;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                bf8Var.X2 = 0.0f;
                bf8Var.V2.setAlpha(1.0f);
                bf8Var.V2.setVisibility(8);
                bf8Var.V2.k();
                break;
            default:
                super.onAnimationEnd(animator);
                bf8Var.r2.e();
                bf8Var.l2 = bf8Var.S1;
                vd8 vd8Var = bf8Var.F1;
                if (vd8Var != null && (runnable = vd8Var.x) != null) {
                    runnable.run();
                    vd8Var.x = null;
                }
                if (bf8Var.o1 && !bf8Var.Z1) {
                    qkb qkbVar = ((hkb) bf8Var.u1).d;
                    if (qkbVar.y) {
                        qkbVar.y = false;
                        qkbVar.U();
                    }
                }
                if (!bf8Var.Z1 && (xd8Var = bf8Var.H2) != null) {
                    xd8Var.setVisibility(8);
                }
                bf8Var.z2 = true;
                bf8Var.invalidate();
                break;
        }
    }
}
