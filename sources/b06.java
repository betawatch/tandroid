// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b06 extends st8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ e06 b;

    public b06(e06 e06Var, ArrayList arrayList) {
        this.b = e06Var;
        this.a = arrayList;
    }

    @Override // st8, yt8
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((t17) this.a.get(0));
    }

    @Override // st8, yt8
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        d06 d06Var = this.b.b;
        if (d06Var == null) {
            return null;
        }
        return d06Var.getCloseIntoObject();
    }

    @Override // st8, yt8
    public final boolean T() {
        return false;
    }

    @Override // st8, yt8
    public final boolean y() {
        return false;
    }
}
