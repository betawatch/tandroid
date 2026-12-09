// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ks3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qs3 b;

    public /* synthetic */ ks3(qs3 qs3Var, byte b) {
        this.a = b;
        this.b = qs3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qs3 qs3Var = this.b;
        switch (b) {
            case 0:
                qs3Var.b();
                break;
            case 1:
                qs3Var.e = false;
                ns3 ns3Var = qs3Var.s;
                if (ns3Var != null) {
                    ns3Var.a(true);
                    qs3Var.s = null;
                }
                ps3 ps3Var = qs3Var.n;
                if (ps3Var != null) {
                    ps3Var.a();
                }
                qs3Var.c = false;
                qs3Var.d();
                break;
            default:
                if (qs3Var.c && qs3Var.r != null) {
                    qs3Var.n.b(R.raw.error, 3500, kh6.N0("VideoConvertFail"));
                    qs3Var.c = false;
                    qs3Var.d();
                    break;
                }
                break;
        }
    }
}
