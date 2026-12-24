// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h42 implements e62 {
    public final /* synthetic */ a52 a;

    public h42(a52 a52Var) {
        this.a = a52Var;
    }

    @Override // e62
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((yx1) this.a.n1).Ib(arrayList, str, z, i, j, z2);
    }

    @Override // e62
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        yx1 yx1Var = (yx1) this.a.n1;
        if (yx1Var.x5()) {
            cqa g = cqa.g(tL_userContact_old2, yx1Var.p6, yx1Var.J5, yx1Var.q4, null, null, z, i, 0);
            g.K = yx1Var.e7();
            g.Q = 0L;
            g.L = false;
            g.S = j;
            g.T = yx1Var.q7();
            g.V = yx1Var.C5;
            yx1Var.getSendMessagesHelper().q0(g);
            yx1Var.K4();
        }
    }
}
