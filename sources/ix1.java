// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ yl5 c;

    public /* synthetic */ ix1(ChatActivityEnterView chatActivityEnterView, yl5 yl5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = yl5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yl5 yl5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.W7;
                bm.E2(yl5Var);
                if (chatActivityEnterView.F6 == yl5Var) {
                    chatActivityEnterView.F6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.W7;
                chatActivityEnterView.removeView(yl5Var);
                break;
        }
    }
}
