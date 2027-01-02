// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ hv1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h77 h77Var;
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
                xu1 xu1Var = chatActivityEnterView2.r6;
                chatActivityEnterView2.Q0 = System.currentTimeMillis();
                boolean M1 = chatActivityEnterView2.M1(false, 0, 0, 0L, true);
                if (!z && (h77Var = chatActivityEnterView2.P0) != null) {
                    h77Var.f(!M1);
                    chatActivityEnterView2.P0 = null;
                    break;
                } else {
                    chatActivityEnterView2.q6 = !M1;
                    pm.r(xu1Var);
                    pm.i3(xu1Var, 500L);
                    break;
                }
                break;
        }
    }
}
