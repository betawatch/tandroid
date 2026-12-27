// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bu8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu8 b;

    public /* synthetic */ bu8(cu8 cu8Var, byte b) {
        this.a = b;
        this.b = cu8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cu8 cu8Var = this.b;
        switch (b) {
            case 0:
                cu8Var.h = false;
                cu8Var.a = cu8Var.c;
                cu8Var.invalidate();
                int i = cu8Var.N;
                if (i >= 0) {
                    cu8Var.b(i);
                    cu8Var.N = -1;
                    break;
                }
                break;
            default:
                cu8Var.n = false;
                cu8Var.h = false;
                cu8Var.invalidate();
                int i2 = cu8Var.N;
                if (i2 >= 0) {
                    cu8Var.b(i2);
                    cu8Var.N = -1;
                }
                cu8Var.a();
                break;
        }
    }
}
