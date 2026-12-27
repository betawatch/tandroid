// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class du0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu0 b;

    public /* synthetic */ du0(iu0 iu0Var, byte b) {
        this.a = b;
        this.b = iu0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iu0 iu0Var = this.b;
        switch (b) {
            case 0:
                iu0Var.t0();
                break;
            default:
                iu0Var.getSendMessagesHelper().q0(upa.b("/start", iu0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
        }
    }
}
