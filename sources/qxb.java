// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qxb extends AnimatorListenerAdapter {
    public final /* synthetic */ jyb a;

    public qxb(jyb jybVar) {
        this.a = jybVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        jyb jybVar = this.a;
        if (jybVar.Y0 == null) {
            jybVar.L0[0].setVisibility(4);
        }
    }
}
