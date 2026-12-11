// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class um6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm3 b;

    public /* synthetic */ um6(fm3 fm3Var, byte b) {
        this.a = b;
        this.b = fm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fm3 fm3Var = this.b;
        switch (b) {
            case 0:
                am.f3(new um6(fm3Var, (byte) 1));
                break;
            default:
                fm3Var.a("CANCELLED");
                break;
        }
    }
}
