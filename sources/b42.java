// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class b42 implements h42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fx2 b;

    public /* synthetic */ b42(fx2 fx2Var, byte b) {
        this.a = b;
        this.b = fx2Var;
    }

    @Override // h42
    public final String run() {
        byte b = this.a;
        fx2 fx2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = fx2Var.e;
                return !arrayList.isEmpty() ? fc8.g().f((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = fx2Var.e;
                return !arrayList2.isEmpty() ? fc8.g().f((String) arrayList2.get(0)) : "";
        }
    }
}
