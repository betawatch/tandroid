// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class l28 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m28 b;

    public /* synthetic */ l28(m28 m28Var, byte b) {
        this.a = b;
        this.b = m28Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m28 m28Var = this.b;
        switch (b) {
            case 0:
                m28Var.K = null;
                m28Var.f.f(new of7(this, (byte) 22));
                break;
            default:
                m28Var.f.f(new of7(this, (byte) 23));
                break;
        }
    }
}
