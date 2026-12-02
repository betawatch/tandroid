// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class o24 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ r44 c;

    public /* synthetic */ o24(r44 r44Var, boolean z, byte b) {
        this.a = b;
        this.c = r44Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r44 r44Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    r44Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    r44Var.E.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
