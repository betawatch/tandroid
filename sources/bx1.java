// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ ym5 c;

    public /* synthetic */ bx1(ChatActivityEnterView chatActivityEnterView, ym5 ym5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ym5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ym5 ym5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                nm.F2(ym5Var);
                if (chatActivityEnterView.I6 == ym5Var) {
                    chatActivityEnterView.I6 = null;
                    break;
                }
                break;
            default:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.removeView(ym5Var);
                break;
        }
    }
}
