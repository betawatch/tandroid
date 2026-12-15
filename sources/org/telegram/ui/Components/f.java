package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f extends AnimatorListenerAdapter {
    public final /* synthetic */ ChatActivityEnterView a;

    public f(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        xe9 xe9Var = chatActivityEnterView.i1;
        if (xe9Var != null && xe9Var.S0 != null) {
            chatActivityEnterView.A5 = new kz1(this, animator, (byte) 1);
            return;
        }
        arc arcVar = chatActivityEnterView.g1;
        if (arcVar != null) {
            arcVar.setVisibility(8);
        }
        xe9 xe9Var2 = chatActivityEnterView.i1;
        if (xe9Var2 != null) {
            xe9Var2.setVisibility(8);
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
