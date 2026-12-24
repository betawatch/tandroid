// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fh1 b;

    public /* synthetic */ og1(fh1 fh1Var, byte b) {
        this.a = b;
        this.b = fh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fh1 fh1Var = this.b;
        switch (b) {
            case 0:
                fh1Var.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                fh1Var.i1();
                fh1Var.J0 = null;
                break;
            case 1:
                fh1Var.b1(false);
                fh1Var.F.f();
                break;
            default:
                fh1Var.a1();
                break;
        }
    }
}
