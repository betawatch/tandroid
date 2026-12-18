// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a93 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c93 b;

    public /* synthetic */ a93(c93 c93Var, byte b) {
        this.a = b;
        this.b = c93Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c93 c93Var = this.b;
        switch (b) {
            case 0:
                c93Var.f();
                break;
            default:
                c93Var.a(false);
                c93Var.j = 0.0f;
                hk9 hk9Var = c93Var.n;
                hk9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                hk9Var.setSkipDraw(false);
                c93Var.c.setVisibility(8);
                c93Var.f();
                break;
        }
    }
}
