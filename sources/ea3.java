// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ea3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ga3 b;

    public /* synthetic */ ea3(ga3 ga3Var, byte b) {
        this.a = b;
        this.b = ga3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ga3 ga3Var = this.b;
        switch (b) {
            case 0:
                ga3Var.f();
                break;
            default:
                ga3Var.a(false);
                ga3Var.j = 0.0f;
                bm9 bm9Var = ga3Var.n;
                bm9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                bm9Var.setSkipDraw(false);
                ga3Var.c.setVisibility(8);
                ga3Var.f();
                break;
        }
    }
}
