// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i52 implements o52 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz2 b;

    public /* synthetic */ i52(dz2 dz2Var, byte b) {
        this.a = b;
        this.b = dz2Var;
    }

    @Override // o52
    public final String run() {
        byte b = this.a;
        dz2 dz2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = dz2Var.e;
                return !arrayList.isEmpty() ? om8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = dz2Var.e;
                return !arrayList2.isEmpty() ? om8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
