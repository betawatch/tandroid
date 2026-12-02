// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class d22 implements a42 {
    public final /* synthetic */ w22 a;

    public d22(w22 w22Var) {
        this.a = w22Var;
    }

    @Override // a42
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((bw1) this.a.k1).Bb(arrayList, str, z, i, j, z2);
    }

    @Override // a42
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        bw1 bw1Var = (bw1) this.a.k1;
        if (bw1Var.r5()) {
            bda g = bda.g(tL_userContact_old2, bw1Var.l6, bw1Var.F5, bw1Var.m4, null, null, z, i, 0);
            g.K = bw1Var.X6();
            g.O = 0L;
            g.L = false;
            g.Q = j;
            g.R = bw1Var.j7();
            g.T = bw1Var.y5;
            bw1Var.getSendMessagesHelper().q0(g);
            bw1Var.E4();
        }
    }
}
