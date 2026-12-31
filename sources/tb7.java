// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class tb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ rfd c;

    public /* synthetic */ tb7(gg7 gg7Var, rfd rfdVar, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = rfdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rfd rfdVar = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                if (rfdVar != null) {
                    gg7Var.w5 = rfdVar;
                    gg7Var.getNotificationCenter().k(ws7.a6, new Object[0]);
                    break;
                }
                break;
            default:
                je7 je7Var = gg7Var.v5;
                if (rfdVar != null) {
                    gg7Var.w5 = rfdVar;
                    gg7Var.getNotificationCenter().k(ws7.a6, new Object[0]);
                }
                pm.r(je7Var);
                pm.i3(je7Var, 3600010L);
                break;
        }
    }
}
