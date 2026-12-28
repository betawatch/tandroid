// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a42 implements g42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ex2 b;

    public /* synthetic */ a42(ex2 ex2Var, byte b) {
        this.a = b;
        this.b = ex2Var;
    }

    @Override // g42
    public final String run() {
        byte b = this.a;
        ex2 ex2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ex2Var.e;
                return !arrayList.isEmpty() ? sf8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = ex2Var.e;
                return !arrayList2.isEmpty() ? sf8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
