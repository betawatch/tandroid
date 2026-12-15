// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ai2 implements yi5 {
    public final /* synthetic */ ej5 a;
    public final /* synthetic */ ji2 b;

    public ai2(ji2 ji2Var, ej5 ej5Var) {
        this.b = ji2Var;
        this.a = ej5Var;
    }

    @Override // yi5
    public final void e(TLRPC.User user) {
        this.b.y0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // yi5
    public final void f(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        ji2 ji2Var = this.b;
        ji2Var.getMessagesController().l(ji2Var.n, ji2Var, arrayList, i, new dx(this, (byte) 6), new j62((byte) 1), null);
    }
}
