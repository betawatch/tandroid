// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b42 implements h42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fx2 b;

    public /* synthetic */ b42(fx2 fx2Var, byte b) {
        this.a = b;
        this.b = fx2Var;
    }

    @Override // h42
    public final String run() {
        byte b = this.a;
        fx2 fx2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = fx2Var.e;
                return !arrayList.isEmpty() ? nd8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = fx2Var.e;
                return !arrayList2.isEmpty() ? nd8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
