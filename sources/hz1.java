// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz1 implements jt0, we, p04, m8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ hz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        p02 p02Var;
        float f = ChatActivityEnterView.s9;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (p02Var = (chatActivityEnterView = this.a).R0) != null && p02Var.isShowing()) {
            chatActivityEnterView.R0.dismiss();
        }
    }

    @Override // p04
    public final void u() {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.I0.f();
        y12 y12Var = chatActivityEnterView.R3;
        if (y12Var != null) {
            y12Var.V0(chatActivityEnterView.I0.getTextToUse());
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.V();
        u02 u02Var = chatActivityEnterView.I0;
        if (u02Var != null) {
            u02Var.setText("");
        }
    }
}
