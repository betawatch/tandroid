// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk5 b;

    public /* synthetic */ rk5(vk5 vk5Var, byte b) {
        this.a = b;
        this.b = vk5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vk5 vk5Var = this.b;
        switch (b) {
            case 0:
                vk5Var.d = null;
                dd5 dd5Var = new dd5(this, (byte) 11);
                vk5Var.e = dd5Var;
                ul.f3(dd5Var, vk5Var.w);
                break;
            default:
                vk5Var.setVisibility(4);
                vk5Var.c = null;
                vk5Var.d = null;
                break;
        }
    }
}
