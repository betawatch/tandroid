// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class j30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th2 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ j30(th2 th2Var, Exception exc, byte b) {
        this.a = b;
        this.b = th2Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        th2 th2Var = this.b;
        switch (b) {
            case 0:
                o30 o30Var = (o30) th2Var.c;
                String str = xec.a;
                na3 na3Var = ((w64) o30Var).a.s;
                tj U = na3Var.U();
                na3Var.V(U, 1029, new ja3(U, exc, (byte) 3));
                break;
            default:
                o30 o30Var2 = (o30) th2Var.c;
                String str2 = xec.a;
                na3 na3Var2 = ((w64) o30Var2).a.s;
                tj U2 = na3Var2.U();
                na3Var2.V(U2, 1014, new ja3(U2, exc, (byte) 25));
                break;
        }
    }
}
