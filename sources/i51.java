// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                p51Var.j0();
                break;
            case 1:
                p51Var.n0();
                break;
            default:
                i51 i51Var = p51Var.e;
                bm.r(i51Var);
                bm.g3(i51Var, 5000L);
                break;
        }
    }
}
