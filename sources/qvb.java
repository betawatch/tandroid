// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class qvb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;

    public /* synthetic */ qvb(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                ewb ewbVar = svbVar.m0;
                ewbVar.b0 = 0.0f;
                ewbVar.V();
                break;
            default:
                ewb ewbVar2 = svbVar.m0;
                ewbVar2.a0 = 0.0f;
                ewbVar2.d0 = 0.0f;
                ewbVar2.V();
                break;
        }
    }
}
