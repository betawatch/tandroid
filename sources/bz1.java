// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bz1 implements ft0, ve, l04, m8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ bz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // l04
    public final void h() {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.I0.f();
        s12 s12Var = chatActivityEnterView.R3;
        if (s12Var != null) {
            s12Var.J0(chatActivityEnterView.I0.getTextToUse());
        }
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        j02 j02Var;
        float f = ChatActivityEnterView.s9;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (j02Var = (chatActivityEnterView = this.a).R0) != null && j02Var.isShowing()) {
            chatActivityEnterView.R0.dismiss();
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.V();
        o02 o02Var = chatActivityEnterView.I0;
        if (o02Var != null) {
            o02Var.setText("");
        }
    }
}
