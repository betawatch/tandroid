// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class q12 implements n32 {
    public final /* synthetic */ j22 a;

    public q12(j22 j22Var) {
        this.a = j22Var;
    }

    @Override // n32
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((ov1) this.a.k1).Ab(arrayList, str, z, i, j, z2);
    }

    @Override // n32
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        ov1 ov1Var = (ov1) this.a.k1;
        if (ov1Var.q5()) {
            lca g = lca.g(tL_userContact_old2, ov1Var.l6, ov1Var.F5, ov1Var.m4, null, null, z, i, 0);
            g.K = ov1Var.W6();
            g.O = 0L;
            g.L = false;
            g.Q = j;
            g.R = ov1Var.i7();
            g.T = ov1Var.y5;
            ov1Var.getSendMessagesHelper().q0(g);
            ov1Var.D4();
        }
    }
}
