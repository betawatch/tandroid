// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jp4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np4 b;

    public /* synthetic */ jp4(np4 np4Var, byte b) {
        this.a = b;
        this.b = np4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                yt7.f(uic.t0).d(new sk4(this, (byte) 7));
                break;
            default:
                yt7.f(uic.t0).d(new sk4(this, (byte) 8));
                break;
        }
    }
}
