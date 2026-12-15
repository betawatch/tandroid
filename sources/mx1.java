// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mx1 implements ur0, vd, ww3, m8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ mx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // ww3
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
