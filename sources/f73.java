// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class f73 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h73 b;

    public /* synthetic */ f73(h73 h73Var, byte b) {
        this.a = b;
        this.b = h73Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h73 h73Var = this.b;
        switch (b) {
            case 0:
                h73Var.f();
                break;
            default:
                h73Var.a(false);
                h73Var.j = 0.0f;
                ib9 ib9Var = h73Var.n;
                ib9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                ib9Var.setSkipDraw(false);
                h73Var.c.setVisibility(8);
                h73Var.f();
                break;
        }
    }
}
