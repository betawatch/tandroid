// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d7c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e7c b;

    public /* synthetic */ d7c(e7c e7cVar, byte b) {
        this.a = b;
        this.b = e7cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e7c e7cVar = this.b;
        switch (b) {
            case 0:
                e7cVar.b.s.setVisibility(8);
                break;
            default:
                e7cVar.b.a.setVisibility(8);
                break;
        }
    }
}
