package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f extends AnimatorListenerAdapter {
    public final /* synthetic */ ChatActivityEnterView a;

    public f(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        be9 be9Var = chatActivityEnterView.i1;
        if (be9Var != null && be9Var.S0 != null) {
            chatActivityEnterView.A5 = new kz1(this, animator, (byte) 3);
            return;
        }
        jpc jpcVar = chatActivityEnterView.g1;
        if (jpcVar != null) {
            jpcVar.setVisibility(8);
        }
        be9 be9Var2 = chatActivityEnterView.i1;
        if (be9Var2 != null) {
            be9Var2.setVisibility(8);
        }
        chatActivityEnterView.d5 = 0.0f;
        chatActivityEnterView.X0();
        chatActivityEnterView.P0();
        ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }
}
