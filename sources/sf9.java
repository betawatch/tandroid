// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf9 b;

    public /* synthetic */ sf9(vf9 vf9Var, byte b) {
        this.a = b;
        this.b = vf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vf9 vf9Var = this.b;
        switch (b) {
            case 0:
                of9 of9Var = vf9Var.c;
                if (!of9Var.k.isEmpty()) {
                    of9Var.k.clear();
                    of9Var.p();
                    break;
                }
                break;
            case 1:
                of9 of9Var2 = vf9Var.c;
                if (!of9Var2.l.isEmpty()) {
                    of9Var2.l.clear();
                    of9Var2.p();
                    break;
                }
                break;
            case 2:
                of9 of9Var3 = vf9Var.c;
                if (!of9Var3.m.isEmpty()) {
                    of9Var3.m.clear();
                    of9Var3.p();
                    break;
                }
                break;
            case 3:
                vf9Var.c.t(nf9.a);
                break;
            case 4:
                vf9Var.c.t(nf9.b);
                break;
            default:
                vf9Var.c.t(nf9.c);
                break;
        }
    }
}
