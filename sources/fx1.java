// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ sm5 c;

    public /* synthetic */ fx1(ChatActivityEnterView chatActivityEnterView, sm5 sm5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = sm5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sm5 sm5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.U7;
                bm.E2(sm5Var);
                if (chatActivityEnterView.F6 == sm5Var) {
                    chatActivityEnterView.F6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.U7;
                chatActivityEnterView.removeView(sm5Var);
                break;
        }
    }
}
