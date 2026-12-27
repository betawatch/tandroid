package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f extends AnimatorListenerAdapter {
    public final /* synthetic */ ChatActivityEnterView a;

    public f(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        km9 km9Var = chatActivityEnterView.l1;
        if (km9Var != null && km9Var.V0 != null) {
            chatActivityEnterView.D5 = new u02(this, animator, (byte) 3);
            return;
        }
        zz1 zz1Var = chatActivityEnterView.j1;
        if (zz1Var != null) {
            zz1Var.setVisibility(8);
        }
        km9 km9Var2 = chatActivityEnterView.l1;
        if (km9Var2 != null) {
            km9Var2.setVisibility(8);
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
