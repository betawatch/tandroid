// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class k30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th2 b;
    public final /* synthetic */ y93 c;

    public /* synthetic */ k30(th2 th2Var, y93 y93Var, byte b) {
        this.a = b;
        this.b = th2Var;
        this.c = y93Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                th2 th2Var = this.b;
                y93 y93Var = this.c;
                synchronized (y93Var) {
                }
                o30 o30Var = (o30) th2Var.c;
                String str = xec.a;
                na3 na3Var = ((w64) o30Var).a.s;
                tj R = na3Var.R((z07) na3Var.d.e);
                na3Var.V(R, 1013, new ja3(R, y93Var, (byte) 13));
                break;
            default:
                th2 th2Var2 = this.b;
                y93 y93Var2 = this.c;
                o30 o30Var2 = (o30) th2Var2.c;
                String str2 = xec.a;
                na3 na3Var2 = ((w64) o30Var2).a.s;
                tj U = na3Var2.U();
                na3Var2.V(U, 1007, new ja3(U, y93Var2, (byte) 8));
                break;
        }
    }
}
