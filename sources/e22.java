// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class e22 implements b42 {
    public final /* synthetic */ x22 a;

    public e22(x22 x22Var) {
        this.a = x22Var;
    }

    @Override // b42
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((cw1) this.a.k1).Bb(arrayList, str, z, i, j, z2);
    }

    @Override // b42
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        cw1 cw1Var = (cw1) this.a.k1;
        if (cw1Var.r5()) {
            bda g = bda.g(tL_userContact_old2, cw1Var.l6, cw1Var.F5, cw1Var.m4, null, null, z, i, 0);
            g.K = cw1Var.X6();
            g.O = 0L;
            g.L = false;
            g.Q = j;
            g.R = cw1Var.j7();
            g.T = cw1Var.y5;
            cw1Var.getSendMessagesHelper().q0(g);
            cw1Var.E4();
        }
    }
}
