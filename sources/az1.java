// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class az1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ ss5 c;

    public /* synthetic */ az1(ChatActivityEnterView chatActivityEnterView, ss5 ss5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ss5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ss5 ss5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                cn.F2(ss5Var);
                if (chatActivityEnterView.I6 == ss5Var) {
                    chatActivityEnterView.I6 = null;
                    break;
                }
                break;
            default:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.removeView(ss5Var);
                break;
        }
    }
}
