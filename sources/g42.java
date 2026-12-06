// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class g42 implements m42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx2 b;

    public /* synthetic */ g42(kx2 kx2Var, byte b) {
        this.a = b;
        this.b = kx2Var;
    }

    @Override // m42
    public final String run() {
        byte b = this.a;
        kx2 kx2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = kx2Var.e;
                return !arrayList.isEmpty() ? ud8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = kx2Var.e;
                return !arrayList2.isEmpty() ? ud8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
