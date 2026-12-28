// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix1 implements hs0, re, lx3, k8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ ix1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // lx3
    public final void l() {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.I0.f();
        yz1 yz1Var = chatActivityEnterView.R3;
        if (yz1Var != null) {
            yz1Var.F0(chatActivityEnterView.I0.getTextToUse());
        }
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        py1 py1Var;
        float f = ChatActivityEnterView.s9;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (py1Var = (chatActivityEnterView = this.a).R0) != null && py1Var.isShowing()) {
            chatActivityEnterView.R0.dismiss();
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.V();
        uy1 uy1Var = chatActivityEnterView.I0;
        if (uy1Var != null) {
            uy1Var.setText("");
        }
    }
}
