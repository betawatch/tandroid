// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rp5 extends if8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ up5 b;

    public rp5(up5 up5Var, ArrayList arrayList) {
        this.b = up5Var;
        this.a = arrayList;
    }

    @Override // if8, of8
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((lq6) this.a.get(0));
    }

    @Override // if8, of8
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        tp5 tp5Var = this.b.b;
        if (tp5Var == null) {
            return null;
        }
        return tp5Var.getCloseIntoObject();
    }

    @Override // if8, of8
    public final boolean T() {
        return false;
    }

    @Override // if8, of8
    public final boolean y() {
        return false;
    }
}
