// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class km4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm4 b;
    public final /* synthetic */ lm9 c;

    public /* synthetic */ km4(pm4 pm4Var, lm9 lm9Var, byte b) {
        this.a = b;
        this.b = pm4Var;
        this.c = lm9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lm9 lm9Var = this.c;
        pm4 pm4Var = this.b;
        pm4Var.getClass();
        switch (b) {
            case 0:
                gl.e3(new km4(pm4Var, lm9Var, (byte) 1), 320L);
                break;
            default:
                lm9Var.a(new dl3(pm4Var, (byte) 9));
                break;
        }
    }
}
