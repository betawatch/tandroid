// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n53 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p53 b;

    public /* synthetic */ n53(p53 p53Var, byte b) {
        this.a = b;
        this.b = p53Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p53 p53Var = this.b;
        switch (b) {
            case 0:
                p53Var.f();
                break;
            default:
                p53Var.a(false);
                p53Var.j = 0.0f;
                w79 w79Var = p53Var.n;
                w79Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                w79Var.setSkipDraw(false);
                p53Var.c.setVisibility(8);
                p53Var.f();
                break;
        }
    }
}
