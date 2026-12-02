// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class n76 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o76 b;
    public final /* synthetic */ p76 c;

    public /* synthetic */ n76(p76 p76Var, o76 o76Var, byte b) {
        this.a = b;
        this.c = p76Var;
        this.b = o76Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p76 p76Var = this.c;
        o76 o76Var = this.b;
        switch (b) {
            case 0:
                o76Var.f = null;
                p76Var.a();
                break;
            default:
                o76Var.f = null;
                p76Var.a();
                break;
        }
    }
}
