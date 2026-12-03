// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx1 implements ir0, md, xv3, k8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ gx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        py1 py1Var;
        int i = ChatActivityEnterView.Y7;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (py1Var = (chatActivityEnterView = this.a).O0) != null && py1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        int i2 = ChatActivityEnterView.Y7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.U();
        vy1 vy1Var = chatActivityEnterView.F0;
        if (vy1Var != null) {
            vy1Var.setText("");
        }
    }

    @Override // xv3
    public final void o() {
        int i = ChatActivityEnterView.Y7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        zz1 zz1Var = chatActivityEnterView.O3;
        if (zz1Var != null) {
            zz1Var.c1(chatActivityEnterView.F0.getTextToUse());
        }
    }
}
