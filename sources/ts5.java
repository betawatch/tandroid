// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ts5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xs5 b;

    public /* synthetic */ ts5(xs5 xs5Var, byte b) {
        this.a = b;
        this.b = xs5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xs5 xs5Var = this.b;
        switch (b) {
            case 0:
                xs5Var.d = null;
                rb5 rb5Var = new rb5(this, (byte) 20);
                xs5Var.e = rb5Var;
                cn.h3(rb5Var, xs5Var.w);
                break;
            default:
                xs5Var.setVisibility(4);
                xs5Var.c = null;
                xs5Var.d = null;
                break;
        }
    }
}
