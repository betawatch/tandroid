// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class d5c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e5c b;

    public /* synthetic */ d5c(e5c e5cVar, byte b) {
        this.a = b;
        this.b = e5cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e5c e5cVar = this.b;
        switch (b) {
            case 0:
                e5cVar.b.s.setVisibility(8);
                break;
            default:
                e5cVar.b.a.setVisibility(8);
                break;
        }
    }
}
