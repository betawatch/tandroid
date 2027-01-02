// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k22 implements q22 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu2 b;

    public /* synthetic */ k22(tu2 tu2Var, byte b) {
        this.a = b;
        this.b = tu2Var;
    }

    @Override // q22
    public final String run() {
        byte b = this.a;
        tu2 tu2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = tu2Var.e;
                return !arrayList.isEmpty() ? x98.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = tu2Var.e;
                return !arrayList2.isEmpty() ? x98.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
