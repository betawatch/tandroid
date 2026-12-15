// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, bac bacVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((zl7) arrayList.get(0)).a;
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
