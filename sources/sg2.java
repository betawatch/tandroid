// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
