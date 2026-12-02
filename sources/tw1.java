// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw1 implements wq0, ed, dv3, k8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ tw1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // k8
    public final void m(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        cy1 cy1Var;
        int i = ChatActivityEnterView.X7;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (cy1Var = (chatActivityEnterView = this.a).O0) != null && cy1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override // dv3
    public final void p() {
        int i = ChatActivityEnterView.X7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        mz1 mz1Var = chatActivityEnterView.O3;
        if (mz1Var != null) {
            mz1Var.c1(chatActivityEnterView.F0.getTextToUse());
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        int i2 = ChatActivityEnterView.X7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.U();
        iy1 iy1Var = chatActivityEnterView.F0;
        if (iy1Var != null) {
            iy1Var.setText("");
        }
    }
}
