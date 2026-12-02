// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class qa9 extends AnimatorListenerAdapter {
    public final /* synthetic */ pa9 a;
    public final /* synthetic */ ra9 b;

    public qa9(ra9 ra9Var, pa9 pa9Var) {
        this.b = ra9Var;
        this.a = pa9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        pa9 pa9Var = this.a;
        pa9Var.setLayerType(0, null);
        this.b.d.removeView(pa9Var);
    }
}
