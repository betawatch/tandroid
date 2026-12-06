// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class uo4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap4 b;

    public /* synthetic */ uo4(ap4 ap4Var, byte b) {
        this.a = b;
        this.b = ap4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ap4 ap4Var = this.b;
        switch (b) {
            case 0:
                ap4Var.a.c(false, true);
                break;
            default:
                ap4Var.y = null;
                break;
        }
    }
}
