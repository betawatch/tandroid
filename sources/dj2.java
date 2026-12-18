// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dj2 implements rn5 {
    public final /* synthetic */ xn5 a;
    public final /* synthetic */ mj2 b;

    public dj2(mj2 mj2Var, xn5 xn5Var) {
        this.b = mj2Var;
        this.a = xn5Var;
    }

    @Override // rn5
    public final void f(TLRPC.User user) {
        this.b.F0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // rn5
    public final void h(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        mj2 mj2Var = this.b;
        mj2Var.getMessagesController().l(mj2Var.n, mj2Var, arrayList, i, new fx(this, (byte) 6), new l72((byte) 1), null);
    }
}
