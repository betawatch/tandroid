// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a8d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b8d b;

    public /* synthetic */ a8d(b8d b8dVar, byte b) {
        this.a = b;
        this.b = b8dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b8d b8dVar = this.b;
        switch (b) {
            case 0:
                b8dVar.b.setVisibility(8);
                break;
            default:
                b8dVar.c.setVisibility(8);
                break;
        }
    }
}
