// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fk2 implements uo5 {
    public final /* synthetic */ ap5 a;
    public final /* synthetic */ ok2 b;

    public fk2(ok2 ok2Var, ap5 ap5Var) {
        this.b = ok2Var;
        this.a = ap5Var;
    }

    @Override // uo5
    public final void e(TLRPC.User user) {
        this.b.F0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // uo5
    public final void f(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        ok2 ok2Var = this.b;
        ok2Var.getMessagesController().l(ok2Var.n, ok2Var, arrayList, i, new gy(this, (byte) 6), new g82((byte) 1), null);
    }
}
