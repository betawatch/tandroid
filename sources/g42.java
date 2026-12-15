// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g42 implements m42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx2 b;

    public /* synthetic */ g42(yx2 yx2Var, byte b) {
        this.a = b;
        this.b = yx2Var;
    }

    @Override // m42
    public final String run() {
        byte b = this.a;
        yx2 yx2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = yx2Var.e;
                return !arrayList.isEmpty() ? vf8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = yx2Var.e;
                return !arrayList2.isEmpty() ? vf8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
