// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ts9 b;

    public /* synthetic */ qs9(ts9 ts9Var, byte b) {
        this.a = b;
        this.b = ts9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ts9 ts9Var = this.b;
        switch (b) {
            case 0:
                if (ts9Var.W != 0) {
                    ts9Var.V = true;
                    break;
                }
                break;
            default:
                ts9Var.c();
                break;
        }
    }
}
