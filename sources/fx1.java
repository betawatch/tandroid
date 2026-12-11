// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ xl5 c;

    public /* synthetic */ fx1(ChatActivityEnterView chatActivityEnterView, xl5 xl5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = xl5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xl5 xl5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.W7;
                am.E2(xl5Var);
                if (chatActivityEnterView.F6 == xl5Var) {
                    chatActivityEnterView.F6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.W7;
                chatActivityEnterView.removeView(xl5Var);
                break;
        }
    }
}
