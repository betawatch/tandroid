// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hw1 implements lq0, fd, ju3, k8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ hw1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // ju3
    public final void n() {
        int i = ChatActivityEnterView.X7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        az1 az1Var = chatActivityEnterView.O3;
        if (az1Var != null) {
            az1Var.d1(chatActivityEnterView.F0.getTextToUse());
        }
    }

    @Override // k8
    public final void q(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        qx1 qx1Var;
        int i = ChatActivityEnterView.X7;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (qx1Var = (chatActivityEnterView = this.a).O0) != null && qx1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        int i2 = ChatActivityEnterView.X7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.T();
        wx1 wx1Var = chatActivityEnterView.F0;
        if (wx1Var != null) {
            wx1Var.setText("");
        }
    }
}
