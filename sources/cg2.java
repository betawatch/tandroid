// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cg2 implements ne5 {
    public final /* synthetic */ te5 a;
    public final /* synthetic */ lg2 b;

    public cg2(lg2 lg2Var, te5 te5Var) {
        this.b = lg2Var;
        this.a = te5Var;
    }

    @Override // ne5
    public final void f(TLRPC.User user) {
        this.b.w0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // ne5
    public final void g(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        lg2 lg2Var = this.b;
        lg2Var.getMessagesController().l(lg2Var.n, lg2Var, arrayList, i, new gw(this, (byte) 6), new y42((byte) 1), null);
    }
}
