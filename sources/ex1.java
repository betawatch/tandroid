// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ex1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ uk5 c;

    public /* synthetic */ ex1(ChatActivityEnterView chatActivityEnterView, uk5 uk5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = uk5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uk5 uk5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.W7;
                ul.D2(uk5Var);
                if (chatActivityEnterView.F6 == uk5Var) {
                    chatActivityEnterView.F6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.W7;
                chatActivityEnterView.removeView(uk5Var);
                break;
        }
    }
}
