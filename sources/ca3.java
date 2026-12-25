// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ca3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ea3 b;

    public /* synthetic */ ca3(ea3 ea3Var, byte b) {
        this.a = b;
        this.b = ea3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ea3 ea3Var = this.b;
        switch (b) {
            case 0:
                ea3Var.f();
                break;
            default:
                ea3Var.a(false);
                ea3Var.j = 0.0f;
                bl9 bl9Var = ea3Var.n;
                bl9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                bl9Var.setSkipDraw(false);
                ea3Var.c.setVisibility(8);
                ea3Var.f();
                break;
        }
    }
}
