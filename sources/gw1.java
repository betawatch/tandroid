// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gw1 implements yr0, te, vv3, m8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ gw1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // vv3
    public final void l() {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.I0.f();
        vy1 vy1Var = chatActivityEnterView.R3;
        if (vy1Var != null) {
            vy1Var.L0(chatActivityEnterView.I0.getTextToUse());
        }
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        px1 px1Var;
        float f = ChatActivityEnterView.s9;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (px1Var = (chatActivityEnterView = this.a).R0) != null && px1Var.isShowing()) {
            chatActivityEnterView.R0.dismiss();
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.V();
        ux1 ux1Var = chatActivityEnterView.I0;
        if (ux1Var != null) {
            ux1Var.setText("");
        }
    }
}
