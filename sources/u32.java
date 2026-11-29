// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u32 implements a42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow2 b;

    public /* synthetic */ u32(ow2 ow2Var, byte b) {
        this.a = b;
        this.b = ow2Var;
    }

    @Override // a42
    public final String run() {
        byte b = this.a;
        ow2 ow2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ow2Var.e;
                return !arrayList.isEmpty() ? o98.f().e((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = ow2Var.e;
                return !arrayList2.isEmpty() ? o98.f().e((String) arrayList2.get(0)) : "";
        }
    }
}
