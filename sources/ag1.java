// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg1 b;

    public /* synthetic */ ag1(pg1 pg1Var, byte b) {
        this.a = b;
        this.b = pg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pg1 pg1Var = this.b;
        switch (b) {
            case 0:
                pg1Var.i1(false);
                pg1Var.I.f();
                break;
            case 1:
                pg1Var.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                pg1Var.q1();
                pg1Var.M0 = null;
                break;
            default:
                pg1Var.h1();
                break;
        }
    }
}
