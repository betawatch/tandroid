// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ih2 implements fg5 {
    public final /* synthetic */ lg5 a;
    public final /* synthetic */ rh2 b;

    public ih2(rh2 rh2Var, lg5 lg5Var) {
        this.b = rh2Var;
        this.a = lg5Var;
    }

    @Override // fg5
    public final void f(TLRPC.User user) {
        this.b.x0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // fg5
    public final void g(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        rh2 rh2Var = this.b;
        rh2Var.getMessagesController().l(rh2Var.n, rh2Var, arrayList, i, new sw(this, (byte) 6), new d62((byte) 1), null);
    }
}
