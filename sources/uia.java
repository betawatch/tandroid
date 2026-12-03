// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
