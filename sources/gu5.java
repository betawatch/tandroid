// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class gu5 extends sl8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ju5 b;

    public gu5(ju5 ju5Var, ArrayList arrayList) {
        this.b = ju5Var;
        this.a = arrayList;
    }

    @Override // sl8, yl8
    public final void L(int i, zoc zocVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((uu6) this.a.get(0));
    }

    @Override // sl8, yl8
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        iu5 iu5Var = this.b.b;
        if (iu5Var == null) {
            return null;
        }
        return iu5Var.getCloseIntoObject();
    }

    @Override // sl8, yl8
    public final boolean T() {
        return false;
    }

    @Override // sl8, yl8
    public final boolean y() {
        return false;
    }
}
