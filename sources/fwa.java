// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jxa b;

    public /* synthetic */ fwa(jxa jxaVar, byte b) {
        this.a = b;
        this.b = jxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jxa jxaVar = this.b;
        switch (b) {
            case 0:
                jxaVar.u2 = true;
                oz4 oz4Var = jxaVar.s2;
                oz4Var.r.setText("");
                cn.I3(oz4Var.r);
                break;
            default:
                hz6 hz6Var = new hz6((byte) 23);
                if (!jxaVar.d) {
                    hz6Var.run();
                    break;
                } else {
                    oz4 oz4Var2 = jxaVar.s2;
                    if (oz4Var2 != null) {
                        cn.x1(oz4Var2.r);
                    }
                    cn.h3(hz6Var, 300L);
                    break;
                }
        }
    }
}
