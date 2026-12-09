// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k42 implements q42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px2 b;

    public /* synthetic */ k42(px2 px2Var, byte b) {
        this.a = b;
        this.b = px2Var;
    }

    @Override // q42
    public final String run() {
        byte b = this.a;
        px2 px2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = px2Var.e;
                return !arrayList.isEmpty() ? ze8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = px2Var.e;
                return !arrayList2.isEmpty() ? ze8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
