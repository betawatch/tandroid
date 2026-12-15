// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f0c extends AnimatorListenerAdapter {
    public final /* synthetic */ y0c a;

    public f0c(y0c y0cVar) {
        this.a = y0cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        y0c y0cVar = this.a;
        if (y0cVar.Y0 == null) {
            y0cVar.L0[0].setVisibility(4);
        }
    }
}
