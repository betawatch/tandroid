// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x48 b;
    public final /* synthetic */ ny c;

    public /* synthetic */ u48(x48 x48Var, ny nyVar, byte b) {
        this.a = b;
        this.b = x48Var;
        this.c = nyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ny nyVar = this.c;
        x48 x48Var = this.b;
        switch (b) {
            case 0:
                x48Var.p(nyVar, true);
                break;
            default:
                x48Var.f.f(new u48(x48Var, nyVar, (byte) 0));
                break;
        }
    }
}
