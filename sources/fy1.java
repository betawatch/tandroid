// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx1 b;

    public /* synthetic */ fy1(hx1 hx1Var, byte b) {
        this.a = b;
        this.b = hx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hx1 hx1Var = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = hx1Var.j2;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.q2();
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView2 = hx1Var.j2;
                chatActivityEnterView2.d4 = false;
                chatActivityEnterView2.w1();
                break;
            default:
                pm.J3(hx1Var);
                break;
        }
    }
}
