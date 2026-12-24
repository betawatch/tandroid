// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class fid extends AnimatorListenerAdapter {
    public final /* synthetic */ a52 a;
    public final /* synthetic */ ofd b;
    public final /* synthetic */ gid c;

    public fid(gid gidVar, a52 a52Var, ofd ofdVar) {
        this.c = gidVar;
        this.a = a52Var;
        this.b = ofdVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.c.b();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.c.b();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        if (this.a != null) {
            cn.x1(this.b);
        }
    }
}
