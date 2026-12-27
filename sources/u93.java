// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u93 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w93 b;

    public /* synthetic */ u93(w93 w93Var, byte b) {
        this.a = b;
        this.b = w93Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w93 w93Var = this.b;
        switch (b) {
            case 0:
                w93Var.f();
                break;
            default:
                w93Var.a(false);
                w93Var.j = 0.0f;
                wk9 wk9Var = w93Var.n;
                wk9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                wk9Var.setSkipDraw(false);
                w93Var.c.setVisibility(8);
                w93Var.f();
                break;
        }
    }
}
