// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class i63 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k63 b;

    public /* synthetic */ i63(k63 k63Var, byte b) {
        this.a = b;
        this.b = k63Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k63 k63Var = this.b;
        switch (b) {
            case 0:
                k63Var.f();
                break;
            default:
                k63Var.a(false);
                k63Var.j = 0.0f;
                a99 a99Var = k63Var.n;
                a99Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                a99Var.setSkipDraw(false);
                k63Var.c.setVisibility(8);
                k63Var.f();
                break;
        }
    }
}
