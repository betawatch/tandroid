// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c86 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d86 b;
    public final /* synthetic */ e86 c;

    public /* synthetic */ c86(e86 e86Var, d86 d86Var, byte b) {
        this.a = b;
        this.c = e86Var;
        this.b = d86Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e86 e86Var = this.c;
        d86 d86Var = this.b;
        switch (b) {
            case 0:
                d86Var.f = null;
                e86Var.a();
                break;
            default:
                d86Var.f = null;
                e86Var.a();
                break;
        }
    }
}
