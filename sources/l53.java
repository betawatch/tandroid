// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l53 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n53 b;

    public /* synthetic */ l53(n53 n53Var, byte b) {
        this.a = b;
        this.b = n53Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n53 n53Var = this.b;
        switch (b) {
            case 0:
                n53Var.f();
                break;
            default:
                n53Var.a(false);
                n53Var.j = 0.0f;
                c99 c99Var = n53Var.n;
                c99Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                c99Var.setSkipDraw(false);
                n53Var.c.setVisibility(8);
                n53Var.f();
                break;
        }
    }
}
