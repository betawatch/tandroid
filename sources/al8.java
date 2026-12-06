// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class al8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl8 b;

    public /* synthetic */ al8(bl8 bl8Var, byte b) {
        this.a = b;
        this.b = bl8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bl8 bl8Var = this.b;
        switch (b) {
            case 0:
                bl8Var.h = false;
                bl8Var.a = bl8Var.c;
                bl8Var.invalidate();
                int i = bl8Var.K;
                if (i >= 0) {
                    bl8Var.b(i);
                    bl8Var.K = -1;
                    break;
                }
                break;
            default:
                bl8Var.n = false;
                bl8Var.h = false;
                bl8Var.invalidate();
                int i2 = bl8Var.K;
                if (i2 >= 0) {
                    bl8Var.b(i2);
                    bl8Var.K = -1;
                }
                bl8Var.a();
                break;
        }
    }
}
