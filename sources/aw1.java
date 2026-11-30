// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ ni5 c;

    public /* synthetic */ aw1(ChatActivityEnterView chatActivityEnterView, ni5 ni5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ni5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ni5 ni5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.X7;
                hl.C2(ni5Var);
                if (chatActivityEnterView.G6 == ni5Var) {
                    chatActivityEnterView.G6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.X7;
                chatActivityEnterView.removeView(ni5Var);
                break;
        }
    }
}
