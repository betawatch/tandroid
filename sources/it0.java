// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class it0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt0 b;

    public /* synthetic */ it0(nt0 nt0Var, byte b) {
        this.a = b;
        this.b = nt0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nt0 nt0Var = this.b;
        switch (b) {
            case 0:
                nt0Var.s0();
                break;
            default:
                nt0Var.getSendMessagesHelper().q0(loa.b("/start", nt0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
        }
    }
}
