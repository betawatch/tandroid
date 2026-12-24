// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class j06 extends wt8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ m06 b;

    public j06(m06 m06Var, ArrayList arrayList) {
        this.b = m06Var;
        this.a = arrayList;
    }

    @Override // wt8, cu8
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((a27) this.a.get(0));
    }

    @Override // wt8, cu8
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        l06 l06Var = this.b.b;
        if (l06Var == null) {
            return null;
        }
        return l06Var.getCloseIntoObject();
    }

    @Override // wt8, cu8
    public final boolean T() {
        return false;
    }

    @Override // wt8, cu8
    public final boolean y() {
        return false;
    }
}
