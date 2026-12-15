// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti3 implements im3, dx2 {
    public final /* synthetic */ xi3 a;

    public /* synthetic */ ti3(xi3 xi3Var) {
        this.a = xi3Var;
    }

    @Override // im3
    public final boolean G() {
        return false;
    }

    @Override // dx2
    public final void b(TLRPC.User user) {
        this.a.r0(user);
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, dac dacVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((bm7) arrayList.get(0)).a;
        if (!si3.D(j)) {
            return true;
        }
        xi3 xi3Var = this.a;
        xi3Var.r0(xi3Var.getMessagesController().X1(Long.valueOf(j)));
        return true;
    }

    @Override // im3
    public final boolean v(om3 om3Var) {
        return false;
    }
}
