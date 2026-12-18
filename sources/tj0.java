// default package

import java.util.Collections;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yj0 b;

    public /* synthetic */ tj0(yj0 yj0Var, byte b) {
        this.a = b;
        this.b = yj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yj0 yj0Var = this.b;
        switch (b) {
            case 0:
                yj0Var.getClass();
                try {
                    yj0Var.o(Collections.singletonList(yj0.k), new uj0(yj0Var, (byte) 0));
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                yj0Var.q();
                break;
        }
    }
}
