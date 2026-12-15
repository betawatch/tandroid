// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                return !arrayList.isEmpty() ? wf8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = yx2Var.e;
                return !arrayList2.isEmpty() ? wf8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
