// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ ei5 c;

    public /* synthetic */ ax1(ChatActivityEnterView chatActivityEnterView, ei5 ei5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ei5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ei5 ei5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.f8;
                hm.B2(ei5Var);
                if (chatActivityEnterView.G6 == ei5Var) {
                    chatActivityEnterView.G6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.f8;
                chatActivityEnterView.removeView(ei5Var);
                break;
        }
    }
}
