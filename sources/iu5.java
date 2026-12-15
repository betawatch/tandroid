// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class iu5 extends ul8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ lu5 b;

    public iu5(lu5 lu5Var, ArrayList arrayList) {
        this.b = lu5Var;
        this.a = arrayList;
    }

    @Override // ul8, am8
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((wu6) this.a.get(0));
    }

    @Override // ul8, am8
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ku5 ku5Var = this.b.b;
        if (ku5Var == null) {
            return null;
        }
        return ku5Var.getCloseIntoObject();
    }

    @Override // ul8, am8
    public final boolean T() {
        return false;
    }

    @Override // ul8, am8
    public final boolean y() {
        return false;
    }
}
