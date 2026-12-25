// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class d62 implements j62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e03 b;

    public /* synthetic */ d62(e03 e03Var, byte b) {
        this.a = b;
        this.b = e03Var;
    }

    @Override // j62
    public final String run() {
        byte b = this.a;
        e03 e03Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = e03Var.e;
                return !arrayList.isEmpty() ? an8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = e03Var.e;
                return !arrayList2.isEmpty() ? an8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
