// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ai2 implements jj5 {
    public final /* synthetic */ pj5 a;
    public final /* synthetic */ ji2 b;

    public ai2(ji2 ji2Var, pj5 pj5Var) {
        this.b = ji2Var;
        this.a = pj5Var;
    }

    @Override // jj5
    public final void g(TLRPC.User user) {
        this.b.y0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // jj5
    public final void h(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        ji2 ji2Var = this.b;
        ji2Var.getMessagesController().l(ji2Var.n, ji2Var, arrayList, i, new dx(this, (byte) 6), new d62((byte) 1), null);
    }
}
