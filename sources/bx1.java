// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ an5 c;

    public /* synthetic */ bx1(ChatActivityEnterView chatActivityEnterView, an5 an5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = an5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        an5 an5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                nm.F2(an5Var);
                if (chatActivityEnterView.I6 == an5Var) {
                    chatActivityEnterView.I6 = null;
                    break;
                }
                break;
            default:
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.removeView(an5Var);
                break;
        }
    }
}
