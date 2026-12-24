// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hk2 implements yo5 {
    public final /* synthetic */ ep5 a;
    public final /* synthetic */ qk2 b;

    public hk2(qk2 qk2Var, ep5 ep5Var) {
        this.b = qk2Var;
        this.a = ep5Var;
    }

    @Override // yo5
    public final void f(TLRPC.User user) {
        this.b.F0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // yo5
    public final void h(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        qk2 qk2Var = this.b;
        qk2Var.getMessagesController().l(qk2Var.n, qk2Var, arrayList, i, new gy(this, (byte) 6), new i82((byte) 1), null);
    }
}
