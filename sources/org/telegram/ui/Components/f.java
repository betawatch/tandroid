package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f extends AnimatorListenerAdapter {
    public final /* synthetic */ ChatActivityEnterView a;

    public f(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        w69 w69Var = chatActivityEnterView.l1;
        if (w69Var != null && w69Var.V0 != null) {
            chatActivityEnterView.D5 = new nx1(this, animator, (byte) 3);
            return;
        }
        tw1 tw1Var = chatActivityEnterView.j1;
        if (tw1Var != null) {
            tw1Var.setVisibility(8);
        }
        w69 w69Var2 = chatActivityEnterView.l1;
        if (w69Var2 != null) {
            w69Var2.setVisibility(8);
        }
        chatActivityEnterView.g5 = 0.0f;
        chatActivityEnterView.e1();
        chatActivityEnterView.U0();
        ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }
}
