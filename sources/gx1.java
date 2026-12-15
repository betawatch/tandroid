// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ xm5 c;

    public /* synthetic */ gx1(ChatActivityEnterView chatActivityEnterView, xm5 xm5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = xm5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xm5 xm5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.U7;
                bm.E2(xm5Var);
                if (chatActivityEnterView.F6 == xm5Var) {
                    chatActivityEnterView.F6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.U7;
                chatActivityEnterView.removeView(xm5Var);
                break;
        }
    }
}
