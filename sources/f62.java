// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f62 implements l62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g03 b;

    public /* synthetic */ f62(g03 g03Var, byte b) {
        this.a = b;
        this.b = g03Var;
    }

    @Override // l62
    public final String run() {
        byte b = this.a;
        g03 g03Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = g03Var.e;
                return !arrayList.isEmpty() ? ao8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = g03Var.e;
                return !arrayList2.isEmpty() ? ao8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
