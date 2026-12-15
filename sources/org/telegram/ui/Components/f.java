package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f extends AnimatorListenerAdapter {
    public final /* synthetic */ ChatActivityEnterView a;

    public f(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        af9 af9Var = chatActivityEnterView.i1;
        if (af9Var != null && af9Var.S0 != null) {
            chatActivityEnterView.A5 = new kz1(this, animator, (byte) 1);
            return;
        }
        erc ercVar = chatActivityEnterView.g1;
        if (ercVar != null) {
            ercVar.setVisibility(8);
        }
        af9 af9Var2 = chatActivityEnterView.i1;
        if (af9Var2 != null) {
            af9Var2.setVisibility(8);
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
