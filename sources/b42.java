// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                return !arrayList.isEmpty() ? fc8.f().e((String) arrayList.get(0)) : "";
            default:
                ArrayList arrayList2 = fx2Var.e;
                return !arrayList2.isEmpty() ? fc8.f().e((String) arrayList2.get(0)) : "";
        }
    }
}
