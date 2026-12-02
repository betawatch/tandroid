// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class rs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ts3 b;
    public final /* synthetic */ us3 c;

    public /* synthetic */ rs3(ts3 ts3Var, us3 us3Var, byte b) {
        this.a = b;
        this.b = ts3Var;
        this.c = us3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        us3 us3Var = this.c;
        ts3 ts3Var = this.b;
        switch (b) {
            case 0:
                us3Var.I(ts3Var.a, ts3Var.b);
                break;
            default:
                us3Var.y(ts3Var.a, ts3Var.b);
                break;
        }
    }
}
