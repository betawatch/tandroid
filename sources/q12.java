// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class q12 implements n32 {
    public final /* synthetic */ j22 a;

    public q12(j22 j22Var) {
        this.a = j22Var;
    }

    @Override // n32
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((ov1) this.a.k1).Bb(arrayList, str, z, i, j, z2);
    }

    @Override // n32
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        ov1 ov1Var = (ov1) this.a.k1;
        if (ov1Var.r5()) {
            mca g = mca.g(tL_userContact_old2, ov1Var.l6, ov1Var.F5, ov1Var.m4, null, null, z, i, 0);
            g.K = ov1Var.X6();
            g.O = 0L;
            g.L = false;
            g.Q = j;
            g.R = ov1Var.j7();
            g.T = ov1Var.y5;
            ov1Var.getSendMessagesHelper().q0(g);
            ov1Var.E4();
        }
    }
}
