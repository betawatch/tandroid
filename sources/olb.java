// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class olb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ plb b;

    public /* synthetic */ olb(plb plbVar, byte b) {
        this.a = b;
        this.b = plbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        plb plbVar = this.b;
        switch (b) {
            case 0:
                plbVar.s.setVisibility(8);
                break;
            case 1:
                plbVar.s.setVisibility(8);
                break;
            default:
                plbVar.s.setVisibility(8);
                break;
        }
    }
}
