// default package

import java.util.Collections;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class bj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj0 b;

    public /* synthetic */ bj0(gj0 gj0Var, byte b) {
        this.a = b;
        this.b = gj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gj0 gj0Var = this.b;
        switch (b) {
            case 0:
                gj0Var.getClass();
                try {
                    gj0Var.o(Collections.singletonList(gj0.k), new cj0(gj0Var, (byte) 0));
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            default:
                gj0Var.q();
                break;
        }
    }
}
