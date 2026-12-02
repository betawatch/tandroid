// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class qj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj0 b;

    public /* synthetic */ qj0(zj0 zj0Var, byte b) {
        this.a = b;
        this.b = zj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zj0 zj0Var = this.b;
        switch (b) {
            case 0:
                kk0 kk0Var = zj0Var.m0;
                wzd wzdVar = kk0Var.c;
                if (wzdVar == null) {
                    wzdVar = new hk0();
                    kk0Var.c = wzdVar;
                }
                wzdVar.b();
                break;
            default:
                zj0Var.m0.u = false;
                break;
        }
    }
}
