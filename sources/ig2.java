// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh2 b;

    public /* synthetic */ ig2(hh2 hh2Var, byte b) {
        this.a = b;
        this.b = hh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hh2 hh2Var = this.b;
        switch (b) {
            case 0:
                hh2Var.u0();
                break;
            default:
                hh2Var.getMessagesController().f3(0, hh2Var.N, true);
                break;
        }
    }
}
