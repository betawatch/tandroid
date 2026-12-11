// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                am.r(i51Var);
                am.g3(i51Var, 5000L);
                break;
        }
    }
}
