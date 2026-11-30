// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ jh5 c;

    public /* synthetic */ aw1(ChatActivityEnterView chatActivityEnterView, jh5 jh5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = jh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jh5 jh5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.X7;
                gl.C2(jh5Var);
                if (chatActivityEnterView.G6 == jh5Var) {
                    chatActivityEnterView.G6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.X7;
                chatActivityEnterView.removeView(jh5Var);
                break;
        }
    }
}
