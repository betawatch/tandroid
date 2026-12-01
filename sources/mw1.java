// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ lj5 c;

    public /* synthetic */ mw1(ChatActivityEnterView chatActivityEnterView, lj5 lj5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = lj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lj5 lj5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.X7;
                gl.C2(lj5Var);
                if (chatActivityEnterView.G6 == lj5Var) {
                    chatActivityEnterView.G6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.X7;
                chatActivityEnterView.removeView(lj5Var);
                break;
        }
    }
}
