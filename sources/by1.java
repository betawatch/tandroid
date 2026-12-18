// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class by1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ pr5 c;

    public /* synthetic */ by1(ChatActivityEnterView chatActivityEnterView, pr5 pr5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = pr5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pr5 pr5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.j9;
                cm.E2(pr5Var);
                if (chatActivityEnterView.I6 == pr5Var) {
                    chatActivityEnterView.I6 = null;
                    break;
                }
                break;
            default:
                float f2 = ChatActivityEnterView.j9;
                chatActivityEnterView.removeView(pr5Var);
                break;
        }
    }
}
