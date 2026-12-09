// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m22 implements j42 {
    public final /* synthetic */ f32 a;

    public m22(f32 f32Var) {
        this.a = f32Var;
    }

    @Override // j42
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((kw1) this.a.k1).Bb(arrayList, str, z, i, j, z2);
    }

    @Override // j42
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        kw1 kw1Var = (kw1) this.a.k1;
        if (kw1Var.r5()) {
            ofa g = ofa.g(tL_userContact_old2, kw1Var.l6, kw1Var.F5, kw1Var.m4, null, null, z, i, 0);
            g.K = kw1Var.X6();
            g.O = 0L;
            g.L = false;
            g.Q = j;
            g.R = kw1Var.j7();
            g.T = kw1Var.y5;
            kw1Var.getSendMessagesHelper().q0(g);
            kw1Var.E4();
        }
    }
}
