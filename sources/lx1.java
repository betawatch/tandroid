// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx1 implements or0, td, dw3, m8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ lx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // m8
    public final void l(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        uy1 uy1Var;
        int i = ChatActivityEnterView.W7;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (uy1Var = (chatActivityEnterView = this.a).O0) != null && uy1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override // dw3
    public final void n() {
        int i = ChatActivityEnterView.W7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.f1(chatActivityEnterView.F0.getTextToUse());
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        int i2 = ChatActivityEnterView.W7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.U();
        az1 az1Var = chatActivityEnterView.F0;
        if (az1Var != null) {
            az1Var.setText("");
        }
    }
}
