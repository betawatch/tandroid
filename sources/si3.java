// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si3 implements hm3, dx2 {
    public final /* synthetic */ wi3 a;

    public /* synthetic */ si3(wi3 wi3Var) {
        this.a = wi3Var;
    }

    @Override // hm3
    public final boolean G() {
        return false;
    }

    @Override // dx2
    public final void b(TLRPC.User user) {
        this.a.r0(user);
    }

    @Override // hm3
    public final boolean r(nm3 nm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, s9c s9cVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((vl7) arrayList.get(0)).a;
        if (!ri3.D(j)) {
            return true;
        }
        wi3 wi3Var = this.a;
        wi3Var.r0(wi3Var.getMessagesController().X1(Long.valueOf(j)));
        return true;
    }

    @Override // hm3
    public final boolean u(nm3 nm3Var) {
        return false;
    }
}
