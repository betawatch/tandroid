// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b12 implements x22 {
    public final /* synthetic */ s12 a;

    public b12(s12 s12Var) {
        this.a = s12Var;
    }

    @Override // x22
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((cv1) this.a.Z1).Ab(arrayList, str, z, i, j, z2);
    }

    @Override // x22
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        cv1 cv1Var = (cv1) this.a.Z1;
        if (cv1Var.q5()) {
            iba g = iba.g(tL_userContact_old2, cv1Var.l6, cv1Var.F5, cv1Var.m4, null, null, z, i, 0);
            g.K = cv1Var.W6();
            g.O = 0L;
            g.L = false;
            g.Q = j;
            g.R = cv1Var.i7();
            g.T = cv1Var.y5;
            cv1Var.getSendMessagesHelper().q0(g);
            cv1Var.D4();
        }
    }
}
