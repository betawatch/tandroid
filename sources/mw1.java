// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ kj5 c;

    public /* synthetic */ mw1(ChatActivityEnterView chatActivityEnterView, kj5 kj5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = kj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kj5 kj5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.X7;
                gl.C2(kj5Var);
                if (chatActivityEnterView.G6 == kj5Var) {
                    chatActivityEnterView.G6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.X7;
                chatActivityEnterView.removeView(kj5Var);
                break;
        }
    }
}
