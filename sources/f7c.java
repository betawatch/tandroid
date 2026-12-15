// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f7c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g7c b;

    public /* synthetic */ f7c(g7c g7cVar, byte b) {
        this.a = b;
        this.b = g7cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g7c g7cVar = this.b;
        switch (b) {
            case 0:
                g7cVar.b.s.setVisibility(8);
                break;
            default:
                g7cVar.b.a.setVisibility(8);
                break;
        }
    }
}
