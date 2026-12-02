// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc4 b;

    public /* synthetic */ ic4(nc4 nc4Var, byte b) {
        this.a = b;
        this.b = nc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        nc4 nc4Var = this.b;
        switch (b) {
            case 0:
                nc4Var.U = false;
                nc4Var.T = true;
                nc4Var.g();
                break;
            default:
                nc4Var.post(new ic4(nc4Var, b2));
                break;
        }
    }
}
