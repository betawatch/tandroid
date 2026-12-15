// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fu5 extends rl8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ iu5 b;

    public fu5(iu5 iu5Var, ArrayList arrayList) {
        this.b = iu5Var;
        this.a = arrayList;
    }

    @Override // rl8, xl8
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((tu6) this.a.get(0));
    }

    @Override // rl8, xl8
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        hu5 hu5Var = this.b.b;
        if (hu5Var == null) {
            return null;
        }
        return hu5Var.getCloseIntoObject();
    }

    @Override // rl8, xl8
    public final boolean T() {
        return false;
    }

    @Override // rl8, xl8
    public final boolean y() {
        return false;
    }
}
