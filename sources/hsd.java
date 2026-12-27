// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hsd extends AnimatorListenerAdapter {
    public final /* synthetic */ atd a;

    public hsd(atd atdVar) {
        this.a = atdVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        atd atdVar = this.a;
        if (atdVar.b1 == null) {
            atdVar.O0[0].setVisibility(4);
        }
    }
}
