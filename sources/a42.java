// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a42 implements x52 {
    public final /* synthetic */ t42 a;

    public a42(t42 t42Var) {
        this.a = t42Var;
    }

    @Override // x52
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((rx1) this.a.n1).Mb(arrayList, str, z, i, j, z2);
    }

    @Override // x52
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        rx1 rx1Var = (rx1) this.a.n1;
        if (rx1Var.y5()) {
            upa g = upa.g(tL_userContact_old2, rx1Var.q6, rx1Var.K5, rx1Var.q4, null, null, z, i, 0);
            g.K = rx1Var.h7();
            g.Q = 0L;
            g.L = false;
            g.S = j;
            g.T = rx1Var.t7();
            g.V = rx1Var.D5;
            rx1Var.getSendMessagesHelper().q0(g);
            rx1Var.K4();
        }
    }
}
