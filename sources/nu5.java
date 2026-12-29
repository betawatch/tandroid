// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nu5 extends zm8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ qu5 b;

    public nu5(qu5 qu5Var, ArrayList arrayList) {
        this.b = qu5Var;
        this.a = arrayList;
    }

    @Override // zm8, fn8
    public final void L(int i, ydf ydfVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((bw6) this.a.get(0));
    }

    @Override // zm8, fn8
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        pu5 pu5Var = this.b.b;
        if (pu5Var == null) {
            return null;
        }
        return pu5Var.getCloseIntoObject();
    }

    @Override // zm8, fn8
    public final boolean T() {
        return false;
    }

    @Override // zm8, fn8
    public final boolean y() {
        return false;
    }
}
