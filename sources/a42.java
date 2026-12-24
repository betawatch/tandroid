// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a42 implements g42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx2 b;

    public /* synthetic */ a42(vx2 vx2Var, byte b) {
        this.a = b;
        this.b = vx2Var;
    }

    @Override // g42
    public final String run() {
        byte b = this.a;
        vx2 vx2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = vx2Var.e;
                return !arrayList.isEmpty() ? mh8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = vx2Var.e;
                return !arrayList2.isEmpty() ? mh8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
