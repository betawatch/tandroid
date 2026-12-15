// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ dx1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bd7 bd7Var;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.U7;
                chatActivityEnterView.d2(z);
                break;
            case 1:
                int i2 = ChatActivityEnterView.U7;
                if (!z) {
                    chatActivityEnterView.i2.setVisibility(8);
                    break;
                }
                break;
            case 2:
                int i3 = ChatActivityEnterView.U7;
                if (!z) {
                    chatActivityEnterView.j2.setVisibility(8);
                    break;
                }
                break;
            default:
                int i4 = ChatActivityEnterView.U7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                vw1 vw1Var = chatActivityEnterView2.o6;
                chatActivityEnterView2.N0 = System.currentTimeMillis();
                boolean E1 = chatActivityEnterView2.E1(false, 0, 0, 0L, true);
                if (!z && (bd7Var = chatActivityEnterView2.M0) != null) {
                    bd7Var.f(!E1);
                    chatActivityEnterView2.M0 = null;
                    break;
                } else {
                    chatActivityEnterView2.n6 = !E1;
                    bm.r(vw1Var);
                    bm.g3(vw1Var, 500L);
                    break;
                }
                break;
        }
    }
}
