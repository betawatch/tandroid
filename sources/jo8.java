// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jo8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ko8 b;

    public /* synthetic */ jo8(ko8 ko8Var, byte b) {
        this.a = b;
        this.b = ko8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ko8 ko8Var = this.b;
        switch (b) {
            case 0:
                ko8Var.h = false;
                ko8Var.a = ko8Var.c;
                ko8Var.invalidate();
                int i = ko8Var.N;
                if (i >= 0) {
                    ko8Var.b(i);
                    ko8Var.N = -1;
                    break;
                }
                break;
            default:
                ko8Var.n = false;
                ko8Var.h = false;
                ko8Var.invalidate();
                int i2 = ko8Var.N;
                if (i2 >= 0) {
                    ko8Var.b(i2);
                    ko8Var.N = -1;
                }
                ko8Var.a();
                break;
        }
    }
}
