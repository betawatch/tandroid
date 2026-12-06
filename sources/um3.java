// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class um3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vm3 b;

    public /* synthetic */ um3(vm3 vm3Var, byte b) {
        this.a = b;
        this.b = vm3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vm3 vm3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = vm3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == vm3Var.e) {
                    vm3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = vm3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == vm3Var.e) {
                    vm3Var.e = null;
                    break;
                }
                break;
        }
    }
}
