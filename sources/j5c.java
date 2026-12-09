// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class j5c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k5c b;

    public /* synthetic */ j5c(k5c k5cVar, byte b) {
        this.a = b;
        this.b = k5cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k5c k5cVar = this.b;
        switch (b) {
            case 0:
                k5cVar.b.s.setVisibility(8);
                break;
            default:
                k5cVar.b.a.setVisibility(8);
                break;
        }
    }
}
