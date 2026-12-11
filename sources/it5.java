// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class it5 extends nk8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ lt5 b;

    public it5(lt5 lt5Var, ArrayList arrayList) {
        this.b = lt5Var;
        this.a = arrayList;
    }

    @Override // nk8, uk8
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((vt6) this.a.get(0));
    }

    @Override // nk8, uk8
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        kt5 kt5Var = this.b.b;
        if (kt5Var == null) {
            return null;
        }
        return kt5Var.getCloseIntoObject();
    }

    @Override // nk8, uk8
    public final boolean T() {
        return false;
    }

    @Override // nk8, uk8
    public final boolean y() {
        return false;
    }
}
