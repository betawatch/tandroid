// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gma b;

    public /* synthetic */ bla(gma gmaVar, byte b) {
        this.a = b;
        this.b = gmaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gma gmaVar = this.b;
        switch (b) {
            case 0:
                gmaVar.r2 = true;
                zt4 zt4Var = gmaVar.p2;
                zt4Var.r.setText("");
                am.H3(zt4Var.r);
                break;
            default:
                km6 km6Var = new km6((byte) 25);
                if (!gmaVar.d) {
                    km6Var.run();
                    break;
                } else {
                    zt4 zt4Var2 = gmaVar.p2;
                    if (zt4Var2 != null) {
                        am.w1(zt4Var2.r);
                    }
                    am.g3(km6Var, 300L);
                    break;
                }
        }
    }
}
