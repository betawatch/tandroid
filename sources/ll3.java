// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ll3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ql3 b;

    public /* synthetic */ ll3(ql3 ql3Var, byte b) {
        this.a = b;
        this.b = ql3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ql3 ql3Var = this.b;
        switch (b) {
            case 0:
                ql3Var.X(false);
                break;
            default:
                ql3Var.O(true);
                break;
        }
    }
}
