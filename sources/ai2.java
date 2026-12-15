// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ai2 implements ti5 {
    public final /* synthetic */ zi5 a;
    public final /* synthetic */ ji2 b;

    public ai2(ji2 ji2Var, zi5 zi5Var) {
        this.b = ji2Var;
        this.a = zi5Var;
    }

    @Override // ti5
    public final void e(TLRPC.User user) {
        this.b.y0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // ti5
    public final void f(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        ji2 ji2Var = this.b;
        ji2Var.getMessagesController().l(ji2Var.n, ji2Var, arrayList, i, new dx(this, (byte) 6), new j62((byte) 1), null);
    }
}
