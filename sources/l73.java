// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l73 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n73 b;

    public /* synthetic */ l73(n73 n73Var, byte b) {
        this.a = b;
        this.b = n73Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n73 n73Var = this.b;
        switch (b) {
            case 0:
                n73Var.f();
                break;
            default:
                n73Var.a(false);
                n73Var.j = 0.0f;
                nc9 nc9Var = n73Var.n;
                nc9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                nc9Var.setSkipDraw(false);
                n73Var.c.setVisibility(8);
                n73Var.f();
                break;
        }
    }
}
