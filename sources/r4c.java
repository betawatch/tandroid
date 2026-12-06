// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class r4c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4c b;

    public /* synthetic */ r4c(v4c v4cVar, byte b) {
        this.a = b;
        this.b = v4cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v4c v4cVar = this.b;
        switch (b) {
            case 0:
                v4cVar.w = 0;
                v4cVar.n.setVisibility(8);
                break;
            case 1:
                v4cVar.w = 0;
                break;
            default:
                v4cVar.G.setVisibility(8);
                break;
        }
    }
}
