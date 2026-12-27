// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cse extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ese b;

    public /* synthetic */ cse(ese eseVar, byte b) {
        this.a = b;
        this.b = eseVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ese eseVar = this.b;
        switch (b) {
            case 0:
                eseVar.r = 0;
                eseVar.invalidate();
                break;
            default:
                eseVar.s = 0;
                eseVar.invalidate();
                break;
        }
    }
}
