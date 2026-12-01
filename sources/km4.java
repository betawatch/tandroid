// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
