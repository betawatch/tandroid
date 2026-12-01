// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class c17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t17 b;

    public /* synthetic */ c17(t17 t17Var, byte b) {
        this.a = b;
        this.b = t17Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t17 t17Var = this.b;
        switch (b) {
            case 0:
                t17Var.m0(new c17(t17Var, (byte) 1));
                break;
            default:
                t17Var.p0();
                break;
        }
    }
}
