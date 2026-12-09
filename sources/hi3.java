// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi3 implements vl3, sw2 {
    public final /* synthetic */ li3 a;

    public /* synthetic */ hi3(li3 li3Var) {
        this.a = li3Var;
    }

    @Override // vl3
    public final boolean G() {
        return false;
    }

    @Override // sw2
    public final void b(TLRPC.User user) {
        this.a.q0(user);
    }

    @Override // vl3
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((ll7) arrayList.get(0)).a;
        if (!gi3.D(j)) {
            return true;
        }
        li3 li3Var = this.a;
        li3Var.q0(li3Var.getMessagesController().X1(Long.valueOf(j)));
        return true;
    }

    @Override // vl3
    public final boolean u(bm3 bm3Var) {
        return false;
    }
}
