// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class c73 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e73 b;

    public /* synthetic */ c73(e73 e73Var, byte b) {
        this.a = b;
        this.b = e73Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e73 e73Var = this.b;
        switch (b) {
            case 0:
                e73Var.f();
                break;
            default:
                e73Var.a(false);
                e73Var.j = 0.0f;
                s99 s99Var = e73Var.n;
                s99Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                s99Var.setSkipDraw(false);
                e73Var.c.setVisibility(8);
                e73Var.f();
                break;
        }
    }
}
