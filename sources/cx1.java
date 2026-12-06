// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ cx1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kb7 kb7Var;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.W7;
                chatActivityEnterView.d2(z);
                break;
            case 1:
                int i2 = ChatActivityEnterView.W7;
                if (!z) {
                    chatActivityEnterView.i2.setVisibility(8);
                    break;
                }
                break;
            case 2:
                int i3 = ChatActivityEnterView.W7;
                if (!z) {
                    chatActivityEnterView.j2.setVisibility(8);
                    break;
                }
                break;
            default:
                int i4 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                tw1 tw1Var = chatActivityEnterView2.o6;
                chatActivityEnterView2.N0 = System.currentTimeMillis();
                boolean E1 = chatActivityEnterView2.E1(false, 0, 0, 0L, true);
                if (!z && (kb7Var = chatActivityEnterView2.M0) != null) {
                    kb7Var.f(!E1);
                    chatActivityEnterView2.M0 = null;
                    break;
                } else {
                    chatActivityEnterView2.n6 = !E1;
                    ul.r(tw1Var);
                    ul.f3(tw1Var, 500L);
                    break;
                }
                break;
        }
    }
}
