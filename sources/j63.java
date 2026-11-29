// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class j63 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l63 b;

    public /* synthetic */ j63(l63 l63Var, byte b) {
        this.a = b;
        this.b = l63Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l63 l63Var = this.b;
        switch (b) {
            case 0:
                l63Var.f();
                break;
            default:
                l63Var.a(false);
                l63Var.j = 0.0f;
                x69 x69Var = l63Var.n;
                x69Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                x69Var.setSkipDraw(false);
                l63Var.c.setVisibility(8);
                l63Var.f();
                break;
        }
    }
}
