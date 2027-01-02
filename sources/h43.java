// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h43 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j43 b;

    public /* synthetic */ h43(j43 j43Var, byte b) {
        this.a = b;
        this.b = j43Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j43 j43Var = this.b;
        switch (b) {
            case 0:
                j43Var.f();
                break;
            default:
                j43Var.a(false);
                j43Var.j = 0.0f;
                o59 o59Var = j43Var.n;
                o59Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                o59Var.setSkipDraw(false);
                j43Var.c.setVisibility(8);
                j43Var.f();
                break;
        }
    }
}
