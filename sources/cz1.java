// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz1 implements ft0, ve, m04, m8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ cz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // m04
    public final void h() {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.I0.f();
        t12 t12Var = chatActivityEnterView.R3;
        if (t12Var != null) {
            t12Var.K0(chatActivityEnterView.I0.getTextToUse());
        }
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        k02 k02Var;
        float f = ChatActivityEnterView.s9;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (k02Var = (chatActivityEnterView = this.a).R0) != null && k02Var.isShowing()) {
            chatActivityEnterView.R0.dismiss();
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.V();
        p02 p02Var = chatActivityEnterView.I0;
        if (p02Var != null) {
            p02Var.setText("");
        }
    }
}
