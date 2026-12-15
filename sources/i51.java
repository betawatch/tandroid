// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p51 b;

    public /* synthetic */ i51(p51 p51Var, byte b) {
        this.a = b;
        this.b = p51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p51 p51Var = this.b;
        switch (b) {
            case 0:
                p51Var.k0();
                break;
            case 1:
                p51Var.o0();
                break;
            default:
                i51 i51Var = p51Var.e;
                bm.r(i51Var);
                bm.g3(i51Var, 5000L);
                break;
        }
    }
}
