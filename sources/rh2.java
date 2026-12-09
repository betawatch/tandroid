// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rh2 implements yh5 {
    public final /* synthetic */ ei5 a;
    public final /* synthetic */ ai2 b;

    public rh2(ai2 ai2Var, ei5 ei5Var) {
        this.b = ai2Var;
        this.a = ei5Var;
    }

    @Override // yh5
    public final void f(TLRPC.User user) {
        this.b.x0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // yh5
    public final void h(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        ai2 ai2Var = this.b;
        ai2Var.getMessagesController().l(ai2Var.n, ai2Var, arrayList, i, new dx(this, (byte) 6), new m62((byte) 1), null);
    }
}
