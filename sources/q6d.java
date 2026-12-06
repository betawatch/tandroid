// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q6d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r6d b;

    public /* synthetic */ q6d(r6d r6dVar, byte b) {
        this.a = b;
        this.b = r6dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r6d r6dVar = this.b;
        switch (b) {
            case 0:
                r6dVar.E = null;
                break;
            default:
                r6dVar.E = null;
                break;
        }
    }
}
