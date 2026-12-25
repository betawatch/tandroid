// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mgc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qgc b;

    public /* synthetic */ mgc(qgc qgcVar, byte b) {
        this.a = b;
        this.b = qgcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qgc qgcVar = this.b;
        switch (b) {
            case 0:
                qgcVar.w = 0;
                qgcVar.n.setVisibility(8);
                break;
            case 1:
                qgcVar.w = 0;
                break;
            default:
                qgcVar.J.setVisibility(8);
                break;
        }
    }
}
