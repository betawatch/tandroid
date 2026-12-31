// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ tv1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w97 w97Var;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.l2(z);
                break;
            case 1:
                float f2 = ChatActivityEnterView.s9;
                if (!z) {
                    chatActivityEnterView.l2.setVisibility(8);
                    break;
                }
                break;
            case 2:
                float f3 = ChatActivityEnterView.s9;
                if (!z) {
                    chatActivityEnterView.m2.setVisibility(8);
                    break;
                }
                break;
            default:
                float f4 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                jv1 jv1Var = chatActivityEnterView2.r6;
                chatActivityEnterView2.Q0 = System.currentTimeMillis();
                boolean M1 = chatActivityEnterView2.M1(false, 0, 0, 0L, true);
                if (!z && (w97Var = chatActivityEnterView2.P0) != null) {
                    w97Var.f(!M1);
                    chatActivityEnterView2.P0 = null;
                    break;
                } else {
                    chatActivityEnterView2.q6 = !M1;
                    pm.r(jv1Var);
                    pm.i3(jv1Var, 500L);
                    break;
                }
                break;
        }
    }
}
