// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class lic implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z9b b;
    public final /* synthetic */ y93 c;

    public /* synthetic */ lic(z9b z9bVar, y93 y93Var, byte b) {
        this.a = b;
        this.b = z9bVar;
        this.c = y93Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                z9b z9bVar = this.b;
                y93 y93Var = this.c;
                mic micVar = (mic) z9bVar.c;
                String str = xec.a;
                na3 na3Var = ((w64) micVar).a.s;
                tj U = na3Var.U();
                na3Var.V(U, 1015, new ja3(U, y93Var, (byte) 22));
                break;
            default:
                z9b z9bVar2 = this.b;
                y93 y93Var2 = this.c;
                synchronized (y93Var2) {
                }
                mic micVar2 = (mic) z9bVar2.c;
                String str2 = xec.a;
                b74 b74Var = ((w64) micVar2).a;
                na3 na3Var2 = b74Var.s;
                tj R = na3Var2.R((z07) na3Var2.d.e);
                na3Var2.V(R, 1020, new qt2(R, y93Var2, (byte) 17));
                b74Var.S = null;
                break;
        }
    }
}
