// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl3 b;

    public /* synthetic */ ek6(dl3 dl3Var, byte b) {
        this.a = b;
        this.b = dl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dl3 dl3Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ek6(dl3Var, (byte) 1));
                break;
            default:
                dl3Var.a("CANCELLED");
                break;
        }
    }
}
