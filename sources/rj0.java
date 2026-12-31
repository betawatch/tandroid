// default package

import java.util.Collections;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class rj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wj0 b;

    public /* synthetic */ rj0(wj0 wj0Var, byte b) {
        this.a = b;
        this.b = wj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wj0 wj0Var = this.b;
        switch (b) {
            case 0:
                wj0Var.getClass();
                try {
                    wj0Var.o(Collections.singletonList(wj0.k), new sj0(wj0Var, (byte) 0));
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                wj0Var.q();
                break;
        }
    }
}
