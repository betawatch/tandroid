// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ed2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld2 b;

    public /* synthetic */ ed2(ld2 ld2Var, byte b) {
        this.a = b;
        this.b = ld2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ld2 ld2Var = this.b;
        switch (b) {
            case 0:
                ld2Var.T5.O0 = true;
                ld2Var.invalidate();
                break;
            default:
                ld2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
