// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ih2 implements gg5 {
    public final /* synthetic */ mg5 a;
    public final /* synthetic */ rh2 b;

    public ih2(rh2 rh2Var, mg5 mg5Var) {
        this.b = rh2Var;
        this.a = mg5Var;
    }

    @Override // gg5
    public final void f(TLRPC.User user) {
        this.b.x0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // gg5
    public final void g(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        rh2 rh2Var = this.b;
        rh2Var.getMessagesController().l(rh2Var.n, rh2Var, arrayList, i, new sw(this, (byte) 6), new d62((byte) 1), null);
    }
}
