// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh2 b;

    public /* synthetic */ sg2(rh2 rh2Var, byte b) {
        this.a = b;
        this.b = rh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rh2 rh2Var = this.b;
        switch (b) {
            case 0:
                rh2Var.u0();
                break;
            default:
                rh2Var.getMessagesController().d3(0, rh2Var.N, true);
                break;
        }
    }
}
