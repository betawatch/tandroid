// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class b42 implements h42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gx2 b;

    public /* synthetic */ b42(gx2 gx2Var, byte b) {
        this.a = b;
        this.b = gx2Var;
    }

    @Override // h42
    public final String run() {
        byte b = this.a;
        gx2 gx2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = gx2Var.e;
                return !arrayList.isEmpty() ? kh8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = gx2Var.e;
                return !arrayList2.isEmpty() ? kh8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
