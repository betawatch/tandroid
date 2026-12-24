// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class su5 extends kn8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ vu5 b;

    public su5(vu5 vu5Var, ArrayList arrayList) {
        this.b = vu5Var;
        this.a = arrayList;
    }

    @Override // kn8, qn8
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((xv6) this.a.get(0));
    }

    @Override // kn8, qn8
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        uu5 uu5Var = this.b.b;
        if (uu5Var == null) {
            return null;
        }
        return uu5Var.getCloseIntoObject();
    }

    @Override // kn8, qn8
    public final boolean T() {
        return false;
    }

    @Override // kn8, qn8
    public final boolean y() {
        return false;
    }
}
