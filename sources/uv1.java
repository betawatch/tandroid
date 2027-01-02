// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv1 implements vr0, te, mu3, m8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ uv1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // mu3
    public final void i() {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.I0.f();
        iy1 iy1Var = chatActivityEnterView.R3;
        if (iy1Var != null) {
            iy1Var.S0(chatActivityEnterView.I0.getTextToUse());
        }
    }

    @Override // m8
    public final void p(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        dx1 dx1Var;
        float f = ChatActivityEnterView.s9;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (dx1Var = (chatActivityEnterView = this.a).R0) != null && dx1Var.isShowing()) {
            chatActivityEnterView.R0.dismiss();
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.V();
        hx1 hx1Var = chatActivityEnterView.I0;
        if (hx1Var != null) {
            hx1Var.setText("");
        }
    }
}
