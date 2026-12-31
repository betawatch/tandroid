// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ux1 b;

    public /* synthetic */ sy1(ux1 ux1Var, byte b) {
        this.a = b;
        this.b = ux1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ux1 ux1Var = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = ux1Var.j2;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.q2();
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView2 = ux1Var.j2;
                chatActivityEnterView2.d4 = false;
                chatActivityEnterView2.w1();
                break;
            default:
                pm.J3(ux1Var);
                break;
        }
    }
}
