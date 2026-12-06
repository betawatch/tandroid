// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fs5 extends qj8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ is5 b;

    public fs5(is5 is5Var, ArrayList arrayList) {
        this.b = is5Var;
        this.a = arrayList;
    }

    @Override // qj8, wj8
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((ct6) this.a.get(0));
    }

    @Override // qj8, wj8
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        hs5 hs5Var = this.b.b;
        if (hs5Var == null) {
            return null;
        }
        return hs5Var.getCloseIntoObject();
    }

    @Override // qj8, wj8
    public final boolean T() {
        return false;
    }

    @Override // qj8, wj8
    public final boolean y() {
        return false;
    }
}
