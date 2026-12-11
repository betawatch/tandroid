// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nv5 b;
    public final /* synthetic */ u88 c;

    public /* synthetic */ lv5(nv5 nv5Var, u88 u88Var, byte b) {
        this.a = b;
        this.b = nv5Var;
        this.c = u88Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u88 u88Var = this.c;
        nv5 nv5Var = this.b;
        switch (b) {
            case 0:
                am.f3(new lv5(nv5Var, u88Var, (byte) 1));
                break;
            default:
                nv5Var.i = u88Var.a;
                break;
        }
    }
}
