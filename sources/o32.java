// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o32 implements u32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mw2 b;

    public /* synthetic */ o32(mw2 mw2Var, byte b) {
        this.a = b;
        this.b = mw2Var;
    }

    @Override // u32
    public final String run() {
        byte b = this.a;
        mw2 mw2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = mw2Var.e;
                return !arrayList.isEmpty() ? pb8.f().e((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = mw2Var.e;
                return !arrayList2.isEmpty() ? pb8.f().e((String) arrayList2.get(0)) : "";
        }
    }
}
