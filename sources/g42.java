// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                return !arrayList.isEmpty() ? yf8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = yx2Var.e;
                return !arrayList2.isEmpty() ? yf8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
