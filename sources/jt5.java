// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jt5 extends xk8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ mt5 b;

    public jt5(mt5 mt5Var, ArrayList arrayList) {
        this.b = mt5Var;
        this.a = arrayList;
    }

    @Override // xk8, dl8
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((hu6) this.a.get(0));
    }

    @Override // xk8, dl8
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        lt5 lt5Var = this.b.b;
        if (lt5Var == null) {
            return null;
        }
        return lt5Var.getCloseIntoObject();
    }

    @Override // xk8, dl8
    public final boolean T() {
        return false;
    }

    @Override // xk8, dl8
    public final boolean y() {
        return false;
    }
}
