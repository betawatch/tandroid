// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pr5 extends ai8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ sr5 b;

    public pr5(sr5 sr5Var, ArrayList arrayList) {
        this.b = sr5Var;
        this.a = arrayList;
    }

    @Override // ai8, gi8
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((ks6) this.a.get(0));
    }

    @Override // ai8, gi8
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        rr5 rr5Var = this.b.b;
        if (rr5Var == null) {
            return null;
        }
        return rr5Var.getCloseIntoObject();
    }

    @Override // ai8, gi8
    public final boolean T() {
        return false;
    }

    @Override // ai8, gi8
    public final boolean y() {
        return false;
    }
}
