// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri3 implements im3, ax2 {
    public final /* synthetic */ vi3 a;

    public /* synthetic */ ri3(vi3 vi3Var) {
        this.a = vi3Var;
    }

    @Override // im3
    public final boolean H() {
        return false;
    }

    @Override // ax2
    public final void b(TLRPC.User user) {
        this.a.r0(user);
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((dn7) arrayList.get(0)).a;
        if (!qi3.D(j)) {
            return true;
        }
        vi3 vi3Var = this.a;
        vi3Var.r0(vi3Var.getMessagesController().Z1(Long.valueOf(j)));
        return true;
    }

    @Override // im3
    public final boolean t(om3 om3Var) {
        return false;
    }
}
