// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lu5 extends hl8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ou5 b;

    public lu5(ou5 ou5Var, ArrayList arrayList) {
        this.b = ou5Var;
        this.a = arrayList;
    }

    @Override // hl8, nl8
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((uu6) this.a.get(0));
    }

    @Override // hl8, nl8
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        nu5 nu5Var = this.b.b;
        if (nu5Var == null) {
            return null;
        }
        return nu5Var.getCloseIntoObject();
    }

    @Override // hl8, nl8
    public final boolean T() {
        return false;
    }

    @Override // hl8, nl8
    public final boolean y() {
        return false;
    }
}
