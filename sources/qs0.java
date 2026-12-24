// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qs0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vs0 b;

    public /* synthetic */ qs0(vs0 vs0Var, byte b) {
        this.a = b;
        this.b = vs0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vs0 vs0Var = this.b;
        switch (b) {
            case 0:
                vs0Var.l0();
                break;
            default:
                vs0Var.getSendMessagesHelper().q0(nia.b("/start", vs0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
        }
    }
}
