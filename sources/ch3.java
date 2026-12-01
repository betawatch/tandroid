// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch3 implements sk3, pv2 {
    public final /* synthetic */ gh3 a;

    public /* synthetic */ ch3(gh3 gh3Var) {
        this.a = gh3Var;
    }

    @Override // sk3
    public final boolean F() {
        return false;
    }

    @Override // pv2
    public final void b(TLRPC.User user) {
        this.a.q0(user);
    }

    @Override // sk3
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, y4c y4cVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((ui7) arrayList.get(0)).a;
        if (!bh3.D(j)) {
            return true;
        }
        gh3 gh3Var = this.a;
        gh3Var.q0(gh3Var.getMessagesController().X1(Long.valueOf(j)));
        return true;
    }

    @Override // sk3
    public final boolean s(yk3 yk3Var) {
        return false;
    }
}
