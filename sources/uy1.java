// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ ls5 c;

    public /* synthetic */ uy1(ChatActivityEnterView chatActivityEnterView, ls5 ls5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ls5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ls5 ls5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                an.F2(ls5Var);
                if (chatActivityEnterView.I6 == ls5Var) {
                    chatActivityEnterView.I6 = null;
                    break;
                }
                break;
            default:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.removeView(ls5Var);
                break;
        }
    }
}
