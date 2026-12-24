// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class poa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tpa b;

    public /* synthetic */ poa(tpa tpaVar, byte b) {
        this.a = b;
        this.b = tpaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tpa tpaVar = this.b;
        switch (b) {
            case 0:
                tpaVar.r2 = true;
                ou4 ou4Var = tpaVar.p2;
                ou4Var.r.setText("");
                bm.I3(ou4Var.r);
                break;
            default:
                ft6 ft6Var = new ft6((byte) 23);
                if (!tpaVar.d) {
                    ft6Var.run();
                    break;
                } else {
                    ou4 ou4Var2 = tpaVar.p2;
                    if (ou4Var2 != null) {
                        bm.x1(ou4Var2.r);
                    }
                    bm.h3(ft6Var, 300L);
                    break;
                }
        }
    }
}
