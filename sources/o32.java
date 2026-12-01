// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                return !arrayList.isEmpty() ? ob8.f().e((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = mw2Var.e;
                return !arrayList2.isEmpty() ? ob8.f().e((String) arrayList2.get(0)) : "";
        }
    }
}
