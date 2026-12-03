// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class b73 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d73 b;

    public /* synthetic */ b73(d73 d73Var, byte b) {
        this.a = b;
        this.b = d73Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d73 d73Var = this.b;
        switch (b) {
            case 0:
                d73Var.f();
                break;
            default:
                d73Var.a(false);
                d73Var.j = 0.0f;
                r99 r99Var = d73Var.n;
                r99Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                r99Var.setSkipDraw(false);
                d73Var.c.setVisibility(8);
                d73Var.f();
                break;
        }
    }
}
