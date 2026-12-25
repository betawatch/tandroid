// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class eia extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gia b;

    public /* synthetic */ eia(gia giaVar, byte b) {
        this.a = b;
        this.b = giaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gia giaVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                giaVar.K = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                giaVar.K = null;
                break;
            default:
                super.onAnimationEnd(animator);
                giaVar.P = 0.0f;
                giaVar.K = null;
                giaVar.O = false;
                giaVar.d(true, false);
                break;
        }
    }
}
