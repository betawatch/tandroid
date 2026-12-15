// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                return !arrayList.isEmpty() ? sf8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = yx2Var.e;
                return !arrayList2.isEmpty() ? sf8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
