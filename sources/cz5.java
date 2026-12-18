// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cz5 extends js8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ fz5 b;

    public cz5(fz5 fz5Var, ArrayList arrayList) {
        this.b = fz5Var;
        this.a = arrayList;
    }

    @Override // js8, ps8
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((p07) this.a.get(0));
    }

    @Override // js8, ps8
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ez5 ez5Var = this.b.b;
        if (ez5Var == null) {
            return null;
        }
        return ez5Var.getCloseIntoObject();
    }

    @Override // js8, ps8
    public final boolean T() {
        return false;
    }

    @Override // js8, ps8
    public final boolean y() {
        return false;
    }
}
