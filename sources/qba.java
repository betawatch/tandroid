// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qba extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sba b;

    public /* synthetic */ qba(sba sbaVar, byte b) {
        this.a = b;
        this.b = sbaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sba sbaVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                sbaVar.H = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                sbaVar.H = null;
                break;
            default:
                super.onAnimationEnd(animator);
                sbaVar.M = 0.0f;
                sbaVar.H = null;
                sbaVar.L = false;
                sbaVar.d(true, false);
                break;
        }
    }
}
