package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class f extends AnimatorListenerAdapter {
    public final /* synthetic */ ChatActivityEnterView a;

    public f(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        fb9 fb9Var = chatActivityEnterView.i1;
        if (fb9Var != null && fb9Var.S0 != null) {
            chatActivityEnterView.A5 = new fz1(this, animator, (byte) 2);
            return;
        }
        smc smcVar = chatActivityEnterView.g1;
        if (smcVar != null) {
            smcVar.setVisibility(8);
        }
        fb9 fb9Var2 = chatActivityEnterView.i1;
        if (fb9Var2 != null) {
            fb9Var2.setVisibility(8);
        }
        chatActivityEnterView.d5 = 0.0f;
        chatActivityEnterView.Y0();
        chatActivityEnterView.Q0();
        ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }
}
