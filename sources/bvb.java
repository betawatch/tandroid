// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class bvb extends AnimatorListenerAdapter {
    public final /* synthetic */ uvb a;

    public bvb(uvb uvbVar) {
        this.a = uvbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        uvb uvbVar = this.a;
        if (uvbVar.Y0 == null) {
            uvbVar.L0[0].setVisibility(4);
        }
    }
}
