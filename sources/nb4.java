// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb4 b;

    public /* synthetic */ nb4(sb4 sb4Var, byte b) {
        this.a = b;
        this.b = sb4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        sb4 sb4Var = this.b;
        switch (b) {
            case 0:
                sb4Var.U = false;
                sb4Var.T = true;
                sb4Var.g();
                break;
            default:
                sb4Var.post(new nb4(sb4Var, b2));
                break;
        }
    }
}
