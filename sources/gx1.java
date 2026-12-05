// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx1 implements jr0, nd, zv3, l8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ gx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // zv3
    public final void e() {
        int i = ChatActivityEnterView.Y7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        zz1 zz1Var = chatActivityEnterView.O3;
        if (zz1Var != null) {
            zz1Var.c1(chatActivityEnterView.F0.getTextToUse());
        }
    }

    @Override // l8
    public final void m(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        py1 py1Var;
        int i = ChatActivityEnterView.Y7;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (py1Var = (chatActivityEnterView = this.a).O0) != null && py1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        int i2 = ChatActivityEnterView.Y7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.U();
        vy1 vy1Var = chatActivityEnterView.F0;
        if (vy1Var != null) {
            vy1Var.setText("");
        }
    }
}
