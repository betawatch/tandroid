// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ai2 implements wi5 {
    public final /* synthetic */ cj5 a;
    public final /* synthetic */ ji2 b;

    public ai2(ji2 ji2Var, cj5 cj5Var) {
        this.b = ji2Var;
        this.a = cj5Var;
    }

    @Override // wi5
    public final void e(TLRPC.User user) {
        this.b.y0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // wi5
    public final void f(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        ji2 ji2Var = this.b;
        ji2Var.getMessagesController().l(ji2Var.n, ji2Var, arrayList, i, new dx(this, (byte) 6), new j62((byte) 1), null);
    }
}
