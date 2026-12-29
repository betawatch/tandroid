// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a73 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c73 b;

    public /* synthetic */ a73(c73 c73Var, byte b) {
        this.a = b;
        this.b = c73Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c73 c73Var = this.b;
        switch (b) {
            case 0:
                c73Var.f();
                break;
            default:
                c73Var.a(false);
                c73Var.j = 0.0f;
                ne9 ne9Var = c73Var.n;
                ne9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                ne9Var.setSkipDraw(false);
                c73Var.c.setVisibility(8);
                c73Var.f();
                break;
        }
    }
}
