// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
