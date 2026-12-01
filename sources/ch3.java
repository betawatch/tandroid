// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        this.a.p0(user);
    }

    @Override // sk3
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, w4c w4cVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((ui7) arrayList.get(0)).a;
        if (!bh3.D(j)) {
            return true;
        }
        gh3 gh3Var = this.a;
        gh3Var.p0(gh3Var.getMessagesController().X1(Long.valueOf(j)));
        return true;
    }

    @Override // sk3
    public final boolean s(yk3 yk3Var) {
        return false;
    }
}
