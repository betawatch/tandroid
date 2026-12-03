// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c42 implements i42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gx2 b;

    public /* synthetic */ c42(gx2 gx2Var, byte b) {
        this.a = b;
        this.b = gx2Var;
    }

    @Override // i42
    public final String run() {
        byte b = this.a;
        gx2 gx2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = gx2Var.e;
                return !arrayList.isEmpty() ? fc8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = gx2Var.e;
                return !arrayList2.isEmpty() ? fc8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
