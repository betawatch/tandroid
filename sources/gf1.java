// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yf1 b;

    public /* synthetic */ gf1(yf1 yf1Var, byte b) {
        this.a = b;
        this.b = yf1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yf1 yf1Var = this.b;
        switch (b) {
            case 0:
                yf1Var.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                yf1Var.h1();
                yf1Var.J0 = null;
                break;
            case 1:
                yf1Var.Z0(false);
                yf1Var.F.f();
                break;
            default:
                yf1Var.Y0();
                break;
        }
    }
}
