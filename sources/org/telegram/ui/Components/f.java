package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f extends AnimatorListenerAdapter {
    public final /* synthetic */ ChatActivityEnterView a;

    public f(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        m89 m89Var = chatActivityEnterView.i1;
        if (m89Var != null && m89Var.S0 != null) {
            chatActivityEnterView.A5 = new zy1(this, animator, (byte) 3);
            return;
        }
        sjc sjcVar = chatActivityEnterView.g1;
        if (sjcVar != null) {
            sjcVar.setVisibility(8);
        }
        m89 m89Var2 = chatActivityEnterView.i1;
        if (m89Var2 != null) {
            m89Var2.setVisibility(8);
        }
        chatActivityEnterView.d5 = 0.0f;
        chatActivityEnterView.Z0();
        chatActivityEnterView.Q0();
        ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }
}
