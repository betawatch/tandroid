// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class s73 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u73 b;

    public /* synthetic */ s73(u73 u73Var, byte b) {
        this.a = b;
        this.b = u73Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u73 u73Var = this.b;
        switch (b) {
            case 0:
                u73Var.f();
                break;
            default:
                u73Var.a(false);
                u73Var.j = 0.0f;
                hf9 hf9Var = u73Var.n;
                hf9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                hf9Var.setSkipDraw(false);
                u73Var.c.setVisibility(8);
                u73Var.f();
                break;
        }
    }
}
