// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f7c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j7c b;

    public /* synthetic */ f7c(j7c j7cVar, byte b) {
        this.a = b;
        this.b = j7cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j7c j7cVar = this.b;
        switch (b) {
            case 0:
                j7cVar.w = 0;
                j7cVar.n.setVisibility(8);
                break;
            case 1:
                j7cVar.w = 0;
                break;
            default:
                j7cVar.G.setVisibility(8);
                break;
        }
    }
}
