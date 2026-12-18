// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hl3 implements vo3, hy2 {
    public final /* synthetic */ ll3 a;

    public /* synthetic */ hl3(ll3 ll3Var) {
        this.a = ll3Var;
    }

    @Override // vo3
    public final boolean I() {
        return false;
    }

    @Override // hy2
    public final void b(TLRPC.User user) {
        this.a.x0(user);
    }

    @Override // vo3
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((rr7) arrayList.get(0)).a;
        if (!gl3.D(j)) {
            return true;
        }
        ll3 ll3Var = this.a;
        ll3Var.x0(ll3Var.getMessagesController().X1(Long.valueOf(j)));
        return true;
    }

    @Override // vo3
    public final boolean v(bp3 bp3Var) {
        return false;
    }
}
