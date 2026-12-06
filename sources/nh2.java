// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nh2 implements ug5 {
    public final /* synthetic */ ah5 a;
    public final /* synthetic */ wh2 b;

    public nh2(wh2 wh2Var, ah5 ah5Var) {
        this.b = wh2Var;
        this.a = ah5Var;
    }

    @Override // ug5
    public final void f(TLRPC.User user) {
        this.b.x0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // ug5
    public final void g(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        wh2 wh2Var = this.b;
        wh2Var.getMessagesController().l(wh2Var.n, wh2Var, arrayList, i, new yw(this, (byte) 6), new i62((byte) 1), null);
    }
}
