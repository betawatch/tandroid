package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class f extends AnimatorListenerAdapter {
    public final /* synthetic */ ChatActivityEnterView a;

    public f(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        wc9 wc9Var = chatActivityEnterView.i1;
        if (wc9Var != null && wc9Var.S0 != null) {
            chatActivityEnterView.A5 = new kz1(this, animator, (byte) 2);
            return;
        }
        poc pocVar = chatActivityEnterView.g1;
        if (pocVar != null) {
            pocVar.setVisibility(8);
        }
        wc9 wc9Var2 = chatActivityEnterView.i1;
        if (wc9Var2 != null) {
            wc9Var2.setVisibility(8);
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
