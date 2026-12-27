// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm3 implements sp3, bz2 {
    public final /* synthetic */ hm3 a;

    public /* synthetic */ dm3(hm3 hm3Var) {
        this.a = hm3Var;
    }

    @Override // sp3
    public final boolean I() {
        return false;
    }

    @Override // bz2
    public final void b(TLRPC.User user) {
        this.a.y0(user);
    }

    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((ls7) arrayList.get(0)).a;
        if (!cm3.D(j)) {
            return true;
        }
        hm3 hm3Var = this.a;
        hm3Var.y0(hm3Var.getMessagesController().b2(Long.valueOf(j)));
        return true;
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        return false;
    }
}
