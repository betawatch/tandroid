// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                q69 q69Var = n53Var.n;
                q69Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                q69Var.setSkipDraw(false);
                n53Var.c.setVisibility(8);
                n53Var.f();
                break;
        }
    }
}
