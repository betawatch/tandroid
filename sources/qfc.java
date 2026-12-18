// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qfc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ufc b;

    public /* synthetic */ qfc(ufc ufcVar, byte b) {
        this.a = b;
        this.b = ufcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ufc ufcVar = this.b;
        switch (b) {
            case 0:
                ufcVar.w = 0;
                ufcVar.n.setVisibility(8);
                break;
            case 1:
                ufcVar.w = 0;
                break;
            default:
                ufcVar.J.setVisibility(8);
                break;
        }
    }
}
