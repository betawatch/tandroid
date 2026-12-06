// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class by9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hy9 b;

    public /* synthetic */ by9(hy9 hy9Var, byte b) {
        this.a = b;
        this.b = hy9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hy9 hy9Var = this.b;
        switch (b) {
            case 0:
                hy9Var.Y = null;
                break;
            case 1:
                hy9Var.V = null;
                break;
            default:
                hy9Var.p0 = null;
                break;
        }
    }
}
