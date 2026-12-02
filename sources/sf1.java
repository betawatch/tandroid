// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg1 b;

    public /* synthetic */ sf1(kg1 kg1Var, byte b) {
        this.a = b;
        this.b = kg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kg1 kg1Var = this.b;
        switch (b) {
            case 0:
                kg1Var.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                kg1Var.i1();
                kg1Var.J0 = null;
                break;
            case 1:
                kg1Var.a1(false);
                kg1Var.F.f();
                break;
            default:
                kg1Var.Z0();
                break;
        }
    }
}
