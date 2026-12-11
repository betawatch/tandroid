// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g42 implements m42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mx2 b;

    public /* synthetic */ g42(mx2 mx2Var, byte b) {
        this.a = b;
        this.b = mx2Var;
    }

    @Override // m42
    public final String run() {
        byte b = this.a;
        mx2 mx2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = mx2Var.e;
                return !arrayList.isEmpty() ? qe8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = mx2Var.e;
                return !arrayList2.isEmpty() ? qe8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
