// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f06 extends ws8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ i06 b;

    public f06(i06 i06Var, ArrayList arrayList) {
        this.b = i06Var;
        this.a = arrayList;
    }

    @Override // ws8, ct8
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        this.b.s((l17) this.a.get(0));
    }

    @Override // ws8, ct8
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        h06 h06Var = this.b.b;
        if (h06Var == null) {
            return null;
        }
        return h06Var.getCloseIntoObject();
    }

    @Override // ws8, ct8
    public final boolean T() {
        return false;
    }

    @Override // ws8, ct8
    public final boolean y() {
        return false;
    }
}
