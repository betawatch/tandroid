// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ ws5 c;

    public /* synthetic */ cz1(ChatActivityEnterView chatActivityEnterView, ws5 ws5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = ws5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ws5 ws5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                cn.F2(ws5Var);
                if (chatActivityEnterView.I6 == ws5Var) {
                    chatActivityEnterView.I6 = null;
                    break;
                }
                break;
            default:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.removeView(ws5Var);
                break;
        }
    }
}
