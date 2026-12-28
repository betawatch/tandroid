// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class bh7 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;

    public /* synthetic */ bh7(gj7 gj7Var, byte b) {
        this.a = b;
        this.b = gj7Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                cad cadVar = (cad) obj;
                if (gj7Var.f5 != cadVar) {
                    gj7Var.f5 = cadVar;
                    if (cadVar != null) {
                        cn.g(gj7Var.currentAccount).f(gj7Var.f5.documents);
                    }
                    gj7Var.getNotificationCenter().k(yv7.A3, new Object[0]);
                }
                gj7Var.e5 = false;
                break;
            case 1:
                nm.h3(new d77(gj7Var, (l8d) obj, (byte) 13));
                break;
            default:
                nm.h3(new re7(gj7Var, (v4d) obj, (byte) 1));
                break;
        }
    }
}
