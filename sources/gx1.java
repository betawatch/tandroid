// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ um5 c;

    public /* synthetic */ gx1(ChatActivityEnterView chatActivityEnterView, um5 um5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = um5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        um5 um5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.U7;
                bm.E2(um5Var);
                if (chatActivityEnterView.F6 == um5Var) {
                    chatActivityEnterView.F6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.U7;
                chatActivityEnterView.removeView(um5Var);
                break;
        }
    }
}
