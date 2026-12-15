// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx1 implements ur0, vd, tw3, m8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ lx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // tw3
    public final void e() {
        int i = ChatActivityEnterView.U7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.T0(chatActivityEnterView.F0.getTextToUse());
        }
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        vy1 vy1Var;
        int i = ChatActivityEnterView.U7;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (vy1Var = (chatActivityEnterView = this.a).O0) != null && vy1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        int i2 = ChatActivityEnterView.U7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.U();
        az1 az1Var = chatActivityEnterView.F0;
        if (az1Var != null) {
            az1Var.setText("");
        }
    }
}
