// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zja b;

    public /* synthetic */ uia(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zja zjaVar = this.b;
        switch (b) {
            case 0:
                zjaVar.r2 = true;
                jt4 jt4Var = zjaVar.p2;
                jt4Var.r.setText("");
                ol.F3(jt4Var.r);
                break;
            default:
                rk6 rk6Var = new rk6((byte) 24);
                if (!zjaVar.d) {
                    rk6Var.run();
                    break;
                } else {
                    jt4 jt4Var2 = zjaVar.p2;
                    if (jt4Var2 != null) {
                        ol.u1(jt4Var2.r);
                    }
                    ol.e3(rk6Var, 300L);
                    break;
                }
        }
    }
}
