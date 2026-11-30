// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
