// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ gk5 c;

    public /* synthetic */ ax1(ChatActivityEnterView chatActivityEnterView, gk5 gk5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = gk5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gk5 gk5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.Y7;
                pl.D2(gk5Var);
                if (chatActivityEnterView.H6 == gk5Var) {
                    chatActivityEnterView.H6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.Y7;
                chatActivityEnterView.removeView(gk5Var);
                break;
        }
    }
}
