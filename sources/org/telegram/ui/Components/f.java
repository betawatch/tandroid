package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f extends AnimatorListenerAdapter {
    public final /* synthetic */ ChatActivityEnterView a;

    public f(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        pm9 pm9Var = chatActivityEnterView.l1;
        if (pm9Var != null && pm9Var.V0 != null) {
            chatActivityEnterView.D5 = new a12(this, animator, (byte) 3);
            return;
        }
        f02 f02Var = chatActivityEnterView.j1;
        if (f02Var != null) {
            f02Var.setVisibility(8);
        }
        pm9 pm9Var2 = chatActivityEnterView.l1;
        if (pm9Var2 != null) {
            pm9Var2.setVisibility(8);
        }
        chatActivityEnterView.g5 = 0.0f;
        chatActivityEnterView.d1();
        chatActivityEnterView.T0();
        ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }
}
