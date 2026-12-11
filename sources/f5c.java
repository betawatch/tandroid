// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class f5c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j5c b;

    public /* synthetic */ f5c(j5c j5cVar, byte b) {
        this.a = b;
        this.b = j5cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j5c j5cVar = this.b;
        switch (b) {
            case 0:
                j5cVar.w = 0;
                j5cVar.n.setVisibility(8);
                break;
            case 1:
                j5cVar.w = 0;
                break;
            default:
                j5cVar.G.setVisibility(8);
                break;
        }
    }
}
