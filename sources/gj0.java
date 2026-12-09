// default package

import java.util.Collections;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class gj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj0 b;

    public /* synthetic */ gj0(lj0 lj0Var, byte b) {
        this.a = b;
        this.b = lj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lj0 lj0Var = this.b;
        switch (b) {
            case 0:
                lj0Var.getClass();
                try {
                    lj0Var.o(Collections.singletonList(lj0.k), new hj0(lj0Var, (byte) 0));
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            default:
                lj0Var.q();
                break;
        }
    }
}
