// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p4c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q4c b;

    public /* synthetic */ p4c(q4c q4cVar, byte b) {
        this.a = b;
        this.b = q4cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q4c q4cVar = this.b;
        switch (b) {
            case 0:
                q4cVar.b.s.setVisibility(8);
                break;
            default:
                q4cVar.b.a.setVisibility(8);
                break;
        }
    }
}
