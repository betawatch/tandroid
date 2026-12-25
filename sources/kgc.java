// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kgc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lgc b;

    public /* synthetic */ kgc(lgc lgcVar, byte b) {
        this.a = b;
        this.b = lgcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lgc lgcVar = this.b;
        switch (b) {
            case 0:
                lgcVar.b.s.setVisibility(8);
                break;
            default:
                lgcVar.b.a.setVisibility(8);
                break;
        }
    }
}
