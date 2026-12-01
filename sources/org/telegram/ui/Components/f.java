package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class f extends AnimatorListenerAdapter {
    public final /* synthetic */ ChatActivityEnterView a;

    public f(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        na9 na9Var = chatActivityEnterView.i1;
        if (na9Var != null && na9Var.S0 != null) {
            chatActivityEnterView.A5 = new sy1(this, animator, (byte) 2);
            return;
        }
        ulc ulcVar = chatActivityEnterView.g1;
        if (ulcVar != null) {
            ulcVar.setVisibility(8);
        }
        na9 na9Var2 = chatActivityEnterView.i1;
        if (na9Var2 != null) {
            na9Var2.setVisibility(8);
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
