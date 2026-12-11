// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class j73 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l73 b;

    public /* synthetic */ j73(l73 l73Var, byte b) {
        this.a = b;
        this.b = l73Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l73 l73Var = this.b;
        switch (b) {
            case 0:
                l73Var.f();
                break;
            default:
                l73Var.a(false);
                l73Var.j = 0.0f;
                ec9 ec9Var = l73Var.n;
                ec9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                ec9Var.setSkipDraw(false);
                l73Var.c.setVisibility(8);
                l73Var.f();
                break;
        }
    }
}
