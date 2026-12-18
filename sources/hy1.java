// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hy1 implements ks0, wd, jz3, m8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ hy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // jz3
    public final void i() {
        float f = ChatActivityEnterView.j9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.I0.f();
        c12 c12Var = chatActivityEnterView.R3;
        if (c12Var != null) {
            c12Var.V0(chatActivityEnterView.I0.getTextToUse());
        }
    }

    @Override // m8
    public final void o(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        tz1 tz1Var;
        float f = ChatActivityEnterView.j9;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (tz1Var = (chatActivityEnterView = this.a).R0) != null && tz1Var.isShowing()) {
            chatActivityEnterView.R0.dismiss();
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        float f = ChatActivityEnterView.j9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.U();
        yz1 yz1Var = chatActivityEnterView.I0;
        if (yz1Var != null) {
            yz1Var.setText("");
        }
    }
}
