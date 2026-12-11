// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kvc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mvc b;

    public /* synthetic */ kvc(mvc mvcVar, byte b) {
        this.a = b;
        this.b = mvcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mvc mvcVar = this.b;
        switch (b) {
            case 0:
                mvcVar.r = 0;
                mvcVar.invalidate();
                break;
            default:
                mvcVar.s = 0;
                mvcVar.invalidate();
                break;
        }
    }
}
