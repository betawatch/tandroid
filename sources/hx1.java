// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hx1 implements lr0, fe, ev3, k8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ hx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // ev3
    public final void c() {
        int i = ChatActivityEnterView.f8;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.c1(chatActivityEnterView.F0.getTextToUse());
        }
    }

    @Override // k8
    public final void q(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        oy1 oy1Var;
        int i = ChatActivityEnterView.f8;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (oy1Var = (chatActivityEnterView = this.a).O0) != null && oy1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        int i2 = ChatActivityEnterView.f8;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.T();
        ty1 ty1Var = chatActivityEnterView.F0;
        if (ty1Var != null) {
            ty1Var.setText("");
        }
    }
}
