// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx1 implements ur0, ud, fw3, m8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ lx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        vy1 vy1Var;
        int i = ChatActivityEnterView.W7;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (vy1Var = (chatActivityEnterView = this.a).O0) != null && vy1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override // fw3
    public final void l() {
        int i = ChatActivityEnterView.W7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.g1(chatActivityEnterView.F0.getTextToUse());
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        int i2 = ChatActivityEnterView.W7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.U();
        az1 az1Var = chatActivityEnterView.F0;
        if (az1Var != null) {
            az1Var.setText("");
        }
    }
}
