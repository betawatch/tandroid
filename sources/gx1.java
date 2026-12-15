// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ vm5 c;

    public /* synthetic */ gx1(ChatActivityEnterView chatActivityEnterView, vm5 vm5Var, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = vm5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vm5 vm5Var = this.c;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.U7;
                bm.E2(vm5Var);
                if (chatActivityEnterView.F6 == vm5Var) {
                    chatActivityEnterView.F6 = null;
                    break;
                }
                break;
            default:
                int i2 = ChatActivityEnterView.U7;
                chatActivityEnterView.removeView(vm5Var);
                break;
        }
    }
}
