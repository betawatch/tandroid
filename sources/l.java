// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1 b;
    public final /* synthetic */ z0 c;

    public /* synthetic */ l(a1 a1Var, z0 z0Var, byte b) {
        this.a = b;
        this.b = a1Var;
        this.c = z0Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        z0 z0Var = this.c;
        a1 a1Var = this.b;
        switch (b) {
            case 0:
                if (a1Var.o2 != null) {
                    z0Var.c(0, true);
                    a1Var.m1(null);
                    break;
                }
                break;
            default:
                lpb lpbVar = (lpb) obj;
                if (a1Var.o2 != lpbVar) {
                    z0Var.d(lpbVar, true);
                    a1Var.m1(lpbVar);
                    break;
                }
                break;
        }
    }
}
