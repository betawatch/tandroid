// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class he5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ me5 b;

    public /* synthetic */ he5(me5 me5Var, byte b) {
        this.a = b;
        this.b = me5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        me5 me5Var = this.b;
        switch (b) {
            case 0:
                me5Var.b.setVisibility(8);
                me5Var.F = false;
                me5Var.G = 0.0f;
                break;
            default:
                me5Var.e.setVisibility(8);
                break;
        }
    }
}
