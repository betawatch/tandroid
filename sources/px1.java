// default package

import android.view.KeyEvent;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class px1 implements tr0, vd, hw3, m8 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ px1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView;
        zy1 zy1Var;
        int i = ChatActivityEnterView.W7;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (zy1Var = (chatActivityEnterView = this.a).O0) != null && zy1Var.isShowing()) {
            chatActivityEnterView.O0.dismiss();
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        int i2 = ChatActivityEnterView.W7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.U();
        ez1 ez1Var = chatActivityEnterView.F0;
        if (ez1Var != null) {
            ez1Var.setText("");
        }
    }

    @Override // hw3
    public final void o() {
        int i = ChatActivityEnterView.W7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.F0.f();
        i02 i02Var = chatActivityEnterView.O3;
        if (i02Var != null) {
            i02Var.f1(chatActivityEnterView.F0.getTextToUse());
        }
    }
}
