// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class i22 implements f42 {
    public final /* synthetic */ b32 a;

    public i22(b32 b32Var) {
        this.a = b32Var;
    }

    @Override // f42
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((gw1) this.a.k1).yb(arrayList, str, z, i, j, z2);
    }

    @Override // f42
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        gw1 gw1Var = (gw1) this.a.k1;
        if (gw1Var.q5()) {
            oga g = oga.g(tL_userContact_old2, gw1Var.l6, gw1Var.F5, gw1Var.m4, null, null, z, i, 0);
            g.K = gw1Var.W6();
            g.Q = 0L;
            g.L = false;
            g.S = j;
            g.T = gw1Var.i7();
            g.V = gw1Var.y5;
            gw1Var.getSendMessagesHelper().q0(g);
            gw1Var.D4();
        }
    }
}
