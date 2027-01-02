// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ yh5 c;

    public /* synthetic */ nv1(ChatActivityEnterView chatActivityEnterView, yh5 yh5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = yh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yh5 yh5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                pm.F2(yh5Var);
                if (chatActivityEnterView.I6 == yh5Var) {
                    chatActivityEnterView.I6 = null;
                    break;
                }
                break;
            default:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.removeView(yh5Var);
                break;
        }
    }
}
