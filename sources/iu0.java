// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nu0 b;

    public /* synthetic */ iu0(nu0 nu0Var, byte b) {
        this.a = b;
        this.b = nu0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nu0 nu0Var = this.b;
        switch (b) {
            case 0:
                nu0Var.s0();
                break;
            default:
                nu0Var.getSendMessagesHelper().q0(cqa.b("/start", nu0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
        }
    }
}
